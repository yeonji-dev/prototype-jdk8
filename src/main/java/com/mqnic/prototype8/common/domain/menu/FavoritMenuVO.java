package com.mqnic.prototype8.common.domain.menu;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class FavoritMenuVO {
    private String menuId;
    private String userId;
    private String orderIndex;
}
