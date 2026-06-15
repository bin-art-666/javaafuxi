package arrList;
import java.util.Arrays;
import java.util.Scanner;

public class arrTest {
    public static void main(String[] args) {
//        int[] arr = new int[4];
//
//        System.out.println(arr.length);
//        Scanner sc = new Scanner(System.in);
//        for(int i=0; i<arr.length; i++){
//            arr[i] = sc.nextInt();
//        }
//        System.out.println("**********");
//        System.out.println(Arrays.toString(arr));
//        System.out.println("**********");
//        for(int i=0;i<arr.length; i++){
//            System.out.println(arr[i]);
//        }

        System.out.print("请输入你要统计的学生人数:");
        int num = new Scanner(System.in).nextInt();
        Student[] stuArr = new Student[num];

        for(int i=0;i<stuArr.length;i++){
            stuArr[i] = new Student();
            stuArr[i].name = new  Scanner(System.in).nextLine();
            stuArr[i].age = new   Scanner(System.in).nextInt();
        }

        for(int i=0;i<stuArr.length;i++){
            System.out.println(stuArr[i].name +" "+ stuArr[i].age);
        }
    }
}
