package com.rxzh.data.dto.vivo.v2.resp;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.PropertyNamingStrategy;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonNaming(PropertyNamingStrategy.SnakeCaseStrategy.class)
public class Oauth2TokenResp {

        private String accessToken;
        private String refreshToken;
        private String tokenDate;
        private String refreshTokenDate;
    }