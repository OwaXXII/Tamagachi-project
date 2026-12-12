import java.util.Scanner;
public class Phoenix {
    Scanner input = new Scanner(System.in);
    // Pet Variables
    private static String name;
    private int playerDeaths;
    private double hunger;
    private double sanity;
    
    public Phoenix(String a){
        this.name = a;
        playerDeaths = 0;
        hunger = 50;
        sanity = 50;
    }

    public Phoenix(String a, int e){
        this.name = a;
        playerDeaths = e;
        hunger = 50;
        sanity = 50;
    }

    // get
public double getSanity(){
    return sanity;
}
public double getHunger(){
    return hunger;
}
public int getDeaths(){
    return playerDeaths;
}
public String getName(){
    return name;
}
    
    // Printable Stats
    public String toString(){
        String status = "\n";
        status += "\nPlayer Deaths: " + playerDeaths;
        status += "\n--------------";
        status += "\n";
        status += this.name + "'s Info";
        if(hunger >= 90){
            status += "\nStatus: Full";
        }
        else if(hunger >= 50){
            status += "\nStatus: Hungry";
        }
        else if(hunger <= 0){
            status +="\nStatus: Hangry";
        }
        else{
            status +="\nStatus: Starving";
        }
        status += "\nSanity: " + (int)sanity;
        status += "\n";
        return status;
    }
    // What owner does to pet
    public double feed(double amount){
        hunger += amount*15;
        if (hunger >= 100){
            hunger = 100;
        }
        return hunger;
    }
    public double play(double time){
        sanity += time*7;
        if (sanity >= 100){
            sanity = 100;
        }
        return sanity;
    }
    public double nothing1(){
        return sanity-=10;
    }
    public double nothing2(){
        return hunger-=5;
    }
    public double treat(String option){
        if (option.equals("1")){
            sanity++;
            if (sanity >= 100){
                sanity = 100;
            }
            return sanity;
        }
        else{
            hunger+=3;
            if (hunger >= 100){
                hunger = 100;
            }
            return hunger;
        }
    }
    // Die
    public int die(){
        if (hunger <= 0 || sanity <= 0){
            return playerDeaths++;
        }
        else{
            return playerDeaths;
        }
    }
    public double resetH(){
        if (hunger <= 0){
            return hunger = 50;
        }
        else{
            return hunger;
        }
    }
    public double resetS(){
        if (sanity <= 0){
            return sanity = 50;
        }
        else{
            return sanity;
        }
    }
    public void dieComment(){
        if (hunger <=0){
            System.out.println(comment1());
            System.out.println("");
        }
        else if (sanity <= 0){
            System.out.println(comment2());
            System.out.println("");
        }
    }
    public String comment1(){
        int a = (int)(Math.random()*(5-1)-1);
        if (a == 1){
            return this.name + " took a bite out of YOU!!";
        }
        else if (a == 2){
            return "You looked delicious...";
        }
        else if (a == 3){
            return this.name + " used you as an ingredient for yummy curry!";
        }
        else if (a == 4){
            return "*Crunch Crunch*";
        }
        else{
            return "You starved the Phoenix... loser.";
        }
    }
    public String comment2(){
        int a = (int)(Math.random()*(5-1)-1);
        if (a == 1){
            return this.name + " got bored and killed you.";
        }
        else if (a == 2){
            return "You didn't survive the 50 story drop.";
        }
        else if (a == 3){
            return this.name + " got mad and trew a flaming tantrum";
        }
        else if (a == 4){
            return "*Oof*";
        }
        else{
            return "You ignored the Phoenix... loser.";
        }
    }
    public void end(){
        if (hunger <= 0 || sanity <=0){
            System.out.println("Do you wish to try again??");
            System.out.println("1. Yes");
            System.out.println("2. No");
            String answer = input.nextLine();
            while (!answer.equals("1") && !answer.equals("2")){
                System.out.println("Type a valid response.");
                answer = input.nextLine();
            }
            if (answer.equals("1")){
                System.out.println("If you say so..");
            }
            else{
                System.out.println("Good Choice!");
                System.exit(0);
            }
        }
    }
}