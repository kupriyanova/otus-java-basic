package ru.otus.processors;

import ru.otus.HttpRequest;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class HelloRequestProcessor implements RequestProcessor {

    @Override
    public void process(HttpRequest request, OutputStream outputStream) throws IOException {
        String response = """
                            HTTP/1.1 200 OK
                            Content-Type: text/html
                            
                            <html><body><h1>Hello World</h1><h2>Demo</h2></body></html>""";
        outputStream.write(response.getBytes(StandardCharsets.UTF_8));
    }
}
