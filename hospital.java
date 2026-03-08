import java.util.Scanner;

public class hospital {

    Scanner sc = new Scanner(System.in);
    int[][] temp = new int[5][7];

    public void inputtemp() {
        for (int i = 0; i < 5; i++) {
            System.out.println("Patient no " + (i + 1));
            for (int j = 0; j < 7; j++) {
                System.out.println("Day " + (j + 1));
                temp[i][j] = sc.nextInt();
            }
        }
    }

    public void avgtempofpatient() {
        int maxavg = 0;
        int index = 0;

        for (int i = 0; i < 5; i++) {
            int total = 0;

            for (int j = 0; j < 7; j++) {
                total += temp[i][j];
            }

            int avg = total / 7;

            if (avg > maxavg) {
                maxavg = avg;
                index = i;
            }

            System.out.println("Avg temp of patient no " + (i + 1) + " is " + avg);
        }

        System.out.println("Highest Avg temp is of patient no " + (index + 1) + " is " + maxavg);
    }

    public void correctionn() {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 7; j++) {
                if (temp[i][j] < 95) {
                    temp[i][j] = 95;
                }
            }
        }
    }

    public void tempexceed() {
        int count = 0;

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 7; j++) {
                if (temp[i][j] > 100) {
                    count++;
                }
            }
        }

        System.out.println("Temp exceeded 100 " + count + " times");
    }

    public static void main(String[] args) {
        hospital h = new hospital();

        h.inputtemp();
        h.correctionn();
        h.avgtempofpatient();
        h.tempexceed();
    }
}

