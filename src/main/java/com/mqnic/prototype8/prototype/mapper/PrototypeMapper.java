package com.mqnic.prototype8.prototype.mapper;

import com.mqnic.prototype8.common.domain.PageRequestDTO;
import com.mqnic.prototype8.common.domain.PageVO;
import com.mqnic.prototype8.prototype.domain.PrototypeExcelUploadVO;
import com.mqnic.prototype8.prototype.domain.PrototypeExcelVO;
import com.mqnic.prototype8.prototype.domain.PrototypeVO;
import org.apache.ibatis.cursor.Cursor;
import org.egovframe.rte.psl.dataaccess.mapper.Mapper;

import java.util.List;

@Mapper
public interface PrototypeMapper {

    int getPrototypeListCnt(PageRequestDTO pageRequestDTO);

    PrototypeVO getPrototype(PageVO pageVO);

    List<PrototypeVO> getPrototypeList(PageRequestDTO pageRequestDTO);

    Cursor<PrototypeVO> getPrototypeListExcel(PageRequestDTO pageRequestDTO);

    void registerPrototypeData(PrototypeExcelUploadVO prototypeExcelVO);

    void registerPrototype(PrototypeVO prototypeVO);

    void deletePrototype(String id);

    void modifyPrototype(PrototypeVO prototypeVO);
}
