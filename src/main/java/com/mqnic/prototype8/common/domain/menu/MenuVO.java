package com.mqnic.prototype8.common.domain.menu;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


/**
 * MenuCodeVO, MenuSubVO는 MenuStructureCode를 사용할 때, 사용합니다.
 * DB를 사용할 때는 아래 VO를 사용합니다.
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MenuVO {

    private String menuId;
    private String menuName;
    private String url;
    private String orderIndex;

    private int middleMenuIdx;
    private String middleMenuId;
    private String middleMenuName;
    private String middleMenuPathPrefix;

    private int bigMenuIdx;
    private String bigMenuId;
    private String bigMenuName;
    private String bigMenuPathPrefix;
}
