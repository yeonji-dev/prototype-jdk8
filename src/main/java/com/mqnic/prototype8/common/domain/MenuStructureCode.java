package com.mqnic.prototype8.common.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

@JsonFormat(shape = JsonFormat.Shape.OBJECT)
@Getter
@AllArgsConstructor
public enum MenuStructureCode {
    CONTROL_MENU1(MenuCodeVO.builder()
            .menuIdx(0)
            .menuId("control_menu1")
            .menuTitle("제어망 중메뉴-1")
            .pathPrefix("/")
            .children(Arrays.asList(
                    MenuSubCodeVO.builder()
                            .index(0)
                            .menuId("1001")
                            .parentMenuId("control-menu1")
                            .menuId("user-search")
                            .menuTitle("제어망조회: 중메뉴-1의 소메뉴1")
                            .url("/user/user-search")
                            .build()
            ))
            .build()),
    CONTROL_MENU2(MenuCodeVO.builder()
            .menuIdx(1)
            .menuId("control_menu2")
            .menuTitle("제어망 중메뉴-2")
            .pathPrefix("/")
            .children(Arrays.asList(
                    MenuSubCodeVO.builder()
                            .index(0)
                            .menuId("1002")
                            .parentMenuId("control-search")
                            .menuId("user-search")
                            .menuTitle("제어망조회: 중메뉴-2의 소메뉴1")
                            .url("/user/user-search")
                            .build()
            ))
            .build()),
    STATISTICS_MENU1(MenuCodeVO.builder()
            .menuIdx(2)
            .menuId("statistics_menu1")
            .menuTitle("통계 분석 중메뉴-1")
            .pathPrefix("/")
            .children(Arrays.asList(
                    MenuSubCodeVO.builder()
                            .index(0)
                            .menuId("1003")
                            .parentMenuId("statistics_menu1")
                            .menuId("user-search")
                            .menuTitle("통계분석: 중메뉴-1의 소메뉴1")
                            .url("/user/user-search")
                            .build()
            ))
            .build()),
    STATISTICS_MENU2(MenuCodeVO.builder()
            .menuIdx(3)
            .menuId("statistics_menu2")
            .menuTitle("통계 분석 중메뉴-2")
            .pathPrefix("/")
            .children(Arrays.asList(
                    MenuSubCodeVO.builder()
                            .index(0)
                            .menuId("1004")
                            .parentMenuId("statistics_menu2")
                            .menuId("user-search")
                            .menuTitle("통계분석: 중메뉴-2 소메뉴1")
                            .url("/user/user-search")
                            .build()
            ))
            .build()),
    ADMIN_USER(MenuCodeVO.builder()
            .menuIdx(4)
            .menuId("admin_user")
            .menuTitle("사용자 관리")
            .pathPrefix("/")
            .children(Arrays.asList(
                    MenuSubCodeVO.builder()
                            .index(0)
                            .menuId("1005")
                            .parentMenuId("admin_user")
                            .menuId("user-search")
                            .menuTitle("사용자 조회")
                            .url("/user/user-search")
                            .build()
            ))
            .build()),
    ADMIN_STATISTICS(MenuCodeVO.builder()
            .menuIdx(5)
            .menuId("admin_statistics")
            .menuTitle("접속 통계")
            .pathPrefix("/")
            .children(Arrays.asList(
                    MenuSubCodeVO.builder()
                            .index(0)
                            .menuId("1006")
                            .parentMenuId("admin_statistics")
                            .menuId("access-log-management")
                            .menuTitle("접속 로그관리")
                            .url("/statistics/access-log")
                            .build(),
                    MenuSubCodeVO.builder()
                            .index(1)
                            .menuId("1007")
                            .parentMenuId("admin_statistics")
                            .menuId("user-access-statistic")
                            .menuTitle("사용자별 접속 통계")
                            .url("/statistics/user")
                            .build(),
                    MenuSubCodeVO.builder()
                            .index(2)
                            .menuId("1008")
                            .parentMenuId("admin_statistics")
                            .menuId("menu-statistic")
                            .menuTitle("메뉴별 이용현황 통계")
                            .url("/statistics/menu")
                            .build()
            ))
            .build()),
    ADMIN_AUTHORITY(MenuCodeVO.builder()
            .menuIdx(6)
            .menuId("admin_authority")
            .menuTitle("권한 관리")
            .pathPrefix("/")
            .children(Arrays.asList(
            MenuSubCodeVO.builder()
                            .index(0)
                            .menuId("1009")
                            .parentMenuId("admin_authority")
                            .menuId("group-management")
                            .menuTitle("그룹별 관리")
                            .url("/authority/group-management")
                            .build()
            ))
                    .build()),
    ADMIN_PORTAL_SETTING(MenuCodeVO.builder()
            .menuIdx(7)
            .menuId("admin_portal_setting")
            .menuTitle("메인포탈 설정")
            .pathPrefix("/")
            .children(Arrays.asList(
                    MenuSubCodeVO.builder()
                            .index(0)
                            .menuId("1010")
                            .parentMenuId("admin_portal_setting")
                            .menuId("display-control")
                            .menuTitle("표출 제어")
                            .url("/portal-setting/display-control")
                            .build()
            ))
            .build())
    ;

    private final MenuCodeVO menu;

}
