import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Game game = new Game();
        while (true) {
            game.render();
            System.out.println("Двигаться с клавишами (w/a/s/d): ");
            char input = sc.next().charAt(0);
            if (game.update(input)) {
                System.out.println("Проиграл :(");
                break;
            }
            System.out.println();
        }
        sc.close();
    }
}