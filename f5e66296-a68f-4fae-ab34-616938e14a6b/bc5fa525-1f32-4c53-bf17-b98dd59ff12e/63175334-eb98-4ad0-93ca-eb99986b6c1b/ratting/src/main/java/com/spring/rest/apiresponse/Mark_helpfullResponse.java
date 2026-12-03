package com.spring.rest.apiresponse;


import com.spring.rest.model.Mark_helpfull;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Response wrapper for Configuration data")
public class Mark_helpfullResponse {

    @Schema(description = "Wrapped API response for configurations")
    private ApiResponseLocal<Mark_helpfull> response;

    public Mark_helpfullResponse(ApiResponseLocal<Mark_helpfull> response) {
        this.response = response;
    }

    public ApiResponseLocal<Mark_helpfull> getResponse() {
        return response;
    }

    public void setResponse(ApiResponseLocal<Mark_helpfull> response) {
        this.response = response;
    }
}
