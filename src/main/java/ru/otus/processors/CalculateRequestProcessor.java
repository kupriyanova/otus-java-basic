package ru.otus.processors;

import ru.otus.HttpRequest;
import ru.otus.exceptions.BadRequestException;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class CalculateRequestProcessor implements RequestProcessor {

    @Override
    public void process(HttpRequest request, OutputStream outputStream) throws IOException {
        if (!request.containsParameter("a")) {
            throw new BadRequestException("Отсутствует обязательный параметр 'a'");
        }
        if (!request.containsParameter("b")) {
            throw new BadRequestException("Отсутствует обязательный параметр 'b'");
        }

        int a, b;
        try {
            a = Integer.parseInt(request.getParam("a"));
        } catch (NumberFormatException e) {
            throw new BadRequestException("Неправильный формат параметра 'a': " + request.getParam("a"));
        }
        try {
            b = Integer.parseInt(request.getParam("b"));
        } catch (NumberFormatException e) {
            throw new BadRequestException("Неправильный формат параметра 'b': " + request.getParam("b"));
        }

        String result = String.format("%d + %d = %d", a, b, (a + b));
        String response = String.format("""
                HTTP/1.1 200 OK
                Content-Type: text/html;charset=utf-8
                
                <html><body><h1>%s</h1></body></html>""", result);
        outputStream.write(response.getBytes(StandardCharsets.UTF_8));
    }
}
