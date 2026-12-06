package ru.otus.processors;

import ru.otus.HttpRequest;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class DefaultInternalServerErrorRequestProcessor implements RequestProcessor {

    @Override
    public void process(HttpRequest request, OutputStream outputStream) throws IOException {
        String response = """
                            HTTP/1.1 500 Internal Server Error
                            Content-Type: text/html
                            
                            <html><body><h1>500 Internal Server Error</h1></body></html>""";
        outputStream.write(response.getBytes(StandardCharsets.UTF_8));
    }
}

//  String response = "" +
//        "HTTP/1.1 400 Bad Request\r\n" +
//        "Content-Type: text/html;charset=utf-8\r\n" +
//        "\r\n" +
//        "<html><body><h3>" + e.getMessage() + "</h3></body></html>";