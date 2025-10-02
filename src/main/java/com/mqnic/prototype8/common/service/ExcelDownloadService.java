package com.mqnic.prototype8.common.service;

import com.mqnic.prototype8.common.domain.excel.ExcelExportable;
import org.apache.commons.beanutils.PropertyUtils;
import org.apache.ibatis.cursor.Cursor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.beans.PropertyDescriptor;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Service
public class ExcelDownloadService {

    /**
     *
     * @param data
     * @param excelTemplatePath - 엑셀 템플릿 경로 (classpath 기준)
     * @param filename - 다운로드 파일명 (확장자 제외)
     * @param excelType - VO에서 toExcelOrderedList 메서드의 타입 파라미터
     * @return
     * @param <T>
     * @throws IOException
     */
    public <T extends ExcelExportable> ResponseEntity<byte[]> downloadExcel(Cursor<T> data, String excelTemplatePath, String filename, String excelType) throws IOException {
        try (
                InputStream templateStream = new ClassPathResource(excelTemplatePath).getInputStream();
                XSSFWorkbook workbook = new XSSFWorkbook(templateStream);
                ByteArrayOutputStream baos = new ByteArrayOutputStream()
        ) {
            Sheet sheet = workbook.getSheetAt(0);
            int startRow = findFirstEmptyRow(sheet);

            writeDataToSheet(sheet, data, startRow, excelType);

            workbook.write(baos);
            return createExcelResponse(baos.toByteArray(), filename);
        }
    }

    private int findFirstEmptyRow(Sheet sheet) {
        int rowNum = 0;
        for (Row row : sheet) {
            if (isRowEmpty(row)) {
                break;
            }
            rowNum++;
        }
        return rowNum;
    }

    private boolean isRowEmpty(Row row) {
        if (row == null) return true;
        for (Cell cell : row) {
            if (cell != null && cell.getCellType() != CellType.BLANK && !cell.toString().isEmpty()) {
                return false;
            }
        }
        return true;
    }

