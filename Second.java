public class Second {
    int oneChips = 3;
    int twoChips = 3;
    int threeChips = 3;
    int fourChips = 3;
    int fiveChips = 3;
    int sixChips = 3;
    int sevenChips = 3;
    int eightChips = 3;
    int nineChips = 3;
    int tenChips = 3;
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
    int fiveWins = 0;
    int sixWins = 0;
    int sevenWins = 0;
    int eightWins = 0;
    int nineWins = 0;
    int tenWins = 0;
    int totalRounds = 0;
    String winner = "";
    public static void main(String[] args) {
        Second mySecond = new Second();
    }
    public Second(){
//        for(int a=0; a<3; a++){
//            oneChips = a+1;
//            for(int b=0; b<3; b++){
//                twoChips = b+1;
//                for(int c=0; c<3;c++){
//                    threeChips = c+1;
//                    for(int d=0; d<3; d++){
//                        fourChips = d+1;
//                    }
//                }
//            }
//        }
        for(int x=0;x<1000000;x++){
            oneChips = 3;
            twoChips = 3;
            threeChips = 3;
            fourChips = 3;
            fiveChips = 3;
            sixChips = 3;
            sevenChips = 3;
            eightChips = 3;
            nineChips = 3;
            tenChips = 3;
            roundsPlayed = 0;
            roll1();
            totalRounds += roundsPlayed;
        }
        //System.out.println("games over");
        System.out.println("one wins " + oneWins + " times with a total of " + oneFinalChips + " chips.");
        System.out.println("two wins " + twoWins + " times with an total of " + twoFinalChips + " chips.");
        System.out.println("three wins " + threeWins + " times with an total of " + threeFinalChips + " chips.");
        System.out.println("four wins " + fourWins + " times with an total of " + fourFinalChips + " chips.");
        System.out.println("five wins " + fiveWins);
        System.out.println("six wins " + sixWins);
        System.out.println("seven wins " + sevenWins);
        System.out.println("eight wins " + eightWins);
        System.out.println("nine wins " + nineWins);
        //System.out.println("ten wins " + tenWins);
        //System.out.println("rounds played " + totalRounds);
        //System.out.println();
        //System.out.println("1) round zero: " + oneWinRdZero + ", round one: " + oneWinRdOne + ", round two: " + oneWinRdTwo + ", round three: " + oneWinRdThree);
        //System.out.println("2) round zero: " + twoWinRdZero + ", round one: " + twoWinRdOne + ", round two: " + twoWinRdTwo + ", round three: " + twoWinRdThree);
        //System.out.println("3) round zero: " + threeWinRdZero + ", round one: " + threeWinRdOne + ", round two: " + threeWinRdTwo + ", round three: " + threeWinRdThree);
        //System.out.println("4) round zero: " + fourWinRdZero + ", round one: " + fourWinRdOne + ", round two: " + fourWinRdTwo + ", round three: " + fourWinRdThree);
    }
    public void roll1(){
        if(twoChips == 0 && threeChips == 0 && fourChips == 0 && fiveChips == 0 && sixChips == 0   ){
            //System.out.println("player one wins");
            oneWins += 1;
            oneFinalChips = oneFinalChips + oneChips;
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
        }if(oneChips == 0){
            //System.out.println("player 1 skipped");
        }else{
            if(oneChips >= 3){
                //System.out.println("player 1 rolling 3 dice");
                for (int x = 0; x < 3; x++) {
                    double di = Math.random() * 6;
                    if (di <= 3) {
                        //System.out.println("kept chip with di #" + x);
                    }
                    if (di > 3) {
                        oneChips = oneChips - 1;
                        //System.out.println("lost chip with di #" + x);
                    }
                    if (di > 3 && di <= 4) {
                        twoChips = twoChips + 1;
                        //System.out.println("chip to the right with di #" + x);
                    }
                    if (di > 4 && di <= 5) {
                        sixChips = sixChips + 1;
                        //System.out.println("chip to the left with di #" + x);
                    }
                }
            }else {
                //System.out.println("player 1 rolling " + oneChips + " dice");
                for (int x = 0; x < oneChips; x++) {
                    double di = Math.random() * 6;
                    if (di <= 3) {
                        //System.out.println("kept chip with di #" + x);
                    }
                    if (di > 3) {
                        oneChips = oneChips - 1;
                        //System.out.println("lost chip with di #" + x);
                    }
                    if (di > 3 && di <= 4) {
                        twoChips = twoChips + 1;
                        //System.out.println("chip to the right with di #" + x);
                    }
                    if (di > 4 && di <= 5) {
                        sixChips = sixChips + 1;
                        //System.out.println("chip to the left with di #" + x);
                    }
                }
            }
        }
        ////System.out.println("turn over. 1) " + oneChips + ",   2) " + twoChips + ",   3) " + threeChips + ",   4) " + fourChips);
        roll2();
    }
    public void roll2(){
        if(oneChips == 0 && threeChips == 0 && fourChips == 0 && fiveChips == 0 && sixChips == 0   ){
            //System.out.println("player two wins");
            twoWins += 1;
            twoFinalChips = twoFinalChips + twoChips;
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
        }if(twoChips == 0){
            //System.out.println("player 2 skipped");
        }else{
            if(twoChips >= 3) {
                //System.out.println("player 2 rolling 3 dice");
                for (int x = 0; x < twoChips; x++) {
                    double di = Math.random() * 6;
                    if (di <= 3) {
                        //System.out.println("kept chip with di #" + x);
                    }
                    if (di > 3) {
                        twoChips = twoChips - 1;
                        //System.out.println("lost chip with di #" + x);
                    }
                    if (di > 3 && di <= 4) {
                        threeChips = threeChips + 1;
                        //System.out.println("chip to the right with di #" + x);
                    }
                    if (di > 4 && di <= 5) {
                        oneChips = oneChips + 1;
                        //System.out.println("chip to the left with di #" + x);
                    }
                }
            }else{
                //System.out.println("player 2 rolling " + twoChips + " dice");
                for (int x = 0; x < twoChips; x++) {
                    double di = Math.random() * 6;
                    if (di <= 3) {
                        //System.out.println("kept chip with di #" + x);
                    }
                    if (di > 3) {
                        twoChips = twoChips - 1;
                        //System.out.println("lost chip with di #" + x);
                    }
                    if (di > 3 && di <= 4) {
                        threeChips = threeChips + 1;
                        //System.out.println("chip to the right with di #" + x);
                    }
                    if (di > 4 && di <= 5) {
                        oneChips = oneChips + 1;
                        //System.out.println("chip to the left with di #" + x);
                    }
                }
            }
        }
        ////System.out.println("turn over. 1) " + oneChips + ",   2) " + twoChips + ",   3) " + threeChips + ",   4) " + fourChips);
        roll3();
    }
    public void roll3(){
        if(oneChips == 0 && twoChips == 0 && fourChips == 0 && fiveChips == 0 && sixChips == 0   ){
            //System.out.println("player three wins");
            threeWins += 1;
            threeFinalChips = threeFinalChips + threeChips;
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
        }if(threeChips == 0){
            //System.out.println("player 3 skipped");
        }else{
            if(threeChips >= 3){
                //System.out.println("player 3 rolling 3 dice");
                for (int x = 0; x < 3; x++) {
                    double di = Math.random() * 6;
                    if (di <= 3) {
                        //System.out.println("kept chip with di #" + x);
                    }
                    if (di > 3) {
                        threeChips = threeChips - 1;
                        //System.out.println("lost chip with di #" + x);
                    }
                    if (di > 3 && di <= 4) {
                        fourChips = fourChips + 1;
                        //System.out.println("chip to the right with di #" + x);
                    }
                    if (di > 4 && di <= 5) {
                        twoChips = twoChips + 1;
                        //System.out.println("chip to the left with di #" + x);
                    }
                }
            }else{
                for (int x = 0; x < threeChips; x++) {
                    double di = Math.random() * 6;
                    if (di <= 3) {
                        //System.out.println("kept chip with di #" + x);
                    }
                    if (di > 3) {
                        threeChips = threeChips - 1;
                        //System.out.println("lost chip with di #" + x);
                    }
                    if (di > 3 && di <= 4) {
                        fourChips = fourChips + 1;
                        //System.out.println("chip to the right with di #" + x);
                    }
                    if (di > 4 && di <= 5) {
                        twoChips = twoChips + 1;
                        //System.out.println("chip to the left with di #" + x);
                    }
                }
            }
        }
        ////System.out.println("turn over. 1) " + oneChips + ",   2) " + twoChips + ",   3) " + threeChips + ",   4) " + fourChips);
        roll4();
    }
    public void roll4(){
        if(oneChips == 0 && twoChips == 0 && threeChips == 0 && fiveChips == 0 && sixChips == 0   ){
            //System.out.println("player four wins");
            fourWins += 1;
            fourFinalChips = fourFinalChips + fourChips;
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
        }if(fourChips == 0){
            //System.out.println("player 4 skipped");
        }else {
            if (fourChips >= 3) {
                //System.out.println("player 4 rolling 3 dice");
                for (int x = 0; x < 3; x++) {
                    double di = Math.random() * 6;
                    if (di <= 3) {
                        //System.out.println("kept chip with di #" + x);
                    }
                    if (di > 3) {
                        fourChips = fourChips - 1;
                        //System.out.println("lost chip with di #" + x);
                    }
                    if (di > 3 && di <= 4) {
                        fiveChips = fiveChips + 1;
                        //System.out.println("chip to the right with di #" + x);
                    }
                    if (di > 4 && di <= 5) {
                        threeChips = threeChips + 1;
                        //System.out.println("chip to the left with di #" + x);
                    }
                }
            }else{
                //System.out.println("player 4 rolling " + fourChips + " dice");
                for (int x = 0; x < fourChips; x++) {
                    double di = Math.random() * 6;
                    if (di <= 3) {
                        //System.out.println("kept chip with di #" + x);
                    }
                    if (di > 3) {
                        fourChips = fourChips - 1;
                        //System.out.println("lost chip with di #" + x);
                    }
                    if (di > 3 && di <= 4) {
                        fiveChips = fiveChips + 1;
                        //System.out.println("chip to the right with di #" + x);
                    }
                    if (di > 4 && di <= 5) {
                        threeChips = threeChips + 1;
                        //System.out.println("chip to the left with di #" + x);
                    }
                }
            }
        }
        ////System.out.println("turn over. 1) " + oneChips + ",   2) " + twoChips + ",   3) " + threeChips + ",   4) " + fourChips);
        roll5();
    }
    public void roll5(){
        if(twoChips == 0 && threeChips == 0 && fourChips == 0 && oneChips == 0 && sixChips == 0   ){
            //System.out.println("player five wins");
            fiveWins += 1;
            return;
        }if(fiveChips == 0){
            //System.out.println("player 5 skipped");
        }else{
            if(fiveChips >= 3){
                ////System.out.println("player 1 rolling 3 dice");
                for (int x = 0; x < 3; x++) {
                    double di = Math.random() * 6;
                    if (di <= 3) {
                        //System.out.println("kept chip with di #" + x);
                    }
                    if (di > 3) {
                        fiveChips = fiveChips - 1;
                        //System.out.println("lost chip with di #" + x);
                    }
                    if (di > 3 && di <= 4) {
                        sixChips = sixChips + 1;
                        //System.out.println("chip to the right with di #" + x);
                    }
                    if (di > 4 && di <= 5) {
                        fourChips = fourChips + 1;
                        //System.out.println("chip to the left with di #" + x);
                    }
                }
            }else {
                //System.out.println("player 5 rolling " + fiveChips + " dice");
                for (int x = 0; x < fiveChips; x++) {
                    double di = Math.random() * 6;
                    if (di <= 3) {
                        //System.out.println("kept chip with di #" + x);
                    }
                    if (di > 3) {
                        fiveChips = fiveChips - 1;
                        //System.out.println("lost chip with di #" + x);
                    }
                    if (di > 3 && di <= 4) {
                        sixChips = sixChips + 1;
                        //System.out.println("chip to the right with di #" + x);
                    }
                    if (di > 4 && di <= 5) {
                        fourChips = fourChips + 1;
                        //System.out.println("chip to the left with di #" + x);
                    }
                }
            }
        }
        ////System.out.println("turn over. 1) " + oneChips + ",   2) " + twoChips + ",   3) " + threeChips + ",   4) " + fourChips);
        roll6();
    }
    public void roll6(){
        if(twoChips == 0 && threeChips == 0 && fourChips == 0 && oneChips == 0 && fiveChips == 0){
            //System.out.println("player six wins");
            sixWins += 1;
            return;
        }if(sixChips == 0){
            //System.out.println("player 6 skipped");
        }else{
            if(sixChips >= 3){
                //System.out.println("player 6 rolling 3 dice");
                for (int x = 0; x < 3; x++) {
                    double di = Math.random() * 6;
                    if (di <= 3) {
                        //System.out.println("kept chip with di #" + x);
                    }
                    if (di > 3) {
                        sixChips = sixChips - 1;
                        //System.out.println("lost chip with di #" + x);
                    }
                    if (di > 3 && di <= 4) {
                        oneChips = oneChips + 1;
                        //System.out.println("chip to the right with di #" + x);
                    }
                    if (di > 4 && di <= 5) {
                        fiveChips = fiveChips + 1;
                        //System.out.println("chip to the left with di #" + x);
                    }
                }
            }else {
                //System.out.println("player 6 rolling " + sixChips + " dice");
                for (int x = 0; x < sixChips; x++) {
                    double di = Math.random() * 6;
                    if (di <= 3) {
                        //System.out.println("kept chip with di #" + x);
                    }
                    if (di > 3) {
                        sixChips = sixChips - 1;
                        //System.out.println("lost chip with di #" + x);
                    }
                    if (di > 3 && di <= 4) {
                        oneChips = oneChips + 1;
                        //System.out.println("chip to the right with di #" + x);
                    }
                    if (di > 4 && di <= 5) {
                        fiveChips = fiveChips + 1;
                        //System.out.println("chip to the left with di #" + x);
                    }
                }
            }
        }
        ////System.out.println("turn over. 1) " + oneChips + ",   2) " + twoChips + ",   3) " + threeChips + ",   4) " + fourChips);
        roll1();
    }
//    public void roll7(){
//        if(twoChips == 0 && threeChips == 0 && fourChips == 0 && oneChips == 0 && sixChips == 0 && fiveChips == 0 && eightChips == 0  ){
//            //System.out.println("player seven wins");
//            sevenWins += 1;
//            return;
//        }if(sevenChips == 0){
//            //System.out.println("player 7 skipped");
//        }else{
//            if(sevenChips >= 3){
//                //System.out.println("player 7 rolling 3 dice");
//                for (int x = 0; x < 3; x++) {
//                    double di = Math.random() * 6;
//                    if (di <= 3) {
//                        //System.out.println("kept chip with di #" + x);
//                    }
//                    if (di > 3) {
//                        sevenChips = sevenChips - 1;
//                        //System.out.println("lost chip with di #" + x);
//                    }
//                    if (di > 3 && di <= 4) {
//                        eightChips = eightChips + 1;
//                        //System.out.println("chip to the right with di #" + x);
//                    }
//                    if (di > 4 && di <= 5) {
//                        sixChips = sixChips + 1;
//                        //System.out.println("chip to the left with di #" + x);
//                    }
//                }
//            }else {
//                //System.out.println("player 7 rolling " + sevenChips + " dice");
//                for (int x = 0; x < sevenChips; x++) {
//                    double di = Math.random() * 6;
//                    if (di <= 3) {
//                        //System.out.println("kept chip with di #" + x);
//                    }
//                    if (di > 3) {
//                        sevenChips = sevenChips - 1;
//                        //System.out.println("lost chip with di #" + x);
//                    }
//                    if (di > 3 && di <= 4) {
//                        eightChips = eightChips + 1;
//                        //System.out.println("chip to the right with di #" + x);
//                    }
//                    if (di > 4 && di <= 5) {
//                        sixChips = sixChips + 1;
//                        //System.out.println("chip to the left with di #" + x);
//                    }
//                }
//            }
//        }
//        ////System.out.println("turn over. 1) " + oneChips + ",   2) " + twoChips + ",   3) " + threeChips + ",   4) " + fourChips);
//        roll8();
//    }
//    public void roll8(){
//        if(twoChips == 0 && threeChips == 0 && fourChips == 0 && oneChips == 0 && sixChips == 0 && fiveChips == 0 && sevenChips == 0  ){
//            //System.out.println("player eight wins");
//            eightWins += 1;
//            return;
//        }if(eightChips == 0){
//            //System.out.println("player 8 skipped");
//        }else{
//            if(eightChips >= 3){
//                //System.out.println("player 8 rolling 3 dice");
//                for (int x = 0; x < 3; x++) {
//                    double di = Math.random() * 6;
//                    if (di <= 3) {
//                        //System.out.println("kept chip with di #" + x);
//                    }
//                    if (di > 3) {
//                        eightChips = eightChips - 1;
//                        //System.out.println("lost chip with di #" + x);
//                    }
//                    if (di > 3 && di <= 4) {
//                        oneChips = oneChips + 1;
//                        //System.out.println("chip to the right with di #" + x);
//                    }
//                    if (di > 4 && di <= 5) {
//                        sevenChips = sevenChips + 1;
//                        //System.out.println("chip to the left with di #" + x);
//                    }
//                }
//            }else {
//                //System.out.println("player 8 rolling " + eightChips + " dice");
//                for (int x = 0; x < eightChips; x++) {
//                    double di = Math.random() * 6;
//                    if (di <= 3) {
//                        //System.out.println("kept chip with di #" + x);
//                    }
//                    if (di > 3) {
//                        eightChips = eightChips - 1;
//                        //System.out.println("lost chip with di #" + x);
//                    }
//                    if (di > 3 && di <= 4) {
//                        oneChips = oneChips + 1;
//                        //System.out.println("chip to the right with di #" + x);
//                    }
//                    if (di > 4 && di <= 5) {
//                        sevenChips = sevenChips + 1;
//                        //System.out.println("chip to the left with di #" + x);
//                    }
//                }
//            }
//        }
//        ////System.out.println("turn over. 1) " + oneChips + ",   2) " + twoChips + ",   3) " + threeChips + ",   4) " + fourChips);
//        roll1();
//    }
//    public void roll9(){
//        if(twoChips == 0 && threeChips == 0 && fourChips == 0 && oneChips == 0 && sixChips == 0 && fiveChips == 0 && eightChips == 0 && sevenChips == 0 ){
//            //System.out.println("player nine wins");
//            nineWins += 1;
//            return;
//        }if(nineChips == 0){
//            //System.out.println("player 9 skipped");
//        }else{
//            if(nineChips >= 3){
//                //System.out.println("player 9 rolling 3 dice");
//                for (int x = 0; x < 3; x++) {
//                    double di = Math.random() * 6;
//                    if (di <= 3) {
//                        //System.out.println("kept chip with di #" + x);
//                    }
//                    if (di > 3) {
//                        nineChips = nineChips - 1;
//                        //System.out.println("lost chip with di #" + x);
//                    }
//                    if (di > 3 && di <= 4) {
//                        oneChips = oneChips + 1;
//                        //System.out.println("chip to the right with di #" + x);
//                    }
//                    if (di > 4 && di <= 5) {
//                        eightChips = eightChips + 1;
//                        //System.out.println("chip to the left with di #" + x);
//                    }
//                }
//            }else {
//                //System.out.println("player 9 rolling " + nineChips + " dice");
//                for (int x = 0; x < nineChips; x++) {
//                    double di = Math.random() * 6;
//                    if (di <= 3) {
//                        //System.out.println("kept chip with di #" + x);
//                    }
//                    if (di > 3) {
//                        nineChips = nineChips - 1;
//                        //System.out.println("lost chip with di #" + x);
//                    }
//                    if (di > 3 && di <= 4) {
//                        oneChips = oneChips + 1;
//                        //System.out.println("chip to the right with di #" + x);
//                    }
//                    if (di > 4 && di <= 5) {
//                        eightChips = eightChips + 1;
//                        //System.out.println("chip to the left with di #" + x);
//                    }
//                }
//            }
//        }
//        ////System.out.println("turn over. 1) " + oneChips + ",   2) " + twoChips + ",   3) " + threeChips + ",   4) " + fourChips);
//        roll1();
//    }
//    public void roll10(){
//        if(twoChips == 0 && threeChips == 0 && fourChips == 0 && oneChips == 0 && sixChips == 0 && fiveChips == 0 && eightChips == 0  && sevenChips == 0){
//            //System.out.println("player ten wins");
//            tenWins += 1;
//            return;
//        }if(tenChips == 0){
//            //System.out.println("player 10 skipped");
//        }else{
//            if(tenChips >= 3){
//                //System.out.println("player 10 rolling 3 dice");
//                for (int x = 0; x < 3; x++) {
//                    double di = Math.random() * 6;
//                    if (di <= 3) {
//                        //System.out.println("kept chip with di #" + x);
//                    }
//                    if (di > 3) {
//                        tenChips = tenChips - 1;
//                        //System.out.println("lost chip with di #" + x);
//                    }
//                    if (di > 3 && di <= 4) {
//                        oneChips = oneChips + 1;
//                        //System.out.println("chip to the right with di #" + x);
//                    }
//                    if (di > 4 && di <= 5) {
//                        nineChips = nineChips + 1;
//                        //System.out.println("chip to the left with di #" + x);
//                    }
//                }
//            }else {
//                //System.out.println("player 10 rolling " + tenChips + " dice");
//                for (int x = 0; x < tenChips; x++) {
//                    double di = Math.random() * 6;
//                    if (di <= 3) {
//                        //System.out.println("kept chip with di #" + x);
//                    }
//                    if (di > 3) {
//                        tenChips = tenChips - 1;
//                        //System.out.println("lost chip with di #" + x);
//                    }
//                    if (di > 3 && di <= 4) {
//                        oneChips = oneChips + 1;
//                        //System.out.println("chip to the right with di #" + x);
//                    }
//                    if (di > 4 && di <= 5) {
//                        nineChips = nineChips + 1;
//                        //System.out.println("chip to the left with di #" + x);
//                    }
//                }
//            }
//        }
//        //System.out.println("round over. 1) " + oneChips + ",   2) " + twoChips + ",   3) " + threeChips + ",   4) " + fourChips + ",   5) " + fiveChips + ",   6) " + sixChips + ",   7) " + sevenChips + ",   8) " + eightChips + ",   9) " + nineChips + ",   10) " + tenChips);
//        roundsPlayed += 1;
//        roll1();
//    }
}

