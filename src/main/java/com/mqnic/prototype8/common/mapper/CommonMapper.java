package com.mqnic.prototype8.common.mapper;

import com.mqnic.prototype8.common.domain.*;
import com.mqnic.prototype8.common.domain.menu.FavoritMenuVO;
import com.mqnic.prototype8.common.domain.menu.MenuVO;
import com.mqnic.prototype8.common.domain.menu.NewMenuVO;
import org.egovframe.rte.psl.dataaccess.mapper.Mapper;


import java.util.List;

@Mapper
public interface CommonMapper {

    int insertFile(FileVO fileVO);

    int insertFileDetail(FileDetailVO fileDetailVO);

    String selectNewAttflId(String mgmtType);

    FileVO selectFileByAttflId(String attflId);

    List<FileDetailVO> selectFileDetailsByAttflId(String attflId);

    FileDetailVO selectFileNmAndPath(String attflId, Long attflSeq);

    void deleteFileDetail(String attflId, Long attflSeq);

    void deleteFile(String attflId);

    void deleteAllFileDetail(String attflId);

    WeatherVO getLocalWeather(WeatherVO weatherVO);

    List<MenuVO> getAllMenu();

    List<NewMenuVO> getAllMenuByDB();
    List<NewMenuVO> getAllMenuByLevel(String level);

    List<NewMenuVO> getHeaderMenu(NewMenuVO newMenuVO);

    List<NewMenuVO> getSidebarMenu(NewMenuVO newMenuVO);

    List<FavoritMenuVO> getFavoritMenus(String favoritMenuVO);

    void deleteFavoriteMenus(String userId);

    void insertFavoriteMenus(List<FavoritMenuVO> favoritMenuList);

}

