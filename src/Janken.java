package App2_anyGames.src;
import java.util.*;

public class Janken {
    int COM = 0;
    int PLAYER = 1;
    public void selectMode(int selectedMode){
        switch(selectedMode){
            case 1:
                System.out.println("You can select in gu- tyoki pa-");
                break;

            case 2:
                System.out.println("You can select in gu- tyoki pa-, this mode is BO5");
                break;

            case 3:
                System.out.println("You can select in gu- tyoki pa- after, you can select up left right down");
                break;

        }
    }
    private String getHand(int hand){
        String returnHand = switch(hand){
            case 1 -> "gu-";
            case 2 -> "tyoki";
            case 3 -> "pa-";
            default -> "no hand";
        };
        return returnHand;
    }

    private void showHand(int comHand, int playerHand){
        System.out.println("comHand: "+getHand(comHand)+"\nyourHand: "+getHand(playerHand));
    }
    private void showAiko(){
        System.out.println("this game is aiko Janken agein");
    }
    private int shouhai(int comHand,int playerHand){
        int winer;
        if((comHand==1 && playerHand==3)||(comHand==2 && playerHand==1)||(comHand==3 && playerHand==2)){
            System.out.println("You Win");
            winer = PLAYER;
        }else{
            System.out.println("You lose");
            winer = COM;
        }
        return winer;
    }

    private int gameBodyJanken(){
        Scanner sc = new Scanner(System.in);
        int comHand=(int) Math.floor(Math.random()*3)+1;
        System.out.println("select your hand|1: gu-|2: tyoki|3:pa-|");
        int playerHand=sc.nextInt();

        showHand(comHand,playerHand);
        
        while(comHand==playerHand){
            showAiko();
            comHand = (int) Math.floor(Math.random()*3)+1;
            System.out.println("select your hand|1: gu-|2: tyoki|3:pa-|");
            playerHand = sc.nextInt();
            showHand(comHand,playerHand);
        }

        return shouhai(comHand,playerHand);
        
    }
    public void gameBodyNomal(){
        gameBodyJanken();
    }

    public void gameBodyBO5(){
        int comWins=0,playerWins=0;
        int winer;
        while(comWins<3 && playerWins<3){
            winer = gameBodyJanken();
            if(winer==COM){
                comWins++;
            }else{
                playerWins++;
            }
            System.out.println("com: "+comWins+" win now\nplayer: "+playerWins+" win now");
        }
        if(comWins==3){
            System.out.println("You lose this game");
        }else{
            System.out.println("You win this game");
        }
    }

    private void showMuki(int comMuki,int playerMuki){
        final int UP=1,LEFT=2,RIGHT=3,DOWN=4;

        System.out.print("com direction: ");
        switch(comMuki){
            case UP:
                System.out.println("up");
                break;
            case LEFT:
                System.out.println("left");
                break;
            case RIGHT:
                System.out.println("right");
                break;
            case DOWN:
                System.out.println("down");
            default:
                System.out.println("no direction");
        }

        System.out.print("player direction: ");
        switch(playerMuki){
            case UP:
                System.out.println("up");
                break;
            case LEFT:
                System.out.println("left");
                break;
            case RIGHT:
                System.out.println("right");
                break;
            case DOWN:
                System.out.println("down");
            default:
                System.out.println("no direction");
        }
    }

    public void gameBodyLookOverThere(){
        Scanner sc = new Scanner(System.in);
        int comMuki,playerMuki;
        int winer;
        int gameWiner = 2;

        while(gameWiner==2){
            winer = gameBodyJanken();

            if(winer==COM){
                System.out.println("Please choose a different direction from com\n|1: up|2: left|3: right|4: down|");
                comMuki = (int) Math.floor(Math.random()*4)+1;
                playerMuki = sc.nextInt();

                showMuki(comMuki,playerMuki);
                
                if(comMuki!=playerMuki){
                    System.out.println("You safe");
                }else{
                    gameWiner=COM;
                }
            }else{
                System.out.println("please choose a same direction from com\n|1: up|2: left|3: right|4: down|");
                comMuki = (int) Math.floor(Math.random()*4)+1;
                playerMuki = sc.nextInt();

                showMuki(comMuki,playerMuki);

                if(comMuki!=playerMuki){
                    System.out.println("Com safe");
                }else{
                    gameWiner=PLAYER;
                }
            }
        }

        if(gameWiner==PLAYER){
            System.out.println("You win this game!");
        }else{
            System.out.println("You lose this game");
        }
    }
}
