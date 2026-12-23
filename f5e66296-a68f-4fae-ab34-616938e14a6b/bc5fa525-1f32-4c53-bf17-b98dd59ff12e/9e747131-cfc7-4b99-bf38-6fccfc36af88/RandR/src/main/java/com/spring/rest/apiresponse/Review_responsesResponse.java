package com.spring.rest.apiresponse;


import com.spring.rest.model.Review_responses;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Response wrapper for Configuration data")
public class Review_responsesResponse {

    @Schema(description = "Wrapped API response for configurations")
    private ApiResponseLocal<Review_responses> response;

    public Review_responsesResponse(ApiResponseLocal<Review_responses> response) {
        this.response = response;
    }

    public ApiResponseLocal<Review_responses> getResponse() {
        return response;
    }

    public void setResponse(ApiResponseLocal<Review_responses> response) {
        this.response = response;
    }
}
