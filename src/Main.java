import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int randomNum = random.nextInt(100) + 1;
        int num = 0;
        int count = 0;

        System.out.println("введите число от 1 до 100");

        while (num != randomNum){


            num = scanner.nextInt();
            count++;

            if (num < randomNum){
                System.out.println("Я сам в шоке, но, загаданное число больше, брат");
            } else if (num > randomNum){
                System.out.println("Не ожидал от тебя такого. Загаданное число меньше, брат");
            }else {
                System.out.println("Поздаравляю, вы угадали. Число " + num + " количество попыток " + count);
            }
        }
    }
}