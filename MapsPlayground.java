import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class MapsPlayground {
    public static void main(String[] args) {

        Map<Integer, String> sectorMap = new HashMap<>();

        sectorMap.put(10, "Healthcare"); //Adding values to a Map
        sectorMap.put(11, "Technology");
        sectorMap.put(12, "Real Estate");

        System.out.println("Size of the map is "+sectorMap.size());

        System.out.println("Value with key 11 is "+sectorMap.get(11));

        sectorMap.put(13, "Energy");
        sectorMap.put(10, "Mafia");// Duplicate key is not allowed, previous entry in the map with the same key is updated

        sectorMap.put(82, "Energy");//Duplicate values are allowed

        sectorMap.remove(82);

        System.out.println(sectorMap);

        //compute-ifAbsent and compute-ifPresent examples (*****Both these instance methods modify the underlying Map*****)

        //if the key is absent in the map, then calculate a value using the input Function and add this entry(key,value) back into the map
        //if the key is present in the map, just return the value for that entry, and the map remains unchanged
        String newValue = sectorMap.computeIfAbsent(11, (key) -> "Whatever" + key);
        System.out.println("New Calculated Value is "+newValue);

        //if the key is absent, a null value is returned and the map is left untouched
        //if the key is present, the BiFunction is used to calculate a new value and updated the corresponding entry in the map
        String newPresentValue = sectorMap.computeIfPresent(63, (sectorID, sectorName) -> {
            return sectorID + sectorName;
        });

        List<String> tickersList = List.of("NVDA", "GOOGL", "MSFT", "AAPL", "AMD", "AMD", "INTL", "GOOGL", "AAPL", "AMD");

        //Count the number of times each stock has been repeated - Old style
        Map<String, Integer> finalOutputMap = new HashMap<>();
        tickersList.forEach(eachTicker -> {
            Integer count = finalOutputMap.get(eachTicker);
            if(count==null){
                count = 0;
            }
            count = count+1;
            finalOutputMap.put(eachTicker, count);
        });
        System.out.println(finalOutputMap);

        //Count the number of times each stock has been repeated - The cool way
        Map<String, Integer> anotherFinalOutputMap = new HashMap<>();
        tickersList.forEach((eachTicker) -> {
            Integer count = anotherFinalOutputMap.computeIfAbsent(eachTicker, (key) -> 0)+1;
            anotherFinalOutputMap.put(eachTicker, count);
        });
        System.out.println(anotherFinalOutputMap);

//        generateMapUsingRealObjects();

    }

    private static void generateMapUsingRealObjects() {
        Map<String,Stock> stocksMap = new HashMap<>();
        stocksMap.put("AAPL", new Stock("AAPL", "Apple Inc."));
        stocksMap.put("MSFT", new Stock("MSFT", "Microslop"));
        stocksMap.put("NVDA", new Stock("NVDA", "Nvidia Inc."));
        stocksMap.put("AMD", new Stock("AMD", "Advanced Micro Devices"));

        System.out.println(stocksMap);

        System.out.println("Is Microsoft present in the map? "+stocksMap.containsKey("MSFT"));
        System.out.println("Is a stock with name Microsoft present in the value of the map? "
                +stocksMap.containsValue(new Stock("MSFT", "Microslop")));
        System.out.println("----------------------------------------");

        //Iterate a map - Method 1
        Set<String> tickerKeySet = stocksMap.keySet();
        tickerKeySet.forEach(ticker -> System.out.println("Key: "+ticker+", value: "+stocksMap.get(ticker)));

        System.out.println("----------------------------------------");

        //Iterate a map - Method 2
        stocksMap.forEach((ticker, stock) -> {
            System.out.println("Using BC, Key :"+ticker+", Value: "+stock);
        });
    }
}
