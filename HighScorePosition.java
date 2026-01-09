// Online Java Compiler
// Use this editor to write, compile and run your Java code online

class HighScorePosition {

    public static void highScorePosition(String name, int position){

        System.out.println(name + " has managed to have position : " + position );

    }

    public static short calculateHighScorePosition(int playerScore){

        short result = 0;

        if (playerScore >=100 && playerScore < 500){
            result = 3;
        } else if (playerScore >=500 && playerScore < 1000){
            result = 2;
        }  else if (playerScore >= 1000){
            result = 1;
        } else {
            result = 4;
        }

        return result;


    }


    public static void main(String[] args) {
        highScorePosition("Mahesh", 4);
        System.out.println(calculateHighScorePosition(659));

    }
}