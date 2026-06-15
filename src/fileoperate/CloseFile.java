package fileoperate;
import java.io.*;
import java.util.Scanner;

public class CloseFile {
    public static void main(String[] args){
        System.out.println("看这里");
        Scanner sc = new Scanner(System.in);
        try{
            FileOutputStream fos = new FileOutputStream("E:\\code\\java\\javaafuxi\\src\\hello.txt",true);
            System.out.println("你要写点什么呢：");
            String msg;
            msg = sc.nextLine();
            byte[] buff = msg.getBytes();
            fos.write(buff,0,buff.length);
            fos.close();

        }catch(Exception e){
            System.out.println("错误" + e.getMessage());
        }
    }
}
