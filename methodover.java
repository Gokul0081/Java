import java.util.Scanner;

class Area {

    
    float area(int side) {
        return side * side;
    }

   
    float area(int length, int breadth) {
        return length * breadth;
    }

    float area(float radius, float height) {
        return 3.14f * radius * height;
    }
    
    float area(float base,int height) {
    	return 1/2 * base * height;
}
}
public class methodover {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Area ob = new Area();

        System.out.print("Enter side of square: ");
        int side = sc.nextInt();
        System.out.println("Area of Square: " + ob.area(side));

        System.out.print("\nEnter length and breadth of rectangle: ");
        int l = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("Area of Rectangle: " + ob.area(l, b));

        System.out.print("\nEnter radius and height of cylinder: ");
        float r = sc.nextFloat();
        float h = sc.nextFloat();
        System.out.println("Area of Cylinder: " + ob.area(r, h));
        
        System.out.print("\nEnter base and height of Triangle: ");
        float a = sc.nextFloat();
        float s = sc.nextInt();
        System.out.println("Area of Triangle: " + ob.area(a, s));
        sc.close();
    }
}

