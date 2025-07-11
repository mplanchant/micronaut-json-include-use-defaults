package com.example;

import com.example.model.MyClass;
import com.example.model.MyClassTwo;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.Body;
import io.micronaut.http.annotation.Post;
import io.micronaut.http.client.annotation.Client;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

@Client("https://echo.free.beeceptor.com")
public interface MyClient {

    @Post("/post")
    HttpResponse<String> post(@Body @NotNull @Valid final MyClassTwo request);

    @Post("/post")
    HttpResponse<String> post(@Body @NotNull @Valid final MyClass request);
}
