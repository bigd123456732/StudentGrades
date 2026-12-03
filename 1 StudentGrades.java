public class Main {

    private String className;
    private int totalStudents;

    public void setClassInfo(String name, int students) {
        className = name;
        totalStudents = students;
    }

    public void displayClassInfo() {
        System.out.println("Class: " + className);
        System.out.println("Total Students: " + totalStudents);
    }

    public double calculateAverage(int[] scores) {
        int sum = 0;

        for (int score : scores) {
            sum += score;
        }

        return (double) sum / scores.length;
    }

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

    public static void main(String[] args) {

        Main grades = new Main();

        grades.setClassInfo("Computer Science", 25);
        grades.displayClassInfo();

        int[] scores = {95, 87, 92, 78, 88};

        double average = grades.calculateAverage(scores);
        String letterGrade = grades.getLetterGrade(average);

        System.out.println("Average: " + average);
        System.out.println("Letter Grade: " + letterGrade);
    }
}
    
