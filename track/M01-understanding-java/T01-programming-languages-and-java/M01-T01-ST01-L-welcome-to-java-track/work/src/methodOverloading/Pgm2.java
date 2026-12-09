package methodOverloading;

public class Pgm2 {
    public static void main(String[] args) {
        add(10, 20);
    }

    static void add(int a, int b) {
        int res = a + b;
        System.out.println(res);
    }

}
