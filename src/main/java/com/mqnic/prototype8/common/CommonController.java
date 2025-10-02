package com.mqnic.prototype8.common;


import com.mqnic.prototype8.common.domain.FileDetailVO;
import com.mqnic.prototype8.common.domain.menu.FavoritMenuVO;
import com.mqnic.prototype8.common.domain.menu.MenuResponseDTO;
import com.mqnic.prototype8.common.domain.menu.MenuVO;
import com.mqnic.prototype8.common.domain.menu.NewMenuVO;
import com.mqnic.prototype8.common.service.CommonService;
import com.mqnic.prototype8.common.util.file.FileUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RequestMapping("/cmm")
@Controller
@RequiredArgsConstructor
public class CommonController {

    private final CommonService commonService;
    private final FileUtil fileUtil;


    @PostMapping("/getMenuCode")
    public ResponseEntity<List<MenuVO>> getMenuCode(@RequestBody(required = false) Map<String, String> param) {
        return ResponseEntity.ok(commonService.getAllMenu());
    }

    @PostMapping("/getMenuCodeByDB")
    public ResponseEntity<List<NewMenuVO>> getMenuCodeByDB(@RequestBody(required = false) Map<String, String> param) {
        return ResponseEntity.ok(commonService.getAllMenuByDB());
    }


    @PostMapping("/getHeaderMenuCode")
    public ResponseEntity<List<NewMenuVO>> getHeaderMenuCode(@RequestBody(required = false) Map<String, String> param) {
        return ResponseEntity.ok(commonService.getHeaderMenu(NewMenuVO.builder().parentId(Integer.valueOf(param.get("parentId"))).build()));
    }

    @PostMapping("/getSidebarMenuCode")
    public ResponseEntity<List<NewMenuVO>> getSidebarMenuCode(@RequestBody(required = false) Map<String, String> param) {
        return ResponseEntity.ok(commonService.getSidebarMenu(NewMenuVO.builder().parentId(Integer.valueOf(param.get("parentId"))).build()));
    }




    @PostMapping("/getMenusAndFavoriteMenus")
    public ResponseEntity<MenuResponseDTO> getMenusAndFavoriteMenus(@RequestBody(required = false) Map<String, String> param) {
        return ResponseEntity.ok(commonService.getMenusAndFavoriteMenus(param.get("userId")));
    }

    @PostMapping("/updateFavoriteMenus/{userId}")
    public ResponseEntity updateFavoriteMenus(@PathVariable String userId, @RequestBody List<FavoritMenuVO> favoritMenuVOS) {
        HashMap<String,Object> response = new HashMap<>();

        try {
            commonService.updateFavoriteMenus(userId,favoritMenuVOS);
            response.put("isSuccess", true);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            response.put("isSuccess", false);
        }

        return ResponseEntity.ok(response);
    }




    @GetMapping("/getFile")
    public ResponseEntity getFile(@RequestParam String attflId, @RequestParam Long attflSeq,
                                  @RequestParam(defaultValue = "N") String isThumbnail) throws IOException {
        FileDetailVO fileDetailVO = commonService.selectFileNmAndPath(attflId, attflSeq);
        return fileUtil.getFile(fileDetailVO, isThumbnail);
    }
}
