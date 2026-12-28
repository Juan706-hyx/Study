/**
 * 此类用来描述学生这一类事物
 */
public class Student {
    //所有学生共同的特性、特征,本质上就是成员变量，具有默认值，可以在类中的所有方法中直接使用
    public int stuNo;
    public String stuName;
    public char stuSex;
    public double stuMarks;

    static public String schoolName = "优极限";

    public void setSchoolName(String schoolName){
        this.schoolName = schoolName;
    }

    //准备构造方法
    public Student(){
    }
    public Student(int stuNo,String stuName){
        this.stuNo = stuNo;
        this.stuName = stuName;
    }
    public Student(int stuNo,String stuName,char stuSex){
        this(stuNo,stuName);   //调用本对象的带两个参数的构造方法
        this.stuSex = stuSex;
    }
    public Student(int stuNo,String stuName,char stuSex,double stuMarks){
        this(stuNo,stuName,stuSex);
        this.stuMarks = stuMarks;
    }
    //所有学生共同的行为、动作
    public void study(){
        System.out.println("学生上课听讲，课后做作业，晚上还要上晚自习。。。");
    }
    public void sayHello(){
        System.out.println("大家好，我是来自于"+schoolName+"的一个学生。我的学号是："+this.stuNo+",姓名是："+this.stuName+",性别是："+this.stuSex+",成绩是："+this.stuMarks);
    }

    public void hello(){
        this.sayHello();
    }
}
