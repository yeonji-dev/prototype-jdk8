const prototype = (function () {
  let gridInstance = null;

  const clearGrid = function () {
    if (gridInstance) {
      gridInstance.destroy();
      $("#statsGrid").empty();
      gridInstance = null;
    }
  };

  const initGrid = function (pageSize = 10) {
    const _searchType = $("select[name='keyfield']").val();
    let _keyword = "";

    if (_searchType === "its_system") {
      _keyword = $("#its_system").val();
    } else {
      _keyword = $("#keywordInput").val();
    }

    gridInstance = gridUtil.createGridWithGet({
      el: "statsGrid",
      url: "/api/getPrototypeList",
      params: {
        size: pageSize,
        keyfield: _searchType,
        keyword: _keyword,
      },
      columns: [
        { header: "ID", name: "id" },
        { header: "제목", name: "title" },
        { header: "내용", name: "content" },
        { header: "작성일", name: "createdAt" },
      ],
      paginationEl: $("#statsPagination")[0],
      complexColumns: [],
      headerHeight: 56,
      rowHeaderType: "checkbox",
      onGridUpdated: function (ev) {
        $("#totalCount").text(ev.instance.getPaginationTotalCount());
      },
    });

    return gridInstance;
  };

  const changePageSize = function () {
    $("#perPageNum").on("change", function () {
        const selectedPerPage = parseInt($(this).val(), 10);
        prototype.clearGrid();
        prototype.initGrid(selectedPerPage);
    });
  };

  const search = function () {
    const searchType = $("select[name='keyfield']").val();
    const searchKeyword = $("#keywordInput").val();
    const params = { searchType, searchKeyword };
    gridInstance.readData(1, params, true);
  };

  const downloadTemplateExcel = function () {
    $(".btn_excel_template_download").click(function () {
      location.href = `/getPrototypeExcelTemplate`;
    });
  };

  const downloadExcel = function () {
    location.href = `/prototype1-1/excel`;
  };

  const onclickUploaBtn = function () {
    $(".btn_excel_upload").click(function () {
      $("#excelFileUpload").click();
    });
  };

  const changeUploadExcel = function () {
    $("#excelFileUpload").change(function () {
      uploadExcel();
    });
  };

  const uploadExcel = function () {
    const formData = new FormData($("#form")[0]);

    $.ajax({
      url: "/getPrototypeList/uploadExcel",
      method: "POST",
      processData: false,
      contentType: false,
      data: formData,
      dataType: "json",
      success: function (_res) {
        console.log(_res);
        if (_res.isSuccess) {
          alert("엑셀 업로드를 완료하였습니다.");
          window.location.href = "/";
        } else {
          alert("엑셀 업로드중 에러가 발생하였습니다.");
        }
      },
      error: function (xhr, status, error) {
        console.error("Error:", error);
      },
    });
  };

  const getRegisterPage = function (redirectUrl) {
    $("#btn_register").click(function () {
      const lang = $(".lang.on").data("lang");
      window.location.href = redirectUrl + "?lang=" + lang;
    });
  };

  return {
    initGrid: initGrid,
    clearGrid: clearGrid,
    search: search,
    changePageSize: changePageSize,
    downloadTemplateExcel: downloadTemplateExcel,
    downloadExcel: downloadExcel,
    onclickUploaBtn: onclickUploaBtn,
    changeUploadExcel: changeUploadExcel,
    getRegisterPage: getRegisterPage,
  };
})();

$(document).ready(function () {
  exprt.keyPressListener(prototype.initGrid);
  exprt.initializeSelectBox();
  exprt.getRegisterPage("/register");
  prototype.initGrid();
  prototype.changePageSize();
  prototype.downloadTemplateExcel();
  prototype.changeUploadExcel();
  prototype.onclickUploaBtn();
});
