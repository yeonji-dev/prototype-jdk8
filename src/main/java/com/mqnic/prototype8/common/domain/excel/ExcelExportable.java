package com.mqnic.prototype8.common.domain.excel;

import java.util.List;

public interface ExcelExportable {
    List<Object> toExcelOrderedList(String type);
}
