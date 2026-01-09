import com.sun.security.jgss.GSSUtil;

public class StringsPlayground {
    public static void main(String[] args) {

        String s1 = "Eureka"; //String literal definition and strings go into Literal Pool
        String s2 = new String("Tech");//Using the new keyword

        String s3 = "Eureka";

        String s4 = new String("Eureka");

        String concatString = s1+s2;

        String anotherConcatString = s1.concat(s2);

        System.out.println("Concatenate 2 strings s1 and s2 "+concatString);
        System.out.println("Another contatenation of strings s1 and s2 "+anotherConcatString);

        System.out.println("Length of String s4 is "+s4.length());

        System.out.println("Uppercase of anotherConcatString is "+anotherConcatString.toUpperCase());
        System.out.println("Value of anotherConcatString after uppercase is "+anotherConcatString); // String immutability

        System.out.println("Character at position 3 of "+anotherConcatString+" is "+anotherConcatString.charAt(2)); //Index is counted from 0, Inclusive index

        //Substrings
        System.out.println("Substring variation 1 for "+anotherConcatString+" is "+anotherConcatString.substring(2)); //Inclusive beginIndex
        System.out.println("Substring variation 2 for "+anotherConcatString+" is "+anotherConcatString.substring(2,6)); //endIndex is exclusive

        System.out.println("Does the string "+anotherConcatString+" contains eka ? "+anotherConcatString.contains("eka"));
        System.out.println("Does the string "+anotherConcatString+" contains xyz ? "+anotherConcatString.contains("xyz"));

        System.out.println("Position of string eka in "+anotherConcatString+" is "+anotherConcatString.indexOf("eka"));

        System.out.println("Comparing 2 strings "+anotherConcatString+", "+concatString+" is "+anotherConcatString.compareTo(concatString));

        System.out.println("Does the string "+anotherConcatString+" starts with Eur? "+anotherConcatString.startsWith("Eur"));

        //String split, where comma(,) is the delimiter
        String tickerSymbols = "AAPL|GOOGL|AMD|NVDA|UNH|V";
        String[] tickerArray = tickerSymbols.split("\\|"); //'\\' is escape character that lets | to be interpreted as data
        for (String eachTicker : tickerArray) {
            System.out.println("Ticker : "+eachTicker);
        }


    }
}
