import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

    public class student {

        public static void main(String[] args) {

            Scanner input = new Scanner(System.in);

            List<String> studentNames = new ArrayList<>();
            List<Double> studentGpa = new ArrayList<>();

            for(int i = 0; i < 5; i++){
                System.out.println("Enter student name " + (i+1));
                studentNames.add(input.next());

                System.out.println("Enter GPA for this student");
                studentGpa.add(input.nextDouble());
            }

            for(int i = 0; i < studentGpa.size(); i++){
                if(studentGpa.get(i) < 2.0){
                    studentGpa.remove(i);
                    studentNames.remove(i);
                }
            }

            double highestGpa = 0;
            String bestStudent = "";

            for(int i = 0; i < studentGpa.size(); i++){
                if(studentGpa.get(i) > highestGpa){
                    highestGpa = studentGpa.get(i);
                    bestStudent = studentNames.get(i);
                }
            }

            int deanStudents = 0;

            for(double g : studentGpa){
                if(g > 3.5){
                    deanStudents++;
                }
            }

            System.out.println("Student with highest GPA: " + bestStudent);
            System.out.println("Number of students in Dean's List: " + deanStudents);
        }
    }
