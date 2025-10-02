package com.mqnic.prototype8.common.domain;

import lombok.*;
import org.apache.ibatis.type.Alias;
import org.springframework.data.domain.Pageable;

@Getter
@Setter
@Builder
@Alias("PageRequestDTO")
@NoArgsConstructor
@AllArgsConstructor
public class PageRequestDTO {
    private int offset;
    private int limit;
    private Pageable pageable;
    private String sort;
    private String searchType;
    private String keyword;
}
