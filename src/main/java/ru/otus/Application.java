package ru.otus;

public class Application {

    public static void main(String[] args) {

        r1();
        r2();

    }


    // Реализация №1
    //
    //  Реализуйте метод, который создает double массив длиной 100_000_000 элементов
    //  Метод должен должен циклом for пройти по каждому элементу и посчитать его значение по формуле: array[i] = 1.14 * Math.cos(i) * Math.sin(i * 0.2) * Math.cos(i / 1.2);
    //  Засеките время выполнения цикла и выведите его в консоль.
    public static void r1() {
        double[] array = new double[100_000_000];
        long time = System.currentTimeMillis();
        for (int i = 0; i < array.length; i++) {
            array[i] = 1.14 * Math.cos(i) * Math.sin(i * 0.2) * Math.cos(i / 1.2);
        }

        System.out.println(System.currentTimeMillis() - time);
    }

    // Реализация №2:
    //
    // Сделайте то же самое что и в реализации один, только чтобы массив заполняли 4 потока одновременно.
    // То есть первый поток заполняет первую четверть массива, второй - вторую и т.д.
    // И посмотрите насколько быстрее выполнится работа по сравнению с одним потоком.
    public static void r2() {
        double[] array = new double[100_000_000];
        long time = System.currentTimeMillis();
        new Thread(() -> {
            for (int i = 0; i < array.length / 4; i++) {
                array[i] = 1.14 * Math.cos(i) * Math.sin(i * 0.2) * Math.cos(i / 1.2);
            }
        }).start();
        new Thread(() -> {
            for (int i = array.length / 4; i < array.length / 2; i++) {
                array[i] = 1.14 * Math.cos(i) * Math.sin(i * 0.2) * Math.cos(i / 1.2);
            }
        }).start();
        new Thread(() -> {
            for (int i = array.length / 2; i < array.length - array.length / 4; i++) {
                array[i] = 1.14 * Math.cos(i) * Math.sin(i * 0.2) * Math.cos(i / 1.2);
            }
        }).start();
        new Thread(() -> {
            for (int i = array.length - array.length / 4; i < array.length; i++) {
                array[i] = 1.14 * Math.cos(i) * Math.sin(i * 0.2) * Math.cos(i / 1.2);
            }
        }).start();


        System.out.println(System.currentTimeMillis() - time);
    }
}
