import java.util.Scanner;
public class Rectangle {
    private double width;
    private double height;

    //constructor
    public Rectangle(){
        this.width = 0.0;
        this.height = 0.0;
    }

    public Rectangle(double width, double height){
        this.width = width;
        this.height = height;
    }

    Scanner scanner = new Scanner(System.in);

    public void setWidth(){
        System.out.print("Nhập chiều rộng: ");
        this.width = Double.parseDouble(scanner.nextLine());
    }

    public void setHeight() {
        System.out.print("Nhập chiều cao: ");
        this.height = Double.parseDouble(scanner.nextLine());
    }

    public double getArea(){
        return width * height;
    }

    public double getPerimeter(){
       return (width + height) * 2;
    }

    public void printInfo(){
        System.out.println();
        System.out.printf("Diện tích: %.2f m2%n", getArea());
        System.out.printf("Chu vi: %.2f m%n", getPerimeter());
    }
}
