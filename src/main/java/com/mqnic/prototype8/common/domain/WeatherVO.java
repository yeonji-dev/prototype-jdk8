package com.mqnic.prototype8.common.domain;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Builder
@Data
public class WeatherVO {
    private String regionCode;
    private String weatherCode;
    private LocalDateTime recordedAt;
}
