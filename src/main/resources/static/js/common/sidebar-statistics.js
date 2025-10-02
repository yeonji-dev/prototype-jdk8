const menuId = {
    "equipment-collection": 2100,
    "equipment-operation": 2200,
    "equipment-control": 2300,
    "equipment-traffic": 2400,
    "report": 2500,
    "monitoring": 2600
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

function getSideBarMenu(parentId = "2100") {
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
    let html = '<ul class="w-64 bg-white shadow-lg py-4">';

    Object.values(groupMenuByMiddle).forEach(menus => {
        // 중메뉴 제목
        html += `<li class="px-4 py-2 text-lg font-semibold text-gray-800 border-b border-gray-200">
                    <strong>${menus.menuName}</strong>
                 </li>`;

        // 하위 메뉴
        menus.subMenus.forEach(menu => {
            html += `
                <li class="hover:bg-gray-50">
                    <p class="px-6 py-2">
                        <a href=${menu.url} 
                           class="block text-sm ${paths === menu.url
                ? 'text-blue-600 font-medium'
                : 'text-gray-600 hover:text-blue-600'} transition-colors duration-200">
                            ${menu.menuName}
                        </a>
                    </p>
                </li>`;
        });
    });

    html += '</ul>';

    $("#sidebar").html(html);
    $("#header-gnb .tab a").removeClass("text-blue-600 border-b-2 border-blue-600");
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

