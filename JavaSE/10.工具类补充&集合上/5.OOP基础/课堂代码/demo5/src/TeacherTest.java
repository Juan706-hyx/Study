public class TeacherTest {
    public static void main(String[] args) {
        Teacher teacher = new Teacher(100,"张三丰",10000.0,"优极限");

        teacher.show();
        //System.out.println("老师的工作单位是："+teacher.schoolName);  //通过对象名来访问类变量
        //System.out.println("老师的工作单位是："+Teacher.schoolName);  //通过类名来访问类变量

        teacher.sayHello();   //通过对象名来调用类方法
        Teacher.sayHello();  //通过类名来调用类方法
    }
}
