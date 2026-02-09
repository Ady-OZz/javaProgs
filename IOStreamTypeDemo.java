import java.io.*;
public class IOStreamTypeDemo{
    public static void main(String[]args){
        String data="hello, Java I/O streams:";

        try{
            FileOutputStream fos= new FileOutputStream("byteStream.txt");
            fos.write(data.getBytes());
            fos close();

            FileInputStream fis =new FileInputStream("bytesStream.txt");
            int ch;
            System.out.println("Reading from Bytes Stream:");
            while((ch=fis.read()) != -1) {
                System.out.println((char) ch);
            }
            fis.close();
        }
    }
}
