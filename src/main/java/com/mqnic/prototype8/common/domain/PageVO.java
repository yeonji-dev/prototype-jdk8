package com.mqnic.prototype8.common.domain;

import lombok.*;
import org.apache.ibatis.type.Alias;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

@Getter
@Setter
@Builder
@Alias("PageVO")
@NoArgsConstructor
@AllArgsConstructor
public class PageVO {

    private int offset;
    private int limit;

}
