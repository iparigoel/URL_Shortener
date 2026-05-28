package com.example.url_shortener.controller;
import com.example.url_shortener.models.Url;
import com.example.url_shortener.DTO.UrlGetResponse;
import com.example.url_shortener.DTO.UrlSaveResponse;
import com.example.url_shortener.repository.UrlRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/url")
public class UrlController {
    private final UrlRepository repo;
    public UrlController(UrlRepository repo){
        this.repo = repo;
    }

    private boolean isValidUrl(String url) {
        try {
            java.net.URI uri = new java.net.URI(url);

            return uri.getScheme() != null &&
                    (uri.getScheme().equals("http") ||
                            uri.getScheme().equals("https"));

        } catch (Exception e) {
            return false;
        }
    }

    @PostMapping
    public ResponseEntity<UrlSaveResponse> originalUrl(@RequestBody Url request) {
        try {
            if(request.getOriginalUrl().isEmpty()) {
                throw new Exception("originalUrl provided is empty");
            }
            if(!isValidUrl(request.getOriginalUrl())) throw new Exception("Url is invalid");

            Url u = new Url();
            u.setOriginalUrl(request.getOriginalUrl());
            Url save = repo.save(u);
            UrlSaveResponse response = new UrlSaveResponse(save.getId(), "");
            return ResponseEntity.ok(response);
        } catch (Exception ex) {
            UrlSaveResponse response = new UrlSaveResponse("", ex.getMessage());
            return ResponseEntity.status(400).body(response);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<UrlGetResponse> shortUrl(@PathVariable("id") String id){
        try {
            Optional<Url> url = repo.findById(id);
            if (url.isEmpty()) {
                throw new Exception("Invalid shorUrl provided");
            }

            UrlGetResponse urlGetResponse = new UrlGetResponse(url.get().getOriginalUrl(), "");
            return ResponseEntity.ok(urlGetResponse);
        } catch (Exception ex) {
            UrlGetResponse urlGetResponse = new UrlGetResponse("", ex.getMessage());
            return ResponseEntity.status(400).body(urlGetResponse);
        }
    }
}
