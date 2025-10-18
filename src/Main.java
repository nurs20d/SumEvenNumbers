import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int a = scanner.nextInt();
        int sum = sumOfDigits(a);
        System.out.println("The sum of digits is: " + sum);
    }
    public static int sumOfDigits(int number) {
        int sum = 0;
        while (number != 0) { //говорим повторяй цикл, пока есть цифры в числе
            int digit = number % 10;  //берем последнюю цифру числа
            sum += digit;  //прибавляем её к сумме
            number = number / 10;  //убираем последнюю цифру из числа
        }
        return sum;  //возвращаем сумму
    }
}
