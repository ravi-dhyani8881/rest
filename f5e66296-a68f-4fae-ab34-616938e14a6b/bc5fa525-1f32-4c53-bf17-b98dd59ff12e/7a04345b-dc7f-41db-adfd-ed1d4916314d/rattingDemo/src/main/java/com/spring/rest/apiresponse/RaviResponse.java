package com.spring.rest.apiresponse;


import com.spring.rest.model.Ravi;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Response wrapper for Configuration data")
public class RaviResponse {

    @Schema(description = "Wrapped API response for configurations")
    private ApiResponseLocal<Ravi> response;

    public RaviResponse(ApiResponseLocal<Ravi> response) {
        this.response = response;
    }

    public ApiResponseLocal<Ravi> getResponse() {
        return response;
    }

    public void setResponse(ApiResponseLocal<Ravi> response) {
        this.response = response;
    }
}
