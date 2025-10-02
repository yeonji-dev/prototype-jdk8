package com.mqnic.prototype8.common.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MenuSubCodeVO {
    int index;
    String parentMenuId;
    String menuId;
    String menuTitle;
    String url;
}
