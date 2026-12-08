import java.util.Scanner;

public class MultiTab {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        System.out.println("multiplication Table");
        for(int i=1; i<=10; i++){
            System.out.println(num + "X" + i + "=" + (num*i));
        }
    }
}