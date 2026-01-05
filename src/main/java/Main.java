import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Add calcAdd = new Add();
        Subtract calcSubtract = new Subtract();

        System.out.println("Please enter a number: ");

        int number1 = scanner.nextInt();

        System.out.println("Please enter another number: ");
        int number2 = scanner.nextInt();

        System.out.println(number1+ " Plus "+ number2 + " Equals "+ calcAdd.addNumbers(number1,number2) + "\n" + "\n" + number1+ " Minus "+ number2 + " Equals "+ calcSubtract.subtractNumbers(number1,number2) );

    }
}
