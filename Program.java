class Rectangle{ 
    int l,w;

    Rectangle(int l1,int w1) {
        l=l1;
        w=w1;
    }

    int CalculateArea(){
        return l*w;
    }

    int CalculatePerimeter() {
        return 2*(l+w);
    }
}

public class Program{
    public static void main(String args[]){
        Rectangle r=new Rectangle(3,6);
        System.out.println("Area:"+r.CalculateArea());
        System.out.println("Perimeter:"+r.CalculatePerimeter());
    }
}