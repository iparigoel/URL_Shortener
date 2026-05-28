package com.example.url_shortener.DTO;

public class UrlGetResponse {
    public String originalUrl;
    public String error;

    public UrlGetResponse(String originalUrl, String error) {
        this.originalUrl = originalUrl;
        this.error = error;
    }
}
