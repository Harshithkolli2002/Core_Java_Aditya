import com.sun.security.jgss.GSSUtil;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

public class ListPlayground {
    public static void main(String[] args) {

        //One way of assignment
        //ArrayList<String>  myfirstArrayList = new ArrayList<String>();

        //Using interface polymorphism
        List<String> myFirstArrayList = new ArrayList<>();

        List<String> removeList = new ArrayList<>();
        removeList.add("INTL");
        removeList.add("NVDA");
        //Lists maintain insertion order
        myFirstArrayList.add("GOOGL");
        myFirstArrayList.add("AMD");
        myFirstArrayList.add("NVDA");
        myFirstArrayList.add("INTL");
        myFirstArrayList.add("AAPL");

        System.out.println("Size of the list is "+myFirstArrayList.size());
        System.out.println("Contents of the list is "+myFirstArrayList);

        System.out.println("Stock at Position 4 is "+myFirstArrayList.get(3)); //index is Inclusive
        myFirstArrayList.add(2,"INTL");
        myFirstArrayList.add("AMD");
        //Overloaded add method

        myFirstArrayList.remove("INTL");
        myFirstArrayList.removeAll(removeList);
        myFirstArrayList.remove(3);
        System.out.println(myFirstArrayList);

        System.out.println("Is my First List empty? "+myFirstArrayList.isEmpty());

        myFirstArrayList.addAll(removeList);
        System.out.println("First List after addition of another list is "+myFirstArrayList);

        System.out.println("Does my first List contain AMD stock in it ? "+myFirstArrayList.contains("AMD"));

        Collections.sort(myFirstArrayList); //Collections is a Util class
        System.out.println("My First List after the sort is "+myFirstArrayList);

        //List of our custom object Stock
        List<Stock> stocksList = new ArrayList<>();

        //Immutable stocks List
//        List<Stock> stocksList = List.of(
//                new Stock("AAPL", "Apple Inc."),
//                new Stock("AMD", "Advanced Micro Devices Inc."),
//                new Stock("AAPL", "Apple Inc.")
//        );

        stocksList.add(new Stock("AAPL","Apple Inc."));
        stocksList.add(new Stock("AMD", "Advanced Micro Devices Inc."));
        stocksList.add(new Stock("GOOGL", "Alphabet"));
        stocksList.add(new Stock("TSLA", "Tesla Inc."));
        stocksList.add(new Stock("AMEX", "American Express"));
        stocksList.add(new Stock("AMD","Advanced Micro Devices Inc.", 35, 147));

        System.out.println("Stocks List is "+stocksList);//toString overridden by ArrayList and Stock class

        System.out.println("Does AMD exist in StockList? "+stocksList.contains(new Stock("AMD","AdvancedMicro Devices Inc.")));

        System.out.println("Amd stock in the list is at position : "+stocksList.indexOf(new Stock("AMD","Advanced Micro Devices Inc.")));

//        List<Stock> reverseStocksList = stocksList.reversed(); //This generates a new list with reverse order
        Collections.reverse(stocksList); //This will change the original list order

        //System.out.println("reversedList is "+reverseStocksList);

        List<Stock> stocksSubList = stocksList.subList(1, 4);//startIndex is inclusive, endIndex is exclusive

        //Iteration of a list using fori loop
        for (int i = 0; i < stocksSubList.size(); i++) {
            System.out.println(stocksSubList.get(i));
        }
        System.out.println("-------------------------");
        //For-each loop on the list
        for (Stock eachStock : stocksList) {
            System.out.println(eachStock);
        }
        System.out.println("-------------------------");

        stocksList.forEach(stock -> { //Lambda Expression
            System.out.println("Print from forEach using Lambda function "+stock);
        });
        System.out.println("-------------------------");

        stocksList.forEach(System.out::println);//Using Method Reference


        //ALERT ----- DO NOT DO THIS
        List<Object> someJunkList = new ArrayList();
        someJunkList.add(new Stock("V", "Visa Inc"));
        someJunkList.add("Whatever");
        someJunkList.add(new BigDecimal("100.0"));

        //Wrapper class
        int i = 47;
        Integer obji = 47;//Implicit typecasting being done by Java from primitive int 47 to 47 being held in an object of type Integer

//        List<Integer> intList = new ArrayList<>();
//        intList.add(47);
//        intList.add(95);
//        intList.add(63);
//        intList.add(179);

        List<Integer> intList = List.of(47, 95, 63, 179); //Alternate way of generating a Immutable list using of static method in List interface

        //intList.add(35); Not possible on Immutable list created at Line 99
        int total = 0;
        for (Integer eachInt : intList) {
            total = total + eachInt;//Another implicit typecasting in reverse
        }
        System.out.println("Total of intList values is "+total);
        System.out.println("Does intList contains 63 "+intList.contains(63));

        List<Integer> integerList = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9);
        //My first stream
        List<String> streamStringList = integerList.stream()
                .filter(n -> n % 2 == 0) //filter Intermediate function - where clause
                .sorted(Comparator.comparing(Integer::intValue).reversed()) //Sorted Intermediate function - order by
                .map((x) -> "Test" + x) //Transformation function that changed the Stream type
                .limit(2) //Same as limit in SQL
                .collect(Collectors.toList());//Terminal function that collects the Stream to a List. Collectors is a util class

        System.out.println(streamStringList);
        System.out.println("Original intList is "+integerList);

        //Basic example of using reduce terminal function
        Optional<Integer> intSumOptional = integerList.stream()
                .reduce((a, b) -> a + b);
//        intSumOptional.ifPresent(x -> System.out.println(x) ); //lambda expression
        intSumOptional.ifPresent(System.out::println);

    }
}
