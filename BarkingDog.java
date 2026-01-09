public class BarkingDog {
    public static boolean shouldWakeUp (boolean barking , int  hourOfTheDay ) {

        if (barking && ( (hourOfTheDay >= 0 &&  hourOfTheDay < 8) || (hourOfTheDay == 23)) ) {
            return true;
        } else{
            return false;
        }

    }
}