package com.example.url_shortener.repository;
import com.example.url_shortener.models.Url;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UrlRepository extends MongoRepository<Url, String>{

}
