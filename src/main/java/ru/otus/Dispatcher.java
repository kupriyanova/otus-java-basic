package ru.otus;

import ru.otus.exceptions.BadRequestException;
import ru.otus.processors.*;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class Dispatcher {

    private final RequestProcessor defaultNotFoundRequestProcessor;
    private final RequestProcessor defaultInternalServerErrorRequestProcessor;
    private final Map<String, RequestProcessor> router;

    public Dispatcher() {
        this.router = new HashMap<>();
        this.router.put("/hello", new HelloRequestProcessor());
        this.router.put("/calculate", new CalculateRequestProcessor());
        this.defaultNotFoundRequestProcessor = new DefaultNotFoundRequestProcessor();
        this.defaultInternalServerErrorRequestProcessor = new DefaultInternalServerErrorRequestProcessor();
    }

    public void execute(HttpRequest request, OutputStream output) {
        try {
            if (!router.containsKey(request.getUri())) {
                defaultNotFoundRequestProcessor.process(request, output);
                return;
            }
            router.get(request.getUri()).process(request, output);
        } catch (BadRequestException e) {
            String response = String.format("""
                    HTTP/1.1 400 Bad Request
                    Content-Type: text/html;charset=utf-8
                    
                    <html><body><h3>%s</h3></body></html>
                    """, e.getMessage());
            try {
                output.write(response.getBytes(StandardCharsets.UTF_8));
            } catch (IOException ex) {
                System.out.println("Ну так не бывает...");
            }
        } catch (Exception e) {
            try {
                defaultInternalServerErrorRequestProcessor.process(request, output);
            } catch (IOException ex) {
                System.out.println("Ну так не бывает...");
            }
        }
    }
}
