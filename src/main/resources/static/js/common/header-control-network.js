$(document).ready(function() {
    getHeaderMenuCode(0);
});

function getHeaderMenuCode(_idx) {
    return $.ajax({
        url: '/cmm/getHeaderMenuCode',
        method: 'POST',
        data: JSON.stringify({parentId: "1000"}),
        contentType: 'application/json',
        success: function (_res) {
            drawHeaderMenu(_res, "header-menus");
        },
        error: function (xhr, status, error) {
            console.error('Error:', error);
        }
    });
}

function drawHeaderMenu(headerMenus, elementId) {
    const targetElement = $("#" + elementId);
    targetElement.empty();

    headerMenus.forEach(menu => {
        targetElement.append(`<a id="${menu.menuId}" class="menu-item" href="${menu.fullUrl}">${menu.menuName}</a>`);
    })

}




