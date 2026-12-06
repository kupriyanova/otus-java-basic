package ru.otus.processors;

import ru.otus.HttpRequest;

import java.io.IOException;
import java.io.OutputStream;

public interface RequestProcessor {

    void process(HttpRequest request, OutputStream outputStream) throws IOException;
}
