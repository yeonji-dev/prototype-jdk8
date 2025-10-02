package com.mqnic.prototype8.common.util.excel_module.exception;


import com.mqnic.prototype8.common.util.excel_module.ExcelException;

public class UnSupportedExcelTypeException extends ExcelException {

	public UnSupportedExcelTypeException(String message) {
		super(message, null);
	}

}
