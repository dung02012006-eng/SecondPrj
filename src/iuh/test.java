package iuh.fit.httt.tuan2;
import java.util.Scanner;
public class test {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length: ");
        double l = sc.nextDouble();
        System.out.print("Enter width: ");
        double w = sc.nextDouble();

        Rectangle rect = new Rectangle(l, w);
        System.out.println("Perimeter: " + rect.getPerimeter());
        System.out.println("Area: " + rect.getArea());
        System.out.println("Rectangle Info: " + rect);
    }
}
