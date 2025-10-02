package com.mqnic.prototype8.prototype;


import com.mqnic.prototype8.common.domain.PageRequestDTO;
import com.mqnic.prototype8.common.domain.toastUI.ToastUIGridResponse;
import com.mqnic.prototype8.common.enums.MgmtTypes;
import com.mqnic.prototype8.common.mapper.CommonMapper;
import com.mqnic.prototype8.common.util.excel_module.excel.ExcelFile;
import com.mqnic.prototype8.common.util.excel_module.excel.onesheet.OneSheetExcelFile;
import com.mqnic.prototype8.prototype.domain.PrototypeExcelUploadVO;
import com.mqnic.prototype8.prototype.domain.PrototypeVO;
import com.mqnic.prototype8.prototype.service.PrototypeService;
import com.poiji.bind.Poiji;
import javax.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import org.springframework.data.domain.Pageable;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

@RequiredArgsConstructor
@Controller
public class PrototypeController {

    private final PrototypeService prototypeService;
    private final CommonMapper commonMapper;

    /**
     * 메인페이지
     * @return
     */
    @GetMapping({"", "/", "/prototype1-1"})
    public String getPrototype() {
        return "htmls/prototype/prototype";
    }

    @GetMapping("/prototype1-1/{id}")
    public String getPrototype(@PathVariable String id,
                              ModelMap modelMap) {
//        PageVO pageVO = PageVO.builder()
//                .bno(id)
//                .build();
//
//        PrototypeVO prototypeVO = prototypeService.getPrototype(pageVO);
//
//        modelMap.addAttribute("infos", prototypeVO);

        return "htmls/prototype/prototypeDetail";
    }

    /**
     * 목록 엑셀 다운로드 예시
     * @param pageRequestDTO
     * @return
     * @throws IOException
     */
    @GetMapping("/prototype1-1/excel")
    public ResponseEntity<byte[]> downloadPrototypeExcel(@ModelAttribute PageRequestDTO pageRequestDTO) throws IOException {
        return prototypeService.getPrototypeListExcel(pageRequestDTO);
    }

    @GetMapping("/register")
    public String getPrototypeRegister(ModelMap modelMap) {
        return "htmls/prototype/prototypeRegister";
    }

    @GetMapping("/modify/{bno}")
    public String getPrototypeModify(@PathVariable String bno,
                                   ModelMap modelMap) {

//        PageVO pageVO = PageVO.builder()
//                .bno(bno)
//                .build();

//        PrototypeVO prototype = prototypeService.getPrototype(pageVO);
//        modelMap.addAttribute("infos", prototype);

        return "htmls/prototype/prototypeModify";
    }

    @PostMapping("/register")
    public ResponseEntity registerExample(@ModelAttribute PrototypeVO exampleVO) {
        HashMap<String,Object> response = new HashMap<>();

        try {
            prototypeService.registerPrototype(exampleVO);
            response.put("isSuccess", true);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            response.put("isSuccess", false);
        }

        return ResponseEntity.ok(response);
    }

    @PutMapping("/modify")
    public ResponseEntity modifyPrototype(@ModelAttribute PrototypeVO prototypeVO) {
        HashMap<String,Object> response = new HashMap<>();

        try {
            prototypeService.modifyPrototype(prototypeVO);
            response.put("isSuccess", true);
        } catch (Exception e) {
            response.put("isSuccess", false);
        }

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/prototype1-1/{id}")
    public ResponseEntity deleteExample(@PathVariable String id, @RequestParam String attflId) {
        HashMap<String,Object> response = new HashMap<>();

        try {
            prototypeService.deletePrototype(id, MgmtTypes.EXAMPLES.getValue(), attflId);
            response.put("isSuccess", true);
        } catch (Exception e) {
            response.put("isSuccess", false);
        }

        return ResponseEntity.ok(response);
    }

    @GetMapping("/getPrototypeExcelTemplate")
    public void downloadStatisticsExcel(HttpServletResponse response) throws IOException {
        List<PrototypeExcelUploadVO> excelTemplate = new ArrayList<>();
        ExcelFile<PrototypeExcelUploadVO> excelFile = new OneSheetExcelFile<>(excelTemplate, PrototypeExcelUploadVO.class, commonMapper);

        excelFile.write(makeTitleWithDate("PROTOTYPE_UPLOAD_TEMPLATE"), response);
    }

    @PostMapping("/getPrototypeList/uploadExcel")
    public ResponseEntity uploadExcel(MultipartHttpServletRequest request) throws IOException {

        HashMap<String, Object> response = new HashMap<>();
        List<PrototypeExcelUploadVO> prototypeExcelUploadVOS = null;
        try {
            File file = transferFile(request);
            prototypeExcelUploadVOS = Poiji.fromExcel(file, PrototypeExcelUploadVO.class);

            prototypeService.registerExcel(prototypeExcelUploadVOS);

            response.put("isSuccess", true);
        } catch (Exception e) {
            response.put("isSuccess", false);
        }

        return ResponseEntity.ok(response);
    }


    private String makeTitleWithDate(String title) {
        LocalDate currentDate = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        return "attachment;filename="+title+currentDate.format(formatter)+".xlsx";
    }

    private File transferFile(MultipartHttpServletRequest request) throws IOException {
        MultipartFile file = null;
        Iterator<String> mIterator = request.getFileNames();

        if(mIterator.hasNext()) {
            file = request.getFile(mIterator.next());
        }

        File tempFile = File.createTempFile("temp", ".xlsx");

        file.transferTo(tempFile);

        return tempFile;
    }

}
