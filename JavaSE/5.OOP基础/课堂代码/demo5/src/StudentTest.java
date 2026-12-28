public class StudentTest {
    public static void main(String[] args) {
        //创建学生对象,去内存中分配空间
        Student student1 = new Student(100,"张三",'男',99.5);
        Student student2 = new Student(200,"李四",'女',88.5);

        //让对象发出某个动作
        student1.sayHello();
        student2.sayHello();

        student1.setSchoolName("湖南大学");
        student1.sayHello();

        student2.sayHello();
    }
}
