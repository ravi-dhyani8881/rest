package com.spring.rest.model;

import java.io.Serializable;
import java.util.Date;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data // Generates getters, setters, toString, equals, hashCode
@NoArgsConstructor // Generates a no-argument constructor (required by Jackson for deserialization)
@AllArgsConstructor // Generates a constructor with all fields
@JsonInclude(JsonInclude.Include.NON_NULL) 
public class Reviews implements Serializable {


    @JsonProperty("ID")
    private String id;

    private String content_id;

    private String user_id;

    private String rating;

    private String comment;

    private String created_at;


/*

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String id;
    private String content_id;
    private String user_id;
    private String rating;
    private String comment;
    private String created_at;

*/

    @JsonProperty("ID")
    public String getId() {
        return id;
    }

    @JsonProperty("ID")
    public void setId( String id) {
        this.id = id;
    }

    public String getContent_id() {
        return content_id;
    }

    public void setContent_id( String content_id) {
        this.content_id = content_id;
    }

    public String getUser_id() {
        return user_id;
    }

    public void setUser_id( String user_id) {
        this.user_id = user_id;
    }

    public String getRating() {
        return rating;
    }

    public void setRating( String rating) {
        this.rating = rating;
    }

    public String getComment() {
        return comment;
    }

    public void setComment( String comment) {
        this.comment = comment;
    }

    public String getCreated_at() {
        return created_at;
    }

    public void setCreated_at( String created_at) {
        this.created_at = created_at;
    }
}