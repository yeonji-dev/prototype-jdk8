package com.mqnic.prototype8.prototype.service;

import com.mqnic.prototype8.common.domain.PageRequestDTO;
import com.mqnic.prototype8.common.domain.PageVO;
import com.mqnic.prototype8.common.domain.toastUI.ToastUIGridResponse;
import com.mqnic.prototype8.prototype.domain.PrototypeExcelUploadVO;
import com.mqnic.prototype8.prototype.domain.PrototypeExcelVO;
import com.mqnic.prototype8.prototype.domain.PrototypeVO;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

public interface PrototypeService {

    PrototypeVO getPrototype(PageVO pageVO);

    ToastUIGridResponse<PrototypeVO> getPrototypeList(Pageable pageable);

    ResponseEntity<byte[]> getPrototypeListExcel(PageRequestDTO pageRequestDTO) throws IOException;

    void registerExcel(List<PrototypeExcelUploadVO> prototypeExcelUploadVOS);

    void registerPrototype(PrototypeVO exampleVO);

    void deletePrototype(String id, String value, String attflId);

    void modifyPrototype(PrototypeVO prototypeVO);
}
