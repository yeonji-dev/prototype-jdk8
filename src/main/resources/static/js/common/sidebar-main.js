const USER_INFO = {userId: "admin", name: "홍길동", department: "ITS 교통정보부", position: "과장", lifeTime: 30};
const WORKING_SYSTEM = {
    MENU1: { name: "제어망조회", url: "/control-network/operation-status/getEmergencyOperationStatus" },
    MENU2: { name: "상황운영", url: "/operation" },
    MENU3: { name: "통계분석", url: "/statistics/equipment-collection/vds" },
    MENU4: { name: "시스템 관제", url: "/monitoring" },
    MENU5: { name: "관리자", url: "/user/user-search" },
};

let timer;

$(document).ready(function() {
    getLeftSideButton(0);
    $(".extend-session").on("click", function(event) {
        event.preventDefault(); // 기본 링크 동작 방지
        clearInterval(timer);
        countDown(30, "countdown-timer");
    });
});

function getLeftSideButton(_idx) {
    return $.ajax({
        url: '/cmm/getMenusAndFavoriteMenus',
        method: 'POST',
        data: JSON.stringify({userId: USER_INFO.userId}),
        contentType: 'application/json',
        success: function (_res) {
            /**
             * [TODO]
             * USER_INFO, WORKING_SYSTEM, FAVORITS_MENU, SUPPORT_CENTERS는 API로 가져와야 함.
             */
            countDown(USER_INFO.lifeTime, "countdown-timer");

            drawUserInfo(USER_INFO, "user-info");
            drawWorkingSystem(WORKING_SYSTEM, "work-system-buttons");
            drawFavoritsMenu(_res.favoriteMenus, "favorits-buttons");

            drawFavoritsSettingPopup(_res.nonFavoriteMenus, _res.favoriteMenus, "left-panel-favorits", "right-panel-favorits");
        },
        error: function (xhr, status, error) {
            console.error('Error:', error);
        }
    });
}

function loadFavoriteMenu() {
    return $.ajax({
        url: '/cmm/getMenusAndFavoriteMenus',
        method: 'POST',
        data: JSON.stringify({userId: USER_INFO.userId}),
        contentType: 'application/json',
        success: function (_res) {
            drawFavoritsMenu(_res.favoriteMenus, "favorits-buttons");
            drawFavoritsSettingPopup(_res.nonFavoriteMenus, _res.favoriteMenus, "left-panel-favorits", "right-panel-favorits");
        },
        error: function (xhr, status, error) {
            console.error('Error:', error);
        }
    });
}

function drawUserInfo(USER_INFO, elementId) {
    const userInfoHtml = `<strong>${USER_INFO.name} ${USER_INFO.position}</strong>(${USER_INFO.department})`;
    const targetElement = $("#" + elementId);
    targetElement.html(userInfoHtml);
}

function drawWorkingSystem(WORKING_SYSTEM, elementId) {
    const targetElement = $("#" + elementId);
    targetElement.empty();

    $.each(WORKING_SYSTEM, function(key, menu) {
        targetElement.append(`<button type="button" data-url="${menu.url}" onclick="window.location.href='${menu.url}'">${menu.name}</button>`);
    });
}

function drawFavoritsMenu(FAVORITS_MENU, elementId) {
    const targetElement = $("#" + elementId);
    targetElement.empty();

    FAVORITS_MENU.forEach(menu => {
        targetElement.append(`<button type="button" data-url="${menu.url}" class="menu-button">${menu.menuName}</button>`);
    })

    targetElement.on("click", ".menu-button", function() {
        const url = $(this).data("url");
        if (url) {
            window.location.href = url;
        }
    });
}


function drawFavoritsSettingPopup(nonFavoriteMenus, favoriteMenus, leftElementId, rightElementId) {

    if (nonFavoriteMenus.length > 0) {
        drawFavoiteMenus(nonFavoriteMenus, leftElementId);
    }
    if (favoriteMenus.length > 0) {
        favoriteMenus.sort((a, b) => parseInt(a.orderIndex) - parseInt(b.orderIndex));
        drawFavoiteMenus(favoriteMenus, rightElementId);
    }
}

