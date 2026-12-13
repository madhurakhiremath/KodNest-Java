package PracticeQuestions;

public class StudentsMarks {
    String studentName;
    int subject1;
    int subject2;
    int subject3;

    void calculateTotalMarks() {
       int totalMarks = subject1 + subject2 + subject3;
       double averageMarks = totalMarks / 3;
       System.out.println("Total Marks");
       System.out.println("Student Name: " + studentName);
       System.out.println("Subject 1: " + subject1);
       System.out.println("Subject 2: " + subject2);
       System.out.println("Subject 3: " + subject3);
       System.out.println("Total Marks: " + totalMarks);
       System.out.println("Average Marks: " + averageMarks);
    }


    public static void main(String[] args){
       StudentsMarks sm = new StudentsMarks();
       sm.studentName = "Radhika";
       sm.subject1 = 100;
       sm.subject2 = 95;
       sm.subject3 = 92;

       sm.calculateTotalMarks();
    }
    }


    

