package org.example;

import io.avaje.http.api.Controller;
import io.avaje.http.api.Get;

@Controller("/endpoints")
public class SomeController {
    @Get("/hello")
    public String result() {
        return "hi!";
    }
}
