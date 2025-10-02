package com.mqnic.prototype8.common;

import com.mqnic.prototype8.common.domain.WeatherVO;
import com.mqnic.prototype8.common.domain.menu.MenuResponseDTO;
import com.mqnic.prototype8.common.domain.menu.NewMenuVO;
import com.mqnic.prototype8.common.service.CommonService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class CommonServiceTest {

    @Autowired
    private CommonService commonService;

    @DisplayName("지역 코드값에 맞는 날씨 코드 값을 가져오는지 테스트")
    @Test
    public void getWeatherInfoTest() {
        String testRegionCode = "11"; // 서울
        String expectWeatherCode = "SU"; // 맑음

        WeatherVO requestWeatherVO = WeatherVO.builder().regionCode(testRegionCode).build();
        WeatherVO localWeather = commonService.getLocalWeather(requestWeatherVO);
        Assertions.assertEquals(expectWeatherCode, localWeather.getWeatherCode());
    }

    @DisplayName("모든 메뉴가 정상적으로 조회되는지 확인")
    @Test
    public void getAllMenuTest() {
        List<NewMenuVO> allMenu = commonService.getAllMenuByDB();

        for (NewMenuVO menu : allMenu) {
            System.out.println("menu = " + menu);
        }
    }

    @DisplayName("즐겨찾기 메뉴 : 즐겨찾기한 메뉴와 그렇지 않은 메뉴 정상 조회 확인")
    @Test
    public void getMenusAndFavoriteMenus() {
        String userId = "admin";
        MenuResponseDTO menusAndFavoriteMenus = commonService.getMenusAndFavoriteMenus(userId);

        List<NewMenuVO> favoriteMenus = menusAndFavoriteMenus.getFavoriteMenus();
        List<NewMenuVO> nonFavoriteMenus = menusAndFavoriteMenus.getNonFavoriteMenus();

        for (NewMenuVO favoriteMenu : favoriteMenus) {
            System.out.println("favoriteMenu = " + favoriteMenu);
        }

        for (NewMenuVO nonFavoriteMenu : nonFavoriteMenus) {
            System.out.println("nonFavoriteMenus = " + nonFavoriteMenu);
        }
    }

    @DisplayName("중메뉴 : 중메뉴 정상 조회 확인")
    @Test
    public void getHeaderMenu() {
        NewMenuVO requestVO = NewMenuVO.builder().parentId(2000).build();

        List<NewMenuVO> headerMenu = commonService.getHeaderMenu(requestVO);
        for (NewMenuVO menu : headerMenu) {
            System.out.println("menu = " + menu);
        }
    }

    @DisplayName("소메뉴 : 소메뉴 정상 조회 확인")
    @Test
    public void getSidebarMenu() {
        NewMenuVO requestVO = NewMenuVO.builder().parentId(2100).build();

        List<NewMenuVO> headerMenu = commonService.getSidebarMenu(requestVO);
        for (NewMenuVO menu : headerMenu) {
            System.out.println("menu = " + menu);
        }
    }
}
