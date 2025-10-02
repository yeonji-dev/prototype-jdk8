const menuId = {
    "operation-status": 1100,
    "operation-hist": 1200,
    "traffic-monitoring": 1300,
    "admin": 1400,
    "registration": 1500
}

$(document).ready(function() {
    const currentUrl = window.location.href;
    getSideBarMenu(getMenuIdFromUrl(currentUrl));
});

function getMenuIdFromUrl(url) {
    // menuId 객체의 키를 순회하면서 URL에 포함된 값이 있으면 해당 값을 반환
    for (let key in menuId) {
        if (url.includes(key)) {
            return menuId[key]; // 매칭되는 메뉴 ID 반환
        }
    }
    return "2100"; // 매칭되는 값이 없으면 null 반환
}

function getSideBarMenu(parentId = "3100") {
    return $.ajax({
        url: '/cmm/getSidebarMenuCode',
        method: 'POST',
        data: JSON.stringify({parentId: parentId}),
        contentType: 'application/json',
        success: function (_res) {
            drawsidebar(_res);
        },
        error: function (xhr, status, error) {
            console.error('Error:', error);
        }
    });
}

function drawsidebar(menuList) {
    const groupMenuByMiddle = groupByMenuId(menuList);
    const paths = window.location.pathname;
    let html = '<ul>';

    Object.values(groupMenuByMiddle).forEach(menus => {
        // middleMenuName을 출력
        html += `<li class="tit"><strong>${menus.menuName}</strong></li>`;

        // 하위 메뉴를 반복하여 HTML 생성
        menus.subMenus.forEach(menu => {
            html += `
      <li>
        <p>
          <a class="${paths.startsWith(menu.url) ? 'on' : ''}" href=${menu.url}>${menu.menuName}</a>
        </p>
      </li>`;
        });
    });

    html += '</ul>';

    $("#sidebar").html(html);
    $("#header-gnb .tab a").removeClass("on")
    // $(`#header-gnb .tab a`).eq(filteredMenus.menuIdx).addClass('on');
}






function groupByMenuId(data) {
    return data.reduce((result, item) => {
        if (item.level === 3) {
            result[item.menuId] = {
                menuId: item.menuId,
                menuName: item.menuName,
                url: item.url,
                parentId: item.parentId,
                level: item.level,
                isUsed: item.isUsed,
                subMenus: []
            };
        }
        if (item.level === 4 && result[item.parentId]) {
            result[item.parentId].subMenus.push(item);
        }

        return result;
    }, {});
}

