package com.example.url_shortener.models;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.UUID;

@JsonIgnoreProperties(ignoreUnknown = false)
@Document(collection = "urls")
public class Url {
    @Id
    private String id = UUID.randomUUID().toString();
    private String originalUrl;

    public String getId(){
        return id;
    }
    public String getOriginalUrl(){
        return originalUrl;
    }
    public void setOriginalUrl(String url){
        this.originalUrl = url;
    }
}
