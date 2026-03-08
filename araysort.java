
import java.util.Arrays;
public class araysort {

        public static void main(String[] args) {
            String[] names = {"Amna", "Ali", "Aqsa", "Sana", "Kinza"};


            Arrays.sort(names);

            System.out.println("Sorted Names:");
            for (String name : names) {
                System.out.println(name);
            }
        }
    }
