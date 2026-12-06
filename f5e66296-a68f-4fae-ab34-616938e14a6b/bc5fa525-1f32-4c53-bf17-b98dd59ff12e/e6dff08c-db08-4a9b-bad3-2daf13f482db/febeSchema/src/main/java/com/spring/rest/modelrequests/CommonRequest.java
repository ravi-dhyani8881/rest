package com.spring.rest.modelrequests;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CommonRequest {


    // --- Fields ---

    private String area;


    // --- Getters & Setters ---


    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }


}
