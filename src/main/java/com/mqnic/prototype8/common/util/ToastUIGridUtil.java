package com.mqnic.prototype8.common.util;

import com.mqnic.prototype8.common.domain.PageRequestDTO;
import com.mqnic.prototype8.common.domain.toastUI.ToastUIGridResponse;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

@Component
public class ToastUIGridUtil {

    /**
     * ToastUI Grid 응답 형식으로 변환
     * @param pageResult
     * @return
     */
    public <T> ToastUIGridResponse<T> toTUIGridResponse(PageImpl<T> pageResult) {
        ToastUIGridResponse.Pagination pagination = new ToastUIGridResponse.Pagination(
                pageResult.getNumber() + 1,
                pageResult.getTotalElements(),
                pageResult.getSize()
        );

        ToastUIGridResponse.Data<T> data = new ToastUIGridResponse.Data<>(
                pageResult.getContent(),
                pagination
        );

        return new ToastUIGridResponse<>(true, data);
    }

    public PageRequestDTO toPageRequestDTO(Pageable pageRequest) {
        Pageable pageable = PageRequest.of(pageRequest.getPageNumber()-1, pageRequest.getPageSize());
        int offset = (int) pageable.getOffset();
        int limit = pageable.getPageSize();

        return PageRequestDTO.builder()
                .offset(offset)
                .limit(limit)
                .pageable(pageable)
                .build();
    }
}
