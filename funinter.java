@functionalInterface

interface abc{
    void test(String s1,String s2);

    }

class funinter {
    public static void main(String args[]) {
        abc obj=(s1,s2) -> System.out.println(s1 +""+s2);
        abc obj1=(s1,s2) ->System.out.println(s1.length()>s2.length());
        abc o1=(s1,s2) -> System.out.println(s1.toUpperCase());


       obj.test("lol","ijbol");
       obj1.test("lol","ijbol");
       o1.test("lol","ijbol");
    }
}
