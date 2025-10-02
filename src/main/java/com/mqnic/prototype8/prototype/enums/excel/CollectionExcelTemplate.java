package com.mqnic.prototype8.prototype.enums.excel;


import lombok.Getter;

@Getter
public enum CollectionExcelTemplate {

    PROTOTYPE_LIST("/excel-templates/prototype/prototype_list.xlsx"),

    VDS_RAW_LOOP_TITLE("VDS_RAW_LOOP"),
    VDS_RAW_LOOP_PATH("/excel-templates/collection/vds/vds_raw_loop_templates.xlsx")
    ;

    private final String path;

    CollectionExcelTemplate(String path) {
        this.path = path;
    }
}
