import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Iterator;
import java.util.Collections;

public class onlinestore{
    public static void main(String[]args){
        Scanner sc= new Scanner(System.in);

        List<Double> order = new ArrayList<>();

        System.out.println("Enter number of orders");
        int size = sc.nextInt();

        System.out.println("Enter order prices");
        for(int i=0;i<size;i++){
            order.add((double) sc.nextInt());
        }

        Iterator<Double> iterator = order.iterator();

        while(iterator.hasNext()){
            if(iterator.next() < 500){
                iterator.remove();
            }
        }

        for(int i=0;i< order.size();i++){
            if(order.get(i) > 5000){
                order.set(i, order.get(i) * 0.9); // 10% discount
            }
        }

        double Totalrevenue = 0;
        for(double orders : order){
            Totalrevenue += orders;
        }

        Collections.sort(order);

        System.out.println("Sorted orders: " + order);
        System.out.println("Total revenue: " + Totalrevenue);
    }
}
