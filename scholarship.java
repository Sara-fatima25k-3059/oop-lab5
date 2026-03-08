import java.util.Scanner;
public class scholarship {
    Scanner sc= new Scanner(System.in);
    private int avg;
    private int total=0;
   private int[] marks=new int[12];

    public void setMarks(){
        for(int i=0;i<12;i++)
        {
            System.out.println("enter marks of student"+i);
            marks[i]=sc.nextInt();
        }
    }

    public void garcemarks(){
        for(int i=0;i<12;i++){
        if(marks[i]<40){
            marks[i]=40;
            System.out.println("grace marks rewarded");
        }
    }
}

public int calculateavg()
{
     for(int i=0;i<12;i++)
     {
        total=total+marks[i];
     }
     avg=total/12;
     System.out.println("class avg is "+avg);
     return avg;
}

public void categorize() {
    int full = 0;
    int half = 0;
    int no = 0;
    for (int i = 0; i < 12; i++) {
        if (marks[i] > 85) {
            full++;
        } else if (marks[i] >= 70) {
            half++;
        } else {
            no++;
        }
    }
    System.out.println("full scholarships=" + full + "half scholarships=" + half + "no cholarships=" + no);
}

public void belowavg(){

        int count=0;
    for (int i = 0; i < 12; i++) {
        if (marks[i] <avg) {
            count++;
        }
}
    System.out.println("below avg students=" + count);
}
    public static void main(String[] args) {

        scholarship s = new scholarship();

        s.setMarks();
        s.garcemarks();
        s.calculateavg();
        s.categorize();
        s.belowavg();

    }}





