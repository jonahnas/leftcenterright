import java.util.Scanner;

public class Main {
    int playerOneChips = 3;
    int playerTwoChips = 3;
    int playerThreeChips = 3;
    int playerFourChips = 3;
    int roundsPlayed = 0;
    int oneWinRdZero = 0;
    int oneWinRdOne = 0;
    int oneWinRdTwo = 0;
    int oneWinRdThree = 0;
    int twoWinRdZero = 0;
    int twoWinRdOne = 0;
    int twoWinRdTwo = 0;
    int twoWinRdThree = 0;
    int threeWinRdZero = 0;
    int threeWinRdOne = 0;
    int threeWinRdTwo = 0;
    int threeWinRdThree = 0;
    int fourWinRdZero = 0;
    int fourWinRdOne = 0;
    int fourWinRdTwo = 0;
    int fourWinRdThree = 0;
    int oneWins = 0;
    int oneFinalChips = 0;
    int twoWins = 0;
    int twoFinalChips = 0;
    int threeWins = 0;
    int threeFinalChips = 0;
    int fourWins = 0;
    int fourFinalChips = 0;
    String winner = "";
    public static void main(String[] args) {
        Main myMain = new Main();
    }
    public Main(){
//        for(int a=0; a<3; a++){
//            playerOneChips = a+1;
//            for(int b=0; b<3; b++){
//                playerTwoChips = b+1;
//                for(int c=0; c<3;c++){
//                    playerThreeChips = c+1;
//                    for(int d=0; d<3; d++){
//                        playerFourChips = d+1;
//                    }
//                }
//            }
//        }
        for(int x=0;x<1;x++){
            playerOneChips = 3;
            playerTwoChips = 3;
            playerThreeChips = 3;
            playerFourChips = 3;
            roundsPlayed = 0;
            roll1();
        }
        System.out.println("games over");
//        System.out.println("one wins " + oneWins + " times with a total of " + oneFinalChips + " chips.");
//        System.out.println("two wins " + twoWins + " times with an total of " + twoFinalChips + " chips.");
//        System.out.println("three wins " + threeWins + " times with an total of " + threeFinalChips + " chips.");
//        System.out.println("four wins " + fourWins + " times with an total of " + fourFinalChips + " chips.");
//        System.out.println();
//        System.out.println("1) round zero: " + oneWinRdZero + ", round one: " + oneWinRdOne + ", round two: " + oneWinRdTwo + ", round three: " + oneWinRdThree);
//        System.out.println("2) round zero: " + twoWinRdZero + ", round one: " + twoWinRdOne + ", round two: " + twoWinRdTwo + ", round three: " + twoWinRdThree);
//        System.out.println("3) round zero: " + threeWinRdZero + ", round one: " + threeWinRdOne + ", round two: " + threeWinRdTwo + ", round three: " + threeWinRdThree);
//        System.out.println("4) round zero: " + fourWinRdZero + ", round one: " + fourWinRdOne + ", round two: " + fourWinRdTwo + ", round three: " + fourWinRdThree);
    }
    public void roll1(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Press ENTER to continue.");
        String enterString = scanner.next();
        if(playerTwoChips == 0 && playerThreeChips == 0 && playerFourChips == 0){
            System.out.println("Alex wins");
            oneWins += 1;
            oneFinalChips = oneFinalChips + playerOneChips;
            if(roundsPlayed == 0){
                oneWinRdZero = oneWinRdZero + 1;
            }if(roundsPlayed == 1){
                oneWinRdOne = oneWinRdOne + 1;
            }if(roundsPlayed == 2){
                oneWinRdTwo = oneWinRdTwo + 1;
            }if(roundsPlayed == 3){
                oneWinRdThree = oneWinRdThree + 1;
            }
            return;
        }if(playerOneChips == 0){
            System.out.println("Alex skipped");
        }else{
            if(playerOneChips >= 3){
                System.out.println("Alex rolling 3 dice");
                for (int x = 0; x < 3; x++) {
                    double di = Math.random() * 6;
                    if (di <= 3) {
                        System.out.println("kept chip with di #" + x);
                    }
                    if (di > 3) {
                        playerOneChips = playerOneChips - 1;
                        System.out.println("lost chip with di #" + x);
                    }
                    if (di > 3 && di <= 4) {
                        playerTwoChips = playerTwoChips + 1;
                        System.out.println("chip to the right (Chris) with di #" + x);
                    }
                    if (di > 4 && di <= 5) {
                        playerFourChips = playerFourChips + 1;
                        System.out.println("chip to the left (Xavier) with di #" + x);
                    }
                }
            }else {
                System.out.println("Alex rolling " + playerOneChips + " dice");
                for (int x = 0; x < playerOneChips; x++) {
                    double di = Math.random() * 6;
                    if (di <= 3) {
                        System.out.println("kept chip with di #" + x);
                    }
                    if (di > 3) {
                        playerOneChips = playerOneChips - 1;
                        System.out.println("lost chip with di #" + x);
                    }
                    if (di > 3 && di <= 4) {
                        playerTwoChips = playerTwoChips + 1;
                        System.out.println("chip to the right (Chris) with di #" + x);
                    }
                    if (di > 4 && di <= 5) {
                        playerFourChips = playerFourChips + 1;
                        System.out.println("chip to the left (Xavier) with di #" + x);
                    }
                }
            }
        }
        System.out.println("turn over. Alex) " + playerOneChips + ",   Chris) " + playerTwoChips + ",   Sarah) " + playerThreeChips + ",   Xavier) " + playerFourChips);
        roll2();
    }
    public void roll2(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Press ENTER to continue.");
        String enterString = scanner.next();
        if(playerOneChips == 0 && playerThreeChips == 0 && playerFourChips == 0){
            System.out.println("Chris wins");
            twoWins += 1;
            twoFinalChips = twoFinalChips + playerTwoChips;
            if(roundsPlayed == 0){
                twoWinRdZero = twoWinRdZero + 1;
            }if(roundsPlayed == 1){
                twoWinRdOne = twoWinRdOne + 1;
            }if(roundsPlayed == 2){
                twoWinRdTwo = twoWinRdTwo + 1;
            }if(roundsPlayed == 3){
                twoWinRdThree = twoWinRdThree + 1;
            }
            return;
        }if(playerTwoChips == 0){
            System.out.println("Chris skipped");
        }else{
            if(playerTwoChips >= 3) {
                System.out.println("Chris rolling 3 dice");
                for (int x = 0; x < playerTwoChips; x++) {
                    double di = Math.random() * 6;
                    if (di <= 3) {
                        System.out.println("kept chip with di #" + x);
                    }
                    if (di > 3) {
                        playerTwoChips = playerTwoChips - 1;
                        System.out.println("lost chip with di #" + x);
                    }
                    if (di > 3 && di <= 4) {
                        playerThreeChips = playerThreeChips + 1;
                        System.out.println("chip to the right (Sarah) with di #" + x);
                    }
                    if (di > 4 && di <= 5) {
                        playerOneChips = playerOneChips + 1;
                        System.out.println("chip to the left (Alex) with di #" + x);
                    }
                }
            }else{
                System.out.println("Chris rolling " + playerTwoChips + " dice");
                for (int x = 0; x < playerTwoChips; x++) {
                    double di = Math.random() * 6;
                    if (di <= 3) {
                        System.out.println("kept chip with di #" + x);
                    }
                    if (di > 3) {
                        playerTwoChips = playerTwoChips - 1;
                        System.out.println("lost chip with di #" + x);
                    }
                    if (di > 3 && di <= 4) {
                        playerThreeChips = playerThreeChips + 1;
                        System.out.println("chip to the right (Sarah) with di #" + x);
                    }
                    if (di > 4 && di <= 5) {
                        playerOneChips = playerOneChips + 1;
                        System.out.println("chip to the left (Alex) with di #" + x);
                    }
                }
            }
        }
        System.out.println("turn over. Alex) " + playerOneChips + ",   Chris) " + playerTwoChips + ",   Sarah) " + playerThreeChips + ",   Xavier) " + playerFourChips);
        roll3();
        }
    public void roll3(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Press ENTER to continue.");
        String enterString = scanner.next();
        if(playerOneChips == 0 && playerTwoChips == 0 && playerFourChips == 0){
            System.out.println("Sarah wins");
            threeWins += 1;
            threeFinalChips = threeFinalChips + playerThreeChips;
            if(roundsPlayed == 0){
                threeWinRdZero = threeWinRdZero + 1;
            }if(roundsPlayed == 1){
                threeWinRdOne = threeWinRdOne + 1;
            }if(roundsPlayed == 2){
                threeWinRdTwo = threeWinRdTwo + 1;
            }if(roundsPlayed == 3){
                threeWinRdThree = threeWinRdThree + 1;
            }
            return;
        }if(playerThreeChips == 0){
            System.out.println("Sarah skipped");
        }else{
            if(playerThreeChips >= 3){
                System.out.println("Sarah rolling 3 dice");
                for (int x = 0; x < 3; x++) {
                    double di = Math.random() * 6;
                    if (di <= 3) {
                        System.out.println("kept chip with di #" + x);
                    }
                    if (di > 3) {
                        playerThreeChips = playerThreeChips - 1;
                        System.out.println("lost chip with di #" + x);
                    }
                    if (di > 3 && di <= 4) {
                        playerFourChips = playerFourChips + 1;
                        System.out.println("chip to the right (Xavier) with di #" + x);
                    }
                    if (di > 4 && di <= 5) {
                        playerTwoChips = playerTwoChips + 1;
                        System.out.println("chip to the left (Chris) with di #" + x);
                    }
                }
            }else{
                for (int x = 0; x < playerThreeChips; x++) {
                    double di = Math.random() * 6;
                    if (di <= 3) {
                        System.out.println("kept chip with di #" + x);
                    }
                    if (di > 3) {
                        playerThreeChips = playerThreeChips - 1;
                        System.out.println("lost chip with di #" + x);
                    }
                    if (di > 3 && di <= 4) {
                        playerFourChips = playerFourChips + 1;
                        System.out.println("chip to the right (Xavier) with di #" + x);
                    }
                    if (di > 4 && di <= 5) {
                        playerTwoChips = playerTwoChips + 1;
                        System.out.println("chip to the left (Chris) with di #" + x);
                    }
                }
            }
        }
        System.out.println("turn over. Alex) " + playerOneChips + ",   Chris) " + playerTwoChips + ",   Sarah) " + playerThreeChips + ",   Xavier) " + playerFourChips);
        roll4();
    }
    public void roll4(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Press ENTER to continue.");
        String enterString = scanner.next();
        if(playerOneChips == 0 && playerTwoChips == 0 && playerThreeChips == 0){
            System.out.println("Xavier wins");
            fourWins += 1;
            fourFinalChips = fourFinalChips + playerFourChips;
            if(roundsPlayed == 0){
                fourWinRdZero = fourWinRdZero + 1;
            }if(roundsPlayed == 1){
                fourWinRdOne = fourWinRdOne + 1;
            }if(roundsPlayed == 2){
                fourWinRdTwo = fourWinRdTwo + 1;
            }if(roundsPlayed == 3){
                fourWinRdThree = fourWinRdThree + 1;
            }
            return;
        }if(playerFourChips == 0){
            System.out.println("Xavier skipped");
        }else {
            if (playerFourChips >= 3) {
                System.out.println("Xavier rolling 3 dice");
                for (int x = 0; x < 3; x++) {
                    double di = Math.random() * 6;
                    if (di <= 3) {
                        System.out.println("kept chip with di #" + x);
                    }
                    if (di > 3) {
                        playerFourChips = playerFourChips - 1;
                        System.out.println("lost chip with di #" + x);
                    }
                    if (di > 3 && di <= 4) {
                        playerOneChips = playerOneChips + 1;
                        System.out.println("chip to the right (Alex) with di #" + x);
                    }
                    if (di > 4 && di <= 5) {
                        playerThreeChips = playerThreeChips + 1;
                        System.out.println("chip to the left (Sarah) with di #" + x);
                    }
                }
            }else{
                System.out.println("Xavier rolling " + playerFourChips + " dice");
                for (int x = 0; x < playerFourChips; x++) {
                    double di = Math.random() * 6;
                    if (di <= 3) {
                        System.out.println("kept chip with di #" + x);
                    }
                    if (di > 3) {
                        playerFourChips = playerFourChips - 1;
                        System.out.println("lost chip with di #" + x);
                    }
                    if (di > 3 && di <= 4) {
                        playerOneChips = playerOneChips + 1;
                        System.out.println("chip to the right (Alex) with di #" + x);
                    }
                    if (di > 4 && di <= 5) {
                        playerThreeChips = playerThreeChips + 1;
                        System.out.println("chip to the left (Sarah) with di #" + x);
                    }
                }
            }
        }
        System.out.println("turn over. Alex) " + playerOneChips + ",   Chris) " + playerTwoChips + ",   Sarah) " + playerThreeChips + ",   Xavier) " + playerFourChips);
        roundsPlayed += 1;
        roll1();
    }
}
