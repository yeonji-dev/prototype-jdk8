package com.mqnic.prototype8.prototype.domain;

import com.mqnic.prototype8.common.domain.FileVO;
import com.mqnic.prototype8.common.domain.excel.ExcelExportable;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.util.Arrays;
import java.util.List;

@Data
public class PrototypeVO implements ExcelExportable {

    private String id;
    private String title;
    private String content;
    private String createdAt;
    private String attflId;
    private String attflIstc;

    private List<MultipartFile> fileLists;
    private List<Long> deleteFileList;
    private FileVO fileVO;

    @Override
    public List<Object> toExcelOrderedList(String excelType) {
        switch (excelType) {
            case "default":
                return Arrays.asList(id, title, content, createdAt);
            default:
                return Arrays.asList();
        }
    }
}
