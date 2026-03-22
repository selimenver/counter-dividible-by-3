package hi.com;
import java.util.Scanner;

public class ok {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        System.out.println("enter a beginning:");
        int beginning = Integer.parseInt(reader.nextLine());
        System.out.println("enter the end.");
        int end = Integer.parseInt(reader.nextLine());

        divisibleByThreeInRange(beginning,end);

    }

    public static void divisibleByThreeInRange(int beginning, int end){
        int num =beginning;

        while (num != end){
            num++;
            if (num % 3 == 0){
                System.out.println(num);
            }
        }
    }
}
