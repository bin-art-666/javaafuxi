package arrList;
import java.util.ArrayList;
import java.util.Scanner;

public class arrList {
    public static void main(String[] args){
//        ArrayList<Integer> list = new ArrayList<>(10);
//
//        list.add(10);
//        list.add(20);
//        System.out.println(list.size());
//        System.out.println();
//        System.out.println(list);

        ArrayList<Student> arrl = new ArrayList<>(10);
        Scanner sc = new Scanner(System.in);
        System.out.print("请输入你要统计的学生数量；");
        int num = sc.nextInt();
        for(int i=0; i<num; ++i){
            String name;
            int age;
            System.out.print("姓名：");
            name = sc.next();
            System.out.print("年龄：");
            age = sc.nextInt();
            arrl.add(new Student(name,age));
        }

        System.out.print("你要修改：");
        int index = sc.nextInt();
        System.out.print("姓名：");
        String name = sc.next();
        System.out.print("年龄：");
        int age = sc.nextInt();
        arrl.set(index-1,new Student(name,age));

        for(int i=0; i<num; ++i){
            System.out.println(arrl.get(i).name + " "+arrl.get(i).age);
        }

    }
}
