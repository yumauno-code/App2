package App2_anyGames.src;
import java.util.*;
public class Kazuate {

    public void selectMode(int selectedMode){
        Scanner sc = new Scanner(System.in);
        
        switch(selectedMode){
            case 1:
                System.out.println("If you guess, you will be given a hint. If the target number is high or low");
                break;

            case 2:
                System.out.println("If you guess, you will be given a hint that the target numger is high or low");
                break;
            
            case 3:
                System.out.println("If you guess, you will be given hints that target number1 and target number2 are high or low");
                break;
        }
    }

    public void gameBodyA(int selectedMode){
        int MAX = switch(selectedMode){
            case 1 -> 101;
            case 2 -> 102;
            default -> throw new  IllegalArgumentException("例外");
        };

        Scanner sc = new Scanner(System.in);
        int target = (int) Math.floor(Math.random()*MAX);        
        int answer = sc.nextInt();

        while(target != answer){
            if(target > answer){
                System.out.println("target number is high");
            }else{
                System.out.println("target number is low");
            }
            answer = sc.nextInt();
        }

        System.out.println(answer+" is target number!\nCongratulations!");
    }

    public void gameBodyB(int selectedMode){
        Scanner sc = new Scanner(System.in);
        int target1 = (int) Math.floor(Math.random()*101), 
            target2 = (int) Math.floor(Math.random()*101);
        
        System.out.print("answer1:");
        int answer1 = sc.nextInt();
        System.out.print("answer2:");
        int answer2 = sc.nextInt();

        while(target1 != answer1 && target2 != answer2){
            if(target1>answer1){
                System.out.println("target number1 is high");
            }else if(target1<answer1){
                System.out.println("target number1 is low");
            }else{
                System.out.println(answer1+" is target number1!");
            }

            if(target2>answer2){
                System.out.println("target number2 is high");
            }else if(target2<answer2){
                System.out.println("target number2 is low");
            }else{
                System.out.println(answer2+" is target number2!");
            }
            System.out.print("answer1:");
            answer1 = sc.nextInt();
            System.out.print("answer2:");
            answer2 = sc.nextInt();
        }

        System.out.println(answer1+" & "+answer2+" is target number!\nCongratulations!");

    }
}
