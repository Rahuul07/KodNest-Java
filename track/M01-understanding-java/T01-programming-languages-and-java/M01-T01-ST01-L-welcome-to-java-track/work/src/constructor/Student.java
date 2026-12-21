package constructor;

public class Student {
    String name;
    int age;
    double height;

    void input(String x, int y, double z) {
        name = x;
        age = y;
        height = z;
    }

    void display() {
        System.out.println(name);
        System.out.println(age);
        System.out.println(height);
    }
}
