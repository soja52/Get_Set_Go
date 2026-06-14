import java.util.Scanner;

class Volume {
    private double length, width, height, radius;

    // Setter methods
    public void setCuboid(double l, double w, double h) {
        length = l;
        width = w;
        height = h;
    }

    public void setSphere(double r) {
        radius = r;
    }

    // Getter methods
    public double getCuboidVolume() {
        return length * width * height;
    }

    public double getSphereVolume() {
        return (4.0 / 3.0) * 3.14 * radius * radius * radius;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Volume obj = new Volume();

        System.out.print("Enter length, width and height of cuboid: ");
        double l = sc.nextDouble();
        double w = sc.nextDouble();
        double h = sc.nextDouble();

        obj.setCuboid(l, w, h);

        System.out.print("Enter radius of sphere: ");
        double r = sc.nextDouble();

        obj.setSphere(r);

        System.out.println("Volume of Cuboid = " + obj.getCuboidVolume());
        System.out.println("Volume of Sphere = " + obj.getSphereVolume());

        sc.close();
    }
}
