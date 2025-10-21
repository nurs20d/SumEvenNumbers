import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int a = scanner.nextInt();
        int result = sumEvenNumbers(a);
        System.out.println(result);
    }
    static int sumEvenNumbers(int n) {
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            if(i % 2 == 0){
                sum += i;
            }
        }
        return sum;
    }
}
