public class NumberPalindrome {

    public static boolean isPalindrome(int number){

        int positiveNumber = Math.abs(number);



        int originalPositiveNumber = positiveNumber;


        int reverse = 0;

        int i = 0;

        while (positiveNumber > 0){

            int lastDigit =  positiveNumber % 10;

            reverse =  (reverse * 10) + lastDigit;
            i++;

            positiveNumber = (int) (positiveNumber / 10);


        } // while loop

        return originalPositiveNumber == reverse;

    } // function
} // class