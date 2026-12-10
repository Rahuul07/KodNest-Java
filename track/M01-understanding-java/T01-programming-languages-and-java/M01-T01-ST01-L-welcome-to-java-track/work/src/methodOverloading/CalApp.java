package methodOverloading;

public class CalApp {
    public static void main(String[] args) {
        Addition ad = new Addition();

        System.out.println(ad.add(10, 20));
        System.out.println(ad.add(10.5, 10.5));
        System.out.println(ad.add(10, 20.5));
        System.out.println(ad.add(45.5, 10));
        System.out.println(ad.add(10, 20, 30));
        System.out.println(ad.add(10.5, 20.5, 3.5));
        System.out.println(ad.add(60, 50, 2.3));

    }

}
