import java.util.*;
public class Month {

    Month(String n) {
        System.out.print(n);
    }
    
    Month(int x) {
    System.out.println(x);
}

Month(floatp y) {
    System.out.print(y);
}
public static void main(String args[]) {
    System.out.print("Enter a word: \n");
    Scanner sc=new Scanner(System.in);
    String s=sc.nextLine();
    Month m=new Month(s);
    Month m1=new Month(10);
    Month m2=new Month(25);



}    
}
