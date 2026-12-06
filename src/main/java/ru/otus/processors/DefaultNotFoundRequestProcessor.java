package ru.otus.processors;

import ru.otus.HttpRequest;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class DefaultNotFoundRequestProcessor implements RequestProcessor {

    @Override
    public void process(HttpRequest request, OutputStream outputStream) throws IOException {
        String response = """
                            HTTP/1.1 404 Not Found
                            Content-Type: text/html
                            
                            <html><body><h1>Page Not Found</h1></body></html>""";
        outputStream.write(response.getBytes(StandardCharsets.UTF_8));
    }
}
