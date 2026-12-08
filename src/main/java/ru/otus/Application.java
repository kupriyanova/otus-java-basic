package ru.otus;

public class Application {

    public static void main(String[] args) throws InterruptedException {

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
        fillRange(array, 0, array.length);

        System.out.println(System.currentTimeMillis() - time);
    }

    // Реализация №2:
    //
    // Сделайте то же самое что и в реализации один, только чтобы массив заполняли 4 потока одновременно.
    // То есть первый поток заполняет первую четверть массива, второй - вторую и т.д.
    // И посмотрите насколько быстрее выполнится работа по сравнению с одним потоком.
    public static void r2() throws InterruptedException {
        double[] array = new double[100_000_000];
        long time = System.currentTimeMillis();

        Thread t1 = new Thread(() -> fillRange(array, 0, array.length / 4));
        t1.start();
        Thread t2 =  new Thread(() -> fillRange(array,array.length / 4, array.length / 2));
        t2.start();
        Thread t3 = new Thread(() -> fillRange(array,array.length / 2, array.length - array.length / 4));
        t3.start();
        Thread t4 = new Thread(() -> fillRange(array,array.length - array.length / 4, array.length));
        t4.start();

        t1.join();
        t2.join();
        t3.join();
        t4.join();

        System.out.println(System.currentTimeMillis() - time);
    }

    private static void fillRange(double[] array, int from, int to) {
        for (int i = from; i < to; i++) {
            array[i] = 1.14 * Math.cos(i) * Math.sin(i * 0.2) * Math.cos(i / 1.2);
        }
    }
}
