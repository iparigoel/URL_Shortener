# URL Shortener

A simple and efficient URL Shortener built using Spring Boot and MongoDB. The application allows users to submit long URLs and receive unique UUID-based short URLs. Users can also provide the short URL to retrieve the original long URL.

---

## Features

* Generate short URLs from long URLs
* UUID-based unique short link generation
* Retrieve original URLs using short URLs
* RESTful API architecture
* Store URL mappings in MongoDB
* Exception handling and validation

---

## Tech Stack

* Java
* Spring Boot
* Spring Web
* Spring Data MongoDB
* MongoDB
* Maven

---

## Project Structure

```text
src
 ├── controller
 ├── repository
 ├── model
 └── dto
```

---

## API Endpoints

### Create Short URL

```http
POST 
```

### Request Body

```json
{
  "originalUrl": "https://example.com/very/long/url"
}
```

### Response

```json
{
  "shortUrl": "http://localhost:8080/abc123"
}
```

---

### Get Original URL

```http
GET /{id}
```

### Response

```json
{
  "originalUrl": "https://example.com/very/long/url"
}
```

---

## MongoDB Schema

Example document:

```json
{
  "id": "665a9c9f3f7b7c12d7a1",
  "originalUrl": "https://example.com",
  "shortUrl": "abc123"
}
```

---

## How It Works

1. User submits a long URL
2. Backend generates a unique UUID-based short ID
3. URL mapping is stored in MongoDB
4. Short URL is returned to the user
5. User provides the short URL to retrieve the original URL

---

## Running the Project

### Clone Repository

```bash
git clone https://github.com/iparigoel/URL_Shortener
cd url-shortener
```

### Configure MongoDB

Update `application.properties`:

```properties
spring.data.mongodb.uri=mongodb://localhost:27017/urlshortener
```

### Run Application

```bash
mvn spring-boot:run
```

---

## Future Improvements

* Custom short aliases
* URL expiration
* Click analytics
* Authentication and user accounts
* Rate limiting
