package com.mqnic.prototype8.common.config;

import com.mqnic.prototype8.common.domain.WeatherVO;
import com.mqnic.prototype8.common.service.CommonService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@RequiredArgsConstructor
@ControllerAdvice
public class GlobalControllerAdvice {

    private final CommonService commonService;

    @ModelAttribute("weatherImage")
    public String addWeatherImage() {

        WeatherVO requestWeatherVO = WeatherVO.builder().regionCode("11").build();
        WeatherVO localWeather = commonService.getLocalWeather(requestWeatherVO);

        if (localWeather == null || localWeather.getWeatherCode() == null) {
            return "/images/common/weather_proto.png";
        }

        if (localWeather.getWeatherCode().equals("SU")) {
            return "/images/common/weather_sunny.png";
        }

        if (localWeather.getWeatherCode().equals("RN")) {
            return "/images/common/weather_rainy.png";
        }

        return "/images/common/weather_proto.png";
    }

}
