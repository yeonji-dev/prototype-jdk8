package com.mqnic.prototype8.prototype.service;

import com.mqnic.prototype8.common.domain.FileVO;
import com.mqnic.prototype8.common.domain.PageRequestDTO;
import com.mqnic.prototype8.common.domain.PageVO;
import com.mqnic.prototype8.common.domain.toastUI.ToastUIGridResponse;
import com.mqnic.prototype8.common.enums.FileMgmtDetailType;
import com.mqnic.prototype8.common.enums.MgmtTypes;
import com.mqnic.prototype8.common.service.CommonService;
import com.mqnic.prototype8.common.service.ExcelDownloadService;
import com.mqnic.prototype8.common.util.ToastUIGridUtil;
import com.mqnic.prototype8.common.util.file.FileUtil;
import com.mqnic.prototype8.prototype.domain.PrototypeExcelUploadVO;
import com.mqnic.prototype8.prototype.domain.PrototypeVO;
import com.mqnic.prototype8.prototype.mapper.PrototypeMapper;
import com.mqnic.prototype8.prototype.enums.excel.CollectionExcelTemplate;
import lombok.RequiredArgsConstructor;
import org.apache.ibatis.cursor.Cursor;
import org.springframework.data.domain.PageImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Pageable;

import java.io.IOException;
import java.util.List;
import java.util.Objects;

@RequiredArgsConstructor
@Service
@Transactional
public class PrototypeServiceImpl implements PrototypeService{

    private final PrototypeMapper prototypeMapper;
    private final CommonService commonService;
    private final FileUtil fileUtil;
    private final ToastUIGridUtil toastUIGridUtil;
    private final ExcelDownloadService excelDownloadService;


    @Override
    public PrototypeVO getPrototype(PageVO pageVO) {

        PrototypeVO prototypeVO = prototypeMapper.getPrototype(pageVO);

        if(prototypeVO.getAttflId() != null){
            FileVO fileVO = commonService.selectFilesByAttflId(prototypeVO.getAttflId());
            prototypeVO.setFileVO(fileVO);
        }


        return prototypeVO;
    }

    @Override
    public ToastUIGridResponse<PrototypeVO> getPrototypeList(Pageable pageable) {
        PageRequestDTO pageRequestDTO = toastUIGridUtil.toPageRequestDTO(pageable);

        List<PrototypeVO> content = prototypeMapper.getPrototypeList(pageRequestDTO);
        long total = prototypeMapper.getPrototypeListCnt(pageRequestDTO);

        return toastUIGridUtil.toTUIGridResponse(new PageImpl<>(content, pageRequestDTO.getPageable(), total));
    }

    @Override
    public ResponseEntity<byte[]> getPrototypeListExcel(PageRequestDTO pageRequestDTO) throws IOException {
        Cursor<PrototypeVO> prototypeListExcel = prototypeMapper.getPrototypeListExcel(pageRequestDTO);
        return excelDownloadService.downloadExcel(prototypeListExcel, CollectionExcelTemplate.PROTOTYPE_LIST.getPath(), "목록", "default");
    }

    @Override
    public void registerExcel(List<PrototypeExcelUploadVO> prototypeExcelUploadVOS) {
        for (PrototypeExcelUploadVO prototypeExcelVO : prototypeExcelUploadVOS) {
            prototypeMapper.registerPrototypeData(prototypeExcelVO);
        }
    }

    @Override
    public void registerPrototype(PrototypeVO prototypeVO) {
        String attflId = commonService.registerFiles(prototypeVO.getFileLists(), FileVO.builder().mgmtType(MgmtTypes.EXAMPLES.getValue())
                .fileMgmtDetailType(FileMgmtDetailType.COMMON_IMAGE)
                .attflIstc(prototypeVO.getAttflIstc())
                .build());

        prototypeVO.setAttflId(attflId);

        prototypeMapper.registerPrototype(prototypeVO);
    }

    @Override
    public void deletePrototype(String id, String value, String attflId) {
        prototypeMapper.deletePrototype(id);

        if(attflId != null && !attflId.equals("undefined")) {
            commonService.deleteAllFiles(attflId);
        }
    }

    @Transactional
    @Override
    public void modifyPrototype(PrototypeVO prototypeVO) {

        prototypeVO.setAttflId(commonService.uploadFiles(prototypeVO.getFileLists(), prototypeVO.getAttflId(), ""));

        if(prototypeVO.getAttflId() != null && !prototypeVO.getAttflId().equals("undefined")) {
            commonService.deleteTargetFiles(
                    Objects.requireNonNull(prototypeVO.getAttflId()), prototypeVO.getDeleteFileList());
        }

        prototypeMapper.modifyPrototype(prototypeVO);
    }

//    public PageVO getpageVO(PageVO requestPage){
//
//        PageVO pageVO = PageVO.builder()
//                .pageSize(requestPage.getPageSize())
//                .rangeSize(requestPage.getRangeSize())
//                .curPage(requestPage.getCurPage())
//                .searchType(requestPage.getSearchType())
//                .lang(requestPage.getLang())
//                .keyword(requestPage.getKeyword())
//                .build();
//
//        return pageVO;
//    }
}