function drawFavoiteMenus(MENUS, elementId) {
    const targetElement = $("#" + elementId);
    targetElement.empty();

    MENUS.forEach(menu => {
        targetElement.append(`<button class="draggable" draggable="true" data-menu-id="${menu.menuId}">${menu.menuName}</button>`);
    })
}


function countDown(minutes, elementId) {
    let remainingTime = minutes * 60;
    const targetElement = $("#" + elementId);

    if (targetElement.length === 0) {
        console.error('Element not found:', elementId);
        return;
    }

    function updateDisplay() {
        const mm = String(Math.floor(remainingTime / 60)).padStart(2, '0');
        const ss = String(remainingTime % 60).padStart(2, '0');
        targetElement.text(`${mm}분 ${ss}초`);
    }

    updateDisplay();

    timer = setInterval(() => {
        remainingTime--;
        updateDisplay();

        if (remainingTime <= 0) {
            clearInterval(timer);
        }
    }, 1000);
}



function openSettingsPopup() {
    document.getElementById("settings-popup").style.display = "flex";
}

function closeSettingsPopup() {
    document.getElementById("settings-popup").style.display = "none";
}

function saveAction() {
    let menuList = [];

    $("#right-panel-favorits button").each(function(index) {
        menuList.push({
            userId: USER_INFO.userId,
            menuId: $(this).data("menu-id"),
            orderIndex: index + 1
        });
    });

    $.ajax({
        url: `/cmm/updateFavoriteMenus/${USER_INFO.userId}`,
        type: "POST",
        contentType: "application/json",
        data: JSON.stringify(menuList), // JSON 데이터 변환
        success: function(response) {
            if (response.isSuccess) {
                alert("즐겨찾기가 저장되었습니다.");
                loadFavoriteMenu();
            } else {
                alert("저장에 실패하였습니다.");
            }
        },
        error: function(xhr, status, error) {
            console.error("Error:", error);
            alert("오류 발생: " + error);
        }
    });
}


// 드래그 앤 드롭 기능 추가
document.addEventListener("DOMContentLoaded", () => {
    const leftPanel = document.getElementById("left-panel-favorits");
    const rightPanel = document.getElementById("right-panel-favorits");

    function addDragEvents(panel) {
        panel.addEventListener("dragstart", (event) => {
            if (event.target.classList.contains("draggable")) {
                event.dataTransfer.setData("text/plain", event.target.outerHTML);
                event.target.classList.add("dragging");
            }
        });

        panel.addEventListener("dragend", (event) => {
            event.target.classList.remove("dragging");
        });

        panel.addEventListener("dragover", (event) => {
            event.preventDefault();
        });

        panel.addEventListener("drop", (event) => {
            event.preventDefault();
            const buttonHTML = event.dataTransfer.getData("text/plain");

            if (buttonHTML) {
                // 새로운 버튼을 생성하여 추가
                const tempDiv = document.createElement("div");
                tempDiv.innerHTML = buttonHTML;
                const newButton = tempDiv.firstElementChild;

                // 드래그 가능하도록 설정
                newButton.classList.add("draggable");
                newButton.setAttribute("draggable", "true");

                // 드롭된 패널에 추가
                panel.appendChild(newButton);

                // 기존 패널에서 버튼 제거
                const draggedElement = document.querySelector(".dragging");
                if (draggedElement) {
                    draggedElement.remove();
                }

                // 새 버튼에도 드래그 이벤트 다시 추가
                refreshDraggableButtons();
            }
        });
    }

    function refreshDraggableButtons() {
        document.querySelectorAll(".draggable").forEach(button => {
            button.setAttribute("draggable", "true");
        });
    }

    // 양쪽 패널에 이벤트 적용
    addDragEvents(leftPanel);
    addDragEvents(rightPanel);
});

