public class Teacher {
    public int teaNo;
    public String teaName;
    public double teaSal;
    public static String schoolName;    //类变量

    public Teacher() {
    }
    public Teacher(int teaNo, String teaName, double teaSal,String schoolName) {
        this.teaNo = teaNo;
        this.teaName = teaName;
        this.teaSal = teaSal;
        this.schoolName = schoolName;
    }

    public void show(){
        //实例方法中访问实例变量及类变量
        System.out.println("工号："+this.teaNo+",姓名："+this.teaName+",工资："+this.teaSal+",工作单位："+this.schoolName);
        //实例方法中调用类方法
        hello();
    }

    public static void sayHello(){
        //类方法中只能访问类变量
        System.out.println("大家好，我是一个老师。我的工作单位是："+schoolName);
    }

    public static void hello(){
        //类方法中只能调用其它的类方法
        sayHello();
    }
}
