import java.math.BigDecimal;
import java.util.function.*;

public class FunctionalProgrammingPlayGround {
    public static void main(String[] args) {

        //Example of a UnaryOperator
        UnaryOperator<String> stringConcatUO = (str) -> str + str; //Lambda expression
//        UnaryOperator<String> stringConcatUO_MR = String::concat;


//        UnaryOperator<String> stringConcatUO = (str) -> {
//            return str+str;
//        };
        System.out.println("Concat Strings using UO " + stringConcatUO.apply("Eureka"));
        System.out.println("Method call for UO is " + stringConcat("Eureka"));

        //Example of BinaryOperator
        System.out.println("Adding 2 Big Decimals " + addBD(new BigDecimal("100"), new BigDecimal("150")));
        BinaryOperator<BigDecimal> addBD_BO = (bd1, bd2) -> bd1.add(bd2); //Lambda Expression
        BinaryOperator<BigDecimal> addBD_BO_MR = BigDecimal::add; //Method Reference Expression

        System.out.println("Adding 2 Big Decimals using BO is " + addBD_BO_MR.apply(new BigDecimal(100), new BigDecimal("150")));

        //Example of Consumer
        someConsumingMethod(10);
        Consumer<Integer> someConsumer = (i) -> System.out.println("Using print inside Consumer FI , "+i);//Using Lambda expression
        Consumer<Integer> someOtherConsumer = System.out::println; //Method reference equivalent
        someOtherConsumer.accept(15);
        someConsumer.accept(10);

        //Example of Supplier
        System.out.println("Value generated from a SupplierMethod is "+someRandomSupplier());
        Supplier<Double> someRandomFISupplier = () -> Math.random(); //Lambda Expression
        Supplier<Double> someRandomFIMRSupplier = Math::random; //Method Reference
        System.out.println("Value generated from a FI Supplier is "+someRandomFIMRSupplier.get());

        //Example of a Predicate
        System.out.println("Is the String long enough : "+isStringLong("Eureka"));
        Predicate<String> isStringLongPD = (str) -> str.length()>10; //Lambda Expression
        System.out.println("Is the string long enough with Predicate? "+isStringLongPD.test("Eureka"));

        //Example of BiPredicate
        System.out.println("Some Junk Logic :"+someJunkLogicMethod("Eureka", new BigDecimal(100)));
        BiPredicate<String, BigDecimal> someJunkLogicBPD = (x, y) ->
                y.multiply(new BigDecimal(x.length())).compareTo(new BigDecimal("1000")) > 0; //Lambda Expression
        System.out.println("Some Junk Logic using BPD "+someJunkLogicBPD.test("Eureka", new BigDecimal("100")));

        //Example of Function
        System.out.println("Function logic something is "+someFunctionLogic(new BigDecimal(58)));
        Function<BigDecimal, String> someLogicFNC = bigDecimal -> "Whatever"+bigDecimal; //Lambda Expression
        System.out.println("Function Logic something using FNC FI is "+someLogicFNC.apply(new BigDecimal(58)));

        //Another example of Function
        System.out.println("Calculate String length mul "+strLenMul("Eureka"));
        Function<String, Integer> strLenMulFNC = (str) -> str.length()*10; //Lambda Expression
        System.out.println("String Length mul using Fnc is "+strLenMulFNC.apply("Eureka"));

        //Chaining multiple functions
        Function<String, Integer> firstOperation = String::length;
        System.out.println("Output after firstOperation is "+firstOperation.apply("Eureka"));
        Function<String, Integer> secondOperation = firstOperation.andThen(integer -> integer*10);//Chaining functions with Lambda Expression
        System.out.println("Output after second Operation : "+secondOperation.apply("Eureka"));

        //Example of BiFunction
        System.out.println("Some BiFunction method thats needs to be figured out "+someBiFunctMethod("Eureka", new BigDecimal(100)));
        BiFunction<String, BigDecimal, Integer> someBiFuncFI = (str, bd) -> { //Lambda Expression
            BigDecimal someValue = bd.multiply(new BigDecimal(str.length()));
            return Integer.parseInt(someValue.toPlainString());
        };
        System.out.println("Some BiFunct FI output is "+someBiFuncFI.apply("Eureka", new BigDecimal(100)));
    }

    //Method equivalent of BiFunction
    private static Integer someBiFunctMethod(String str, BigDecimal bd) {
        BigDecimal someValue = bd.multiply(new BigDecimal(str.length()));
        return Integer.parseInt(someValue.toPlainString());
    }

    //Another method equivalent of a Function
    private static Integer strLenMul(String str) {
        return str.length()*10;
    }

    //Method equivalent of a Function
    private static String someFunctionLogic(BigDecimal bigDecimal) {
        return "Whatever"+bigDecimal;
    }

    //Method equivalent of BiPredicate
    private static boolean someJunkLogicMethod(String str, BigDecimal bd) {
        return bd.multiply(new BigDecimal(str.length())).compareTo(new BigDecimal("1000")) > 0;
    }

    //Method equivalent of a Predicate
    private static boolean isStringLong(String str) {
        return str.length()>10;
    }

    //Method equivalent of a Supplier
    private static Double someRandomSupplier() {
        return Math.random();
    }

    //Method equivalent of Consumer
    private static void someConsumingMethod(Integer i) {
        System.out.println("In Consumer method, value is "+i);
    }

    //Method equivalent of UnaryOperator
    private static String stringConcat(String str) {
        return str + str;
    }

    //Method equivalent of BinaryOperator
    private static BigDecimal addBD(BigDecimal bd1, BigDecimal bd2) {
        return bd1.add(bd2);
    }
}
