const menuId = {
    "" : 5,
    "/" : 5,
    "export": 0,
    "event": 1,
    "promotion": 2,
    "education": 3,
    "communication": 4,
    "homepage": 5,
    "auth": 6,
    "online-promotion": 7
}

$(document).ready(function() {
    getSideBarMenu();
});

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
