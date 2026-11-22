package test1;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Test {

    public static int getElement(int[] array, int index) throws NullPointerException,ArrayIndexOutOfBoundsException{
        if(array == null){
            throw new NullPointerException("传过来的数组不能为空");
        }
        if(index < 0 || index >= array.length){
            throw new ArrayIndexOutOfBoundsException("下标越界："+ index);
        }
        return array[index];
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            int data = scanner.nextInt();
            System.out.println(data);
        }catch (InputMismatchException e){
            e.printStackTrace();
        }finally {
            if(scanner != null){
                scanner.close();
                System.out.println("输入资源已关闭");
            }
        }
    }

    public static void main1(String[] args) {
        int[] array = {1, 2, 3};
        try {
            System.out.println("开始访问");
            System.out.println(array[3]);
            System.out.println("访问成功");
        }catch (ArrayIndexOutOfBoundsException e){
            e.printStackTrace();
        }catch (NullPointerException e){
            e.printStackTrace();
        }
    }
}
