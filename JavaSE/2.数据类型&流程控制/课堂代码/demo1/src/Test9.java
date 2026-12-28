import java.util.Scanner;

public class Test9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("请输入用户名:");
        String userName = input.next();
        System.out.print("请输入密码：");
        long userPwd = input.nextLong();

        if("admin".equals(userName)  && userPwd == 123456){
            System.out.println("登录成功");
        }else{
            System.out.println("登录失败");
        }
    }
}
