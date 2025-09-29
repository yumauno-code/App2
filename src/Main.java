package App2_anyGames.src;
import java.io.*;
import java.util.*;
import java.util.concurrent.TimeUnit;
public class Main {
    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome!\nLet's enjoy my games!");
        int tuzukeru = 1;
        while(tuzukeru == 1){
            System.out.println("Choose the game you want to play\n| 1: Number Guessing | 2: Janken | 3: Exit |");
            int selectedGame = 0;
            do{
                selectedGame =sc.nextInt();
                if(selectedGame<=0 || selectedGame >=4){
                    System.out.println("Plese select 1~3");
                }
            }while(selectedGame <= 0 || selectedGame >=4);
            
            if(selectedGame==3){
                break;
            }

            for(int i=0; i<2;i++){
                System.out.print("Now Loading");
                for(int j=0; j<3; j++){
                    System.out.print(".");
                    TimeUnit.SECONDS.sleep(1);
                }
                System.out.print("\n");
            }
            int selectedMode;
            switch(selectedGame){
                case 1:
                    System.out.println("Number Gessing!");
                    Kazuate appKazuate = new Kazuate();
                    System.out.println("Select the mode you want to play!\n|1: Gessing in 0~100|2: Gessing in 0~200|3: Gessing double numbers in 0~100|");
                    selectedMode = sc.nextInt();
                    appKazuate.selectMode(selectedMode);
                    switch(selectedMode){
                        case 1,2:
                            appKazuate.gameBodyA(selectedMode);
                            break;

                        case 3:
                            appKazuate.gameBodyB(selectedMode);
                            break;
                    }
                    
                    break;
                
                case 2:
                    System.out.println("janken");
                    Janken appJanken = new Janken();
                    System.out.println("Select the mode you want to play!\n|1: nomal Janken|2: sansaki Janken|3: Look over there|");
                    selectedMode = sc.nextInt();
                    appJanken.selectMode(selectedMode);
                    switch(selectedMode){
                        case 1:
                            appJanken.gameBodyNomal();
                            break;
                        case 2:
                            appJanken.gameBodyBO5();
                            break;

                        case 3:
                            appJanken.gameBodyLookOverThere();
                            break;
                    }
                    
                    break;

                default:
                    break;
            }

            System.out.println("You finished game. Continue?\n|1: Yes |2: No |");
            tuzukeru = sc.nextInt();
        }
    }
}
