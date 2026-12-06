package com.spring.rest.apiresponse;


import com.spring.rest.model.LIKE;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Response wrapper for Configuration data")
public class LIKEResponse {

    @Schema(description = "Wrapped API response for configurations")
    private ApiResponseLocal<LIKE> response;

    public LIKEResponse(ApiResponseLocal<LIKE> response) {
        this.response = response;
    }

    public ApiResponseLocal<LIKE> getResponse() {
        return response;
    }

    public void setResponse(ApiResponseLocal<LIKE> response) {
        this.response = response;
    }
}
