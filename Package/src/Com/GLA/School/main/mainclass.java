package Com.GLA.School.main;

import Com.GLA.college.Student.Student;

public class mainclass {
    public static void main(String[] args){

        Student s = new Student("Priya Sharma",80,85,90);

        Analyzer a = new Analyzer();

        double avg = a.calculateAverage(s);

        String grade = a.findGrade(avg);

        System.out.println(s);
        System.out.println("Average: "+avg);
        System.out.println("Grade: "+grade);
    }
}
