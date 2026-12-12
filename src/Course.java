public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;
    public Course(String courseName, String instructor, int size) {
        this.courseName = courseName;
        this.instructor = instructor;
        if (size<0) {
            size=0;
        }
        students=new Student[size];
    }
    public void addStudent(Student s, int index) {
        if (s!=null&&index>=0&&index<students.length) {
            students[index]=s;
        }
    }
    public double courseAverageGPA() {
        double total=0;
        int count =0;
        for (int i=0;i<students.length; i++) {
            if (students[i]!=null) {
                total+=students[i].getGpa();
                count++;
            }
        }
        if (count==0) {
            return 0;
        }
        return total/count;
    }
    public Student highestCreditStudent() {
        Student highest=null;
        for (int i=0;i<students.length; i++) {
            if (students[i]!=null) {
                if (highest==null ||
                        students[i].getCredits()>highest.getCredits()) {
                    highest=students[i];
                }
            }
        }
        return highest;
    }
    public String toString() {
        int count=0;
        for (int i=0;i<students.length; i++) {
            if (students[i]!=null) {
                count++;
            }
        }
        return "Course: "+courseName +
                "\nInstructor: "+instructor +
                "\nStudents: " +count +
                "\nAverage GPA: "+courseAverageGPA();
    }
}