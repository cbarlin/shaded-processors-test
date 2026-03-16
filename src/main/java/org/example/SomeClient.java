package org.example;

import io.avaje.http.api.Client;
import io.avaje.http.api.Get;

@Client("/endpoints")
public interface SomeClient {

    @Get("/hello")
    String hello();
}
