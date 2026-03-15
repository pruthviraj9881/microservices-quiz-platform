package com.example.Question.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Response {
    @Id
    private int id;
    private String response;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getResponse() {
        return response;
    }

    public void setResponse(String response) {
        this.response = response;
    }

    public Response() {
    }

    public Response(int id, String response) {
        this.id = id;
        this.response = response;
    }
}
