public class WeightConverter {

    private static final double POUND_TO_KG = 0.45359237;

    public static void main(String[] args) {
        int lbs = 200;
        System.out.println("convertToKG ===> : " + convertToKG(lbs));
    }

    public static double convertToKG(double lbs){

        return lbs * POUND_TO_KG;

    }



}