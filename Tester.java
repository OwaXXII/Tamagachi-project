import java.util.Scanner;
public class Tester
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.println("Name your Phoenix!");
        String name = input.nextLine();
        Phoenix bird = new Phoenix(name);
        String play = "";
        System.out.println(bird);
        while (!play.equals("5")){
            System.out.println("What do you want to do?");
            System.out.println("1. Feed pet");
            System.out.println("2. Play with pet");
            System.out.println("3. Nothing");
            System.out.println("4. Treat");
            System.out.println("5. Quit");
            play = "";
            play = input.nextLine();
            while (!play.equals("1") && !play.equals("2") && !play.equals("3") && !play.equals("4") && !play.equals("")){
                System.out.println("Type a valid response.");
                play = input.nextLine();
            }
            if (play.equals("1")){
                System.out.println("How much food?");
                double amount = input.nextDouble();
                play = input.nextLine();
                while(amount < 1 || amount > 100){
                    System.out.println("Type a value between 1-100");
                    amount = input.nextInt();
                    play = input.nextLine();
                }
                bird.feed(amount);
                System.out.println(bird);
                play = "";
            }
            else if (play.equals("2")){
                System.out.println("How long do you play? (1-60)");
                double time = input.nextDouble();
                while(time < 1 || time > 60){
                    System.out.println("Type a value between 1-60");
                    time = input.nextInt();
                }
                play = input.nextLine();
                bird.play(time);
                System.out.println(bird);
            }
            else if (play.equals("3")){
                bird.nothing1();
                bird.nothing2();
                System.out.println(name + " is not happy about that..");
                bird.die();
                bird.dieComment();
                bird.end();
                bird.resetH();
                bird.resetS();
                System.out.println(bird);
            }
            else if (play.equals("4")){
                System.out.println("1 or 2");
                String op = input.nextLine();
                while (!op.equals("1") && !op.equals("2")){
                    System.out.println("Type '1' or '2'");
                    op = input.nextLine();
                }
                bird.treat(op);
                System.out.println(bird);
            }
        }
        System.out.println("Bye bye!");
    }
}