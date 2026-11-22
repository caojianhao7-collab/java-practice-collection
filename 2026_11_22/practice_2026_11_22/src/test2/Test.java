package test2;

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入用户名");
        String userName = scanner.nextLine();
        System.out.println("请输入密码");
        String password = scanner.nextLine();

        Login login = new Login();
        try {
            login.login(userName,password);

        }catch (UserNameException | PasswordException e){
            e.printStackTrace();
        }finally {

            if(scanner != null){
                scanner.close();
            }

        }



    }
}
