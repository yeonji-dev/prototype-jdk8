package com.mqnic.prototype8.common.domain.menu;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 즐겨찾기 기능!
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MenuResponseDTO {

    private List<NewMenuVO> favoriteMenus;
    private List<NewMenuVO> nonFavoriteMenus;
}
