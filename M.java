public class M{
    public static void main(String[] args){
        try{
            int a[]=new Int[5];
            a[5]=30/0;
    }

    catch(ArithmeticException e) {
        System.out.println("Exception occurs");
    
    }

    catch(ArrayOyutOfBounds){
        System.out.println("Array out of order");
    }

    catch(Exception e){
        System.out.println("PArents exception");
    }
    System.out.println("restcode");
    }
    }
