abstract class Shape {
abstract void numberOfSides();
}
class Trapezoid extends Shape {
void numberOfSides() {
int side = 4;
System.out.println("Number of sides in a trapezoid are " + side);
}
}
class Triangle extends Shape {
void numberOfSides() {
int side = 3;
System.out.println("Number of sides in a triangle are " + side);
}
}
class Hexagon extends Shape {
void numberOfSides() {
int side = 6;
System.out.println("Number of sides in a hexagon are " + side);
}
}
class AbstractExample {
public static void main(String[] args) {
Shape s;
s = new Trapezoid();
s.numberOfSides();
s = new Triangle();
s.numberOfSides();
s = new Hexagon();
s.numberOfSides();
}
}
