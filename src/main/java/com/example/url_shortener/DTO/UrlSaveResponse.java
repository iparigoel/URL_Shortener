package com.example.url_shortener.DTO;

public class UrlSaveResponse {
    public String shortUrl;
    public String error;

    public UrlSaveResponse(String shortUrl, String error) {
        this.shortUrl = shortUrl;
        this.error = error;
    }
}
