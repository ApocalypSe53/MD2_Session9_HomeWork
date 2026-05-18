public class Main {
    public static void main(String[] args) {

        Student s1 = new Student("S001", "Nguyen Van A", 20, 3.5);
        Student s2 = new Student("S002", "Tran Thi B", 21, 3.8);
        Student s3 = new Student("S003", "Le Van C", 19, 3.2);

        s1.printInfo();
        s2.printInfo();
        s3.printInfo();

        System.out.println("Total students: " + Student.getCount());
    }
}