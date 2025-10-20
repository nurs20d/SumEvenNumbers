import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int a = scanner.nextInt();
        boolean result = isPrime(a);
        if (result) {
            System.out.println("Prime");  //делаться на 1 и на само себя
        } else {
            System.out.println("Not Prime");  //имеет больше двух делителей(1 тоже входит)
        }
    }
    public static boolean isPrime(int number) {
        if (number <= 1) {  //числа <= 1 не простые, поэтому возвращаем false
            return false;
        }
        for(int i = 2; i < number; i++) {  //перебирает все числа от 2 до нашего number
            if (number % i == 0)  {  //если число делиться на i = 2, то возвращает false, так как более двух делителей
                return false;
            }
        }
        return true;  //после проверки всех условии возварщает true
    }
}
