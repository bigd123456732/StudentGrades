public class StudentGrades {

    // Global variables
    private String className;
    private int totalStudents;

    // Set class information
    public void setClassInfo(String name, int students) {
        className = name;
        totalStudents = students;
    }

    // Display class information
    public void displayClassInfo() {
        System.out.println("Class Name: " + className);
        System.out.println("Total Students: " + totalStudents);
    }

    // Calculate average score
    public double calculateAverage(int[] scores) {
        int sum = 0;

        for (int score : scores) {
            sum += score;
        }

        return (double) sum / scores.length;
    }

    // Determine letter grade
    public String getLetterGrade(double average) {
        if (average >= 90) {
            return "A";
        } else if (average >= 80) {
            return "B";
        } else if (average >= 70) {
            return "C";
        } else if (average >= 60) {
            return "D";
        } else {
            return "F";
        }
    }

    // Print report for one student
    public void printStudentReport(String studentName, int[] scores) {
        double average = calculateAverage(scores);
        String grade = getLetterGrade(average);

        System.out.println("\nStudent Report");
        System.out.println("Name: " + studentName);
        System.out.println("Average Score: " + average);
        System.out.println("Letter Grade: " + grade);
    }

    // Print class performance summary
    public void printClassSummary(int[] scores) {
        double average = calculateAverage(scores);

        System.out.println("\nClass Performance Summary");
        System.out.println("Class Average: " + average);
        System.out.println("Class Grade: " + getLetterGrade(average));
    }

    // Main method to test the program
    public static void main(String[] args) {

        StudentGrades grades = new StudentGrades();

        grades.setClassInfo("Computer Science", 25);

        grades.displayClassInfo();

        int[] scores = {95, 87, 92, 78, 88};

        grades.printStudentReport("Dylan", scores);

        grades.printClassSummary(scores);

        double average = grades.calculateAverage(scores);
        String letterGrade = grades.getLetterGrade(average);

        System.out.println("\nAverage: " + average);
        System.out.println("Letter Grade: " + letterGrade);
    }
}
