public class Subject {
    public int subNo;
    public String subName;
    public int grade;

    public static String schoolName;
    //代码块
    {
        this.subNo = 100;
        this.subName = "英语";
        this.grade = 20;
        System.out.println("普通代码块执行了。。。");
    }
    //静态代码块
    static {
        schoolName = "优极限";
        System.out.println("静态代码代码块执行了。。。");
    }

    public Subject() {
        System.out.println("无参构造方法执行了。。。");
    }
    public Subject(int subNo, String subName, int grade) {
        this.subNo = subNo;
        this.subName = subName;
        this.grade = grade;
        System.out.println("带参构造方法执行了。。。");
    }



    public void show(){
        System.out.println("课程编号："+this.subNo+",课程名称："+this.subName+",学分："+this.grade);
    }
}
