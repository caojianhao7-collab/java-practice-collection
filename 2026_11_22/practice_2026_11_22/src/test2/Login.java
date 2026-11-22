package test2;

import java.util.Scanner;

public class Login {
    public String rightUserName = "true";
    public String rightPassword = "123123";


    public void login(String userName,String password) throws UserNameException,PasswordException{

        if(!(this.rightUserName.equals(userName))){
            throw new UserNameException("用户名输入错误");
        }

        if(!(this.rightPassword.equals(password))){
            throw new PasswordException("密码输入错误");
        }

        System.out.println("登录成功");
    }
}
