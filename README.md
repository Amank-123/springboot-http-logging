# Spring Boot HTTP Logging

A reusable Spring Boot library for logging HTTP requests and responses.

## Features

- Automatic Spring Boot configuration.
- HTTP request and response logging through a servlet filter.
- Easy integration into Spring Boot applications.
- No manual filter registration required.

## Technologies

- Java 21
- Spring Boot
- Maven
- Jakarta Servlet API
- SLF4J

## Installation

Once published to Maven Central, add the following dependency to your `pom.xml`:

```xml
<dependency>
    <groupId>io.github.amank-123</groupId>
    <artifactId>spring-boot-http-logging</artifactId>
    <version>0.1.0</version>
</dependency>
```

## Usage

Add the dependency to your Spring Boot application. The library's auto-configuration will register the HTTP logging filter automatically.

## Source Code

https://github.com/Amank-123/springboot-http-logging
