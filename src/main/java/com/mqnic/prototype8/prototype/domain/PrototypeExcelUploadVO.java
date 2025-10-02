package com.mqnic.prototype8.prototype.domain;

import com.mqnic.prototype8.common.util.excel_module.DefaultBodyStyle;
import com.mqnic.prototype8.common.util.excel_module.DefaultHeaderStyle;
import com.mqnic.prototype8.common.util.excel_module.ExcelColumn;
import com.mqnic.prototype8.common.util.excel_module.ExcelColumnStyle;
import com.mqnic.prototype8.common.util.excel_module.style.DefaultExcelCellStyle;
import com.poiji.annotation.ExcelCell;


import lombok.Data;

@DefaultHeaderStyle(
        style = @ExcelColumnStyle(excelCellStyleClass = DefaultExcelCellStyle.class, enumName = "BLUE_HEADER")
)
@DefaultBodyStyle(
        style = @ExcelColumnStyle(excelCellStyleClass = DefaultExcelCellStyle.class, enumName = "BODY")
)
@Data
public class PrototypeExcelUploadVO {

    @ExcelCell(0)
    @ExcelColumn(headerName = "제목")
    private String title;
    @ExcelCell(1)
    @ExcelColumn(headerName = "내용")
    private String content;
}