    private <T extends ExcelExportable> void writeDataToSheet(Sheet sheet, Cursor<T> data, int startRow, String type) {
        int rowNum = startRow;
        try (Cursor<T> cursor = data) {
            for (T item : cursor) {
                Row row = sheet.createRow(rowNum++);
                List<Object> values = item.toExcelOrderedList(type);
                for (int i = 0; i < values.size(); i++) {
                    row.createCell(i).setCellValue(String.valueOf(values.get(i)));
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private ResponseEntity<byte[]> createExcelResponse(byte[] content, String filename) {
        HttpHeaders headers = new HttpHeaders();
        String encodedFilename = new String(filename.getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1);
        String currentDate = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + encodedFilename + "_" + currentDate + ".xlsx\"");
        headers.add(HttpHeaders.CONTENT_TYPE, "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        return ResponseEntity.ok()
                .headers(headers)
                .body(content);
    }

    /**
     * 템플릿 없이 동적으로 컬럼 헤더 및 데이터를 작성하는 메서드
     * @param data 데이터 객체 리스트
     * @param columns 컬럼 정보 목록 (각 항목은 "header"(표시명), "name"(필드명) 포함)
     * @param fileName 저장할 엑셀 파일 이름
     * @return 엑셀 파일이 포함된 ResponseEntity<byte[]>
     * @throws IOException 입출력 예외 발생 시
     */
    public ResponseEntity<byte[]> downloadDynamicExcel(List<?> data, List<Map<String, String>> columns, String fileName) throws IOException, InvocationTargetException, IllegalAccessException, NoSuchMethodException {

        if (data != null && !data.isEmpty()) {
            System.out.println(new com.fasterxml.jackson.databind.ObjectMapper().writeValueAsString(data.get(0)));
        }

        try (
                XSSFWorkbook workbook = new XSSFWorkbook();
                ByteArrayOutputStream baos = new ByteArrayOutputStream()
        ) {
            if (data != null && !data.isEmpty()) {
                System.out.println(new com.fasterxml.jackson.databind.ObjectMapper().writeValueAsString(data.get(0)));
            }
            // 새 시트 생성
            Sheet sheet = workbook.createSheet("Sheet1");

            // 헤더 스타일 생성 (테두리, 수직정렬, 연한 파랑)
            org.apache.poi.ss.usermodel.CellStyle headerStyle = workbook.createCellStyle();
            headerStyle.setFillForegroundColor(org.apache.poi.ss.usermodel.IndexedColors.LIGHT_CORNFLOWER_BLUE.getIndex());
            headerStyle.setFillPattern(org.apache.poi.ss.usermodel.FillPatternType.SOLID_FOREGROUND);
            org.apache.poi.ss.usermodel.Font headerFont = workbook.createFont();
            headerFont.setBold(true);
            headerStyle.setFont(headerFont);
            headerStyle.setAlignment(org.apache.poi.ss.usermodel.HorizontalAlignment.CENTER); // 가운데 정렬
            headerStyle.setVerticalAlignment(org.apache.poi.ss.usermodel.VerticalAlignment.CENTER); // 수직 가운데 정렬
            // 테두리 스타일 적용
            headerStyle.setBorderTop(org.apache.poi.ss.usermodel.BorderStyle.THIN);
            headerStyle.setBorderBottom(org.apache.poi.ss.usermodel.BorderStyle.THIN);
            headerStyle.setBorderLeft(org.apache.poi.ss.usermodel.BorderStyle.THIN);
            headerStyle.setBorderRight(org.apache.poi.ss.usermodel.BorderStyle.THIN);

            // 3줄 헤더 작성 (세로 병합)
            for (int i = 0; i < 3; i++) {
                Row headerRow = sheet.createRow(i);
                for (int j = 0; j < columns.size(); j++) {
                    Cell cell = headerRow.createCell(j);
                    if (i == 0) {
                        cell.setCellValue(columns.get(j).get("header")); // 병합 셀의 표시 텍스트
                    } else {
                        cell.setCellValue("");
                    }
                    cell.setCellStyle(headerStyle);
                }
            }

            // 셀 병합 (상단 3줄을 하나의 셀로 병합)
            for (int j = 0; j < columns.size(); j++) {
                sheet.addMergedRegion(new org.apache.poi.ss.util.CellRangeAddress(0, 2, j, j));
            }

            // 열 너비 설정 (각 컬럼 너비 15)
            for (int j = 0; j < columns.size(); j++) {
                sheet.setColumnWidth(j, 15 * 256);
            }

            // 데이터 행 작성 (3행부터 시작)
            int rowIndex = 3;
            for (Object rowObj : data) {
                // 소문자 키로 실제 프로퍼티명을 매핑하는 맵 생성
                Map<String, String> lowercaseFieldMap = new java.util.HashMap<>();
                for (PropertyDescriptor pd : PropertyUtils.getPropertyDescriptors(rowObj)) {
                    if (pd.getReadMethod() != null) {
                        lowercaseFieldMap.put(pd.getName().toLowerCase(), pd.getName());
                    }
                }

                Row row = sheet.createRow(rowIndex++);
                for (int i = 0; i < columns.size(); i++) {
                    String fieldName = columns.get(i).get("name");
                    Object value = null;
                    try {
                        // 소문자 키로 실제 프로퍼티 이름 찾기
                        String actualFieldName = lowercaseFieldMap.get(fieldName.toLowerCase());
                        if (actualFieldName != null) {
                            value = PropertyUtils.getProperty(rowObj, actualFieldName);
                        }
                    } catch (Exception e) {
                        value = null;
                    }
                    row.createCell(i).setCellValue(value != null ? value.toString() : "");
                }
            }

            // 엑셀 파일 작성 후 ResponseEntity로 반환
            workbook.write(baos);
            return createExcelResponse(baos.toByteArray(), fileName);
        }
    }
}

