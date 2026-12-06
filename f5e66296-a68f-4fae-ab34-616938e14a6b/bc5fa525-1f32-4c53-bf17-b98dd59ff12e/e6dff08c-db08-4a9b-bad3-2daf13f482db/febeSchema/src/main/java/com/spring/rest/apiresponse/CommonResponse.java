package com.spring.rest.apiresponse;


import com.spring.rest.model.Common;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Response wrapper for Configuration data")
public class CommonResponse {

    @Schema(description = "Wrapped API response for configurations")
    private ApiResponseLocal<Common> response;

    public CommonResponse(ApiResponseLocal<Common> response) {
        this.response = response;
    }

    public ApiResponseLocal<Common> getResponse() {
        return response;
    }

    public void setResponse(ApiResponseLocal<Common> response) {
        this.response = response;
    }
}
