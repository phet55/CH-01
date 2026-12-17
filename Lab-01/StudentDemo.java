public class StudentDemo {
    public static void main(String[] args) {

        Student student = new Student();
        student.name = "Phet";
        student.score = 80;

        Student student2 = new Student();
        student2.name = "Young";
        student2.score = 60;

        Student student3 = new Student();
        student3.name = "YongOhm";
        student3.score = 40;

        String grade = student.calculateGrade();
        String grade1 = student2.calculateGrade();
        String grade2 = student3.calculateGrade();
        System.out.println(student.name + ": " + grade);
        System.out.println(student2.name + ": " + grade1);
        System.out.println(student3.name + ": " + grade2);

    }
}
