package com.mqnic.prototype8.prototype;

import com.mqnic.prototype8.common.domain.toastUI.ToastUIGridResponse;
import com.mqnic.prototype8.prototype.domain.PrototypeVO;
import com.mqnic.prototype8.prototype.service.PrototypeService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class PrototypeRestController {

    private final PrototypeService prototypeService;

    /**
     * 목록 조회 예시
     * @param pageable
     * @return
     */
    @GetMapping("/getPrototypeList")
    public ToastUIGridResponse<PrototypeVO> getPrototypeList(Pageable pageable) {
        return prototypeService.getPrototypeList(pageable);
    }

}
