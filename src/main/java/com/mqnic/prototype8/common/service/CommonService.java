package com.mqnic.prototype8.common.service;

import com.mqnic.prototype8.common.domain.FileDetailVO;
import com.mqnic.prototype8.common.domain.FileVO;
import com.mqnic.prototype8.common.domain.WeatherVO;
import com.mqnic.prototype8.common.domain.menu.FavoritMenuVO;
import com.mqnic.prototype8.common.domain.menu.MenuResponseDTO;
import com.mqnic.prototype8.common.domain.menu.MenuVO;
import com.mqnic.prototype8.common.domain.menu.NewMenuVO;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface CommonService {

    /**
     * [권장]
     * 파일 업로드 기능은 아래 메서드 활용하여 처리하는것 권장
     * generateAttflId, saveFiles, insertFileInfoToDB
     */
    String generateAttflId(String mgmtType);

    String uploadFiles(List<MultipartFile> multipartFiles, String attflId, String mgmtType);

    String registerFiles(List<MultipartFile> multipartFiles, FileVO fileMetaInfo);

    FileVO selectFilesByAttflId(String attflId);

    FileDetailVO selectFileNmAndPath(String attflId, Long attflSeq);

    void deleteTargetFiles(String attflId, List<Long> deleteFileList);

    void deleteAllFiles(String attflId);

    WeatherVO getLocalWeather(WeatherVO weatherVO);

    List<MenuVO> getAllMenu();

    List<NewMenuVO> getAllMenuByDB();

    List<NewMenuVO> getHeaderMenu(NewMenuVO newMenuVO);

    List<NewMenuVO> getSidebarMenu(NewMenuVO newMenuVO);

    MenuResponseDTO getMenusAndFavoriteMenus(String userId);

    void updateFavoriteMenus(String userId, List<FavoritMenuVO> favoriteMenuIds);

}
