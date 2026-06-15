package javaALL;
import java.io.FileOutputStream;
import java.lang.reflect.Array;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        sayHello();
        Scanner sc = new Scanner(System.in);
        int num;
        System.out.print("请输入要统计的学生数量:");
        num = sc.nextInt();
        sc.nextLine();

        student[] arr = new student[num];
        ArrayList<student> list = new ArrayList<>(num);
//        System.out.println(arr.length);
//        System.out.println(list.size());

        for(int i=0;i<arr.length;i++){
            System.out.print("第"+(i+1)+"个同学的姓名：");
            String name = sc.nextLine();
            arr[i] = new student(name);
            list.add(arr[i]);
        }

//        for(int i=0;i<list.size();i++){
//            System.out.println("第"+(i+1)+"个同学的信息："+ arr[i].name);
//            //System.out.println("第"+(i+1)+"个同学的信息："+ list.get(i).name);
//        }
        Arrays.sort(arr);
//        System.out.println(arr[0].toString());

//        for(int i=0;i<list.size();i++){
//            System.out.println("第"+(i+1)+"个同学的信息："+ arr[i].name);
//            //System.out.println("第"+(i+1)+"个同学的信息："+ list.get(i).name);
//        }


        try{
            FileOutputStream fos = new FileOutputStream("src/javaALL/hello.txt");
            //System.out.println(Arrays.toString(arr));

            int romsize = 2;
            for(int i=0; i<arr.length;i++){
                String allmsg = "第" +(i+1)+ "个学生的姓名：" + arr[i].getName() +"宿舍：" + (i/romsize)+ "\n";
                fos.write(allmsg.getBytes());
            }

            fos.close();
        }catch(Exception e){
            System.out.println("文件附近错误"+e.getMessage());
        }
    }

    public static void sayHello(){
        System.out.println("Hello World");
    }


}
