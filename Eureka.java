import java.math.BigDecimal;
import java.math.BigInteger;

/**
 * First class written in Java that introduces primitive dataTypes and simple methods
 */
public class Eureka {
    public static void main(String[] args) {//Default method in Java
        System.out.println("Eureka !!!!");

        int i = 56; //Variable declaration and assignment of a value
        int j;//Variable declaration
        j = 45;//Value Assignment

        int k = i + j; //Statically typed or Type-safe language
        System.out.println("Value of i is " + i);
        System.out.println("Sum of i and j is " + (i + j));

        double d1 = 13.56; //Int, float, double, boolean are primitive data types
        double d2 = 14.98;
        System.out.println("Product of d1 and d2 is "+multipleDoubleValues(d1,d2));

        BigDecimal bdD1 = new BigDecimal("13.56");
        BigDecimal bdD2 = new BigDecimal("14.98");
        System.out.println("Product of d1 and d2 using BigDecimal is "+bdD1.multiply(bdD2));

//        float floatSum = sumFloatMethod();//Calling code taking the return value of sumFloatMethod and assigning it to floatSum variable
//        System.out.println("Sum of floats f1 and f2 is "+floatSum);
        float f1 = 53.25f;
        float f2 = 94.56f;
        double doublef1 = (double) f1; //Typecasting - converting values from one type to another
        double anotherDoublef1 = f1; //Implicit typecasting

        System.out.println("Sum of floats f1 and f2 is "+sumFloatMethod(f1,f2)); //Calling Code - Overloaded methods
        System.out.println("Sum of static floats f1 and f2 is "+sumFloatMethod()); //Calling Code - Overloaded methods

        boolean b1 = true;
//        b1=false;
        System.out.println("Value of b1 is "+b1);

        String x = "Eureka"; //String Literal
        String y = new String("Technologies");//Using new keyword
        System.out.println("Concatenation of both Strings x and y is "+x+" "+y);

        System.out.println("Concatenation of both strings using a method is "+concatStrings(x,y));

        char firstCharX = 'x';//Camel Case - first noun starts with lower case, subsequent nouns start with Upper case
        char secondChar = 'y';
        System.out.println("Concat of 2 chars firstCharX and secondChar is "+firstCharX+secondChar);

        playingWithObjects();

    }

    private static void playingWithObjects() {
        //Instantiated a reference variable called appleStock of the type Stock
        //Assigning appleStock reference variable to a new instance of Stock class
//        Stock appleStock = new Stock(); //Default constructor was called
//        appleStock.setTickerSymbol("AAPL");
//        appleStock.setTickerName("Apple Inc.");
//        appleStock.setSectorID(34);
//        appleStock.setSubSectorID(176);
        Stock.someJunkMethod("Value");
        System.out.println("Before creating a new object on Stock claas");
        Stock appleStock = new Stock("AAPL","Apple Inc.",35,176);
        BigInteger appleMarketCap = new BigInteger("3400000000000");
        appleStock.setMarketCap(appleMarketCap);
        appleStock.setCurrentRatio(3.83);
        System.out.println("Apple Stock values are "+appleStock.getTickerSymbol()+", ");

        Stock googleStock = new Stock("GOOG","Alphabet Inc",36,235);
        googleStock.setMarketCap(new BigInteger("2500000000000"));
        googleStock.setCurrentRatio(1.97);
        System.out.println("Google Stock Values are "+googleStock.getTickerSymbol()+",");

//        System.out.println("Output from someJunk static method is "+Stock.someJunkMethod("Hello"));

        double googleCurrentRatio = googleStock.getCurrentRatio();
        testPassByValueReference(googleStock, googleCurrentRatio);
        System.out.println("Value of googleCurrentRatio is "+googleCurrentRatio);
        System.out.println("Google Stock Values are "+googleStock.getTickerSymbol()+","+googleStock.getCurrentRatio());
        System.out.println("Google Stock is "+googleStock);
    }

    /**
     * Method that is used to demonstrate pass by reference and pass by value and the manifestation of changes in values
     * @param stock Pass by Reference, that changes the underlying object
     * @param currentRatio Pass by Value, that generates another local variable with the same primitive value
     */
    private static void testPassByValueReference(Stock stock, double currentRatio){
        //stock = new Stock();
        stock.setCurrentRatio(2.55);
        currentRatio = 6.5;
        System.out.println("Current ratio from method parameter is "+currentRatio);
    }

    /**
     * Method that returns the Product of 2 given double inputs
     * @param d1 First double input
     * @param d2 Second double input
     * @return Product of the inputs
     */
    private static double multipleDoubleValues(double d1, double d2) {
        return d1*d2;
    }

    //Method overloading
    private static float sumFloatMethod(float f1, float f2) {
        return f1+f2;
    }

    /**
     * This method returns the sum of 2 float numbers - JavaDoc
     * @return float Sum of given float input
     */
    private static float sumFloatMethod() {
        float f1 = 45.34f;
        float f2 = 65.23f;
        return f1+f2;
    }

    private static String concatStrings(String s1, String s2){
        return s1+" "+s2;
    }

}