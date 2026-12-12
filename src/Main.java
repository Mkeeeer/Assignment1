public class Main {
    public static void main(String[] args) {
        Student s1=new Student("Almas", "101", "BDA");
        Student s2=new Student("Ansar", "102", "MT");
        Student s3=new Student("Aliber", "103", "CS");
        Student s4=new Student("Miras", "104", "SE");
        Student s5=new Student("Amir", "105", "CYBER SECURITY");
        s1.updateGPA(3.8);
        s2.updateGPA(3.4);
        s3.updateGPA(3.9);
        s4.updateGPA(3.2);
        s5.updateGPA(3.6);
        s1.addCredits(45);
        s2.addCredits(60);
        s3.addCredits(30);
        s4.addCredits(75);
        s5.addCredits(50);
        System.out.println("STUDENTS");
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);
        System.out.println(s5);
        Course course=new Course("Java Programming", "Phd. Diana", 5);
        course.addStudent(s1, 0);
        course.addStudent(s2, 1);
        course.addStudent(s3, 2);
        course.addStudent(s4, 3);
        course.addStudent(s5, 4);
        System.out.println("\nCOURSE");
        System.out.println(course);
        System.out.println("\nHIGHEST CREDIT STUDENT");
        System.out.println(course.highestCreditStudent());
        Student[] allStudents={s1, s2, s3, s4, s5};
        Student top=getTopStudent(allStudents);
        System.out.println("\nTOP STUDENT");
        System.out.println(top);
        System.out.println("\nHONORS STUDENTS");
        System.out.println(countHonors(allStudents));
        System.out.println("\nTOTAL CREDITS");
        System.out.println(totalCredits(allStudents));
    }
    public static Student getTopStudent(Student[] arr) {
        Student top=null;
        for (int i=0;i<arr.length; i++) {
            if (arr[i]!=null) {
                if (top==null||arr[i].getGpa()>top.getGpa()) {
                    top=arr[i];
                }
            }
        }
        return top;
    }
    public static int countHonors(Student[] arr) {
        int count=0;
        for (int i=0; i<arr.length; i++) {
            if (arr[i]!=null&&arr[i].isHonors()) {
                count++;
            }
        }
        return count;
    }
    public static int totalCredits(Student[] arr) {
        int total=0;
        for (int i=0;i<arr.length; i++) {
            if (arr[i]!=null) {
                total+=arr[i].getCredits();
            }
        }
        return total;
    }
}