package ru.otus.server;

public class ServerApp {
    public static void main(String[] args) {
        int port = 8189;
        new Server(port).start();
    }
}


//Описание/Пошаговая инструкция выполнения домашнего задания:
//
//    Добавьте пользователям роли: USER, ADMIN
//    Для пользователей с ролью ADMIN реализуйте возможность отключения пользователей от чата с помощью команды «/kick username»