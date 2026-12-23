package lab2;

public class Triangle {
    private double a, b, c;

    public Triangle(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public boolean exists() {
        return a > 0 && b > 0 && c > 0
                && a + b > c && a + c > b && b + c > a;
    }

    public double getArea() {
        if (!exists()) {
            return 0;
        }
        double p = (a + b + c) / 2;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }

    public void printInfo() {
        System.out.println("Стороны: " + a + ", " + b + ", " + c);
        if (exists()) {
            System.out.println("Треугольник существует");
            System.out.println("Площадь = " + getArea());
        } else {
            System.out.println("Треугольник не существует");
        }
    }

    public static void main(String[] args) {
        Triangle t1 = new Triangle(3, 4, 5);
        Triangle t2 = new Triangle(1, 2, 3);
        t1.printInfo();
        t2.printInfo();
    }
}
