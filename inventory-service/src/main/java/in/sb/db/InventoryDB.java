package in.sb.db;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InventoryDB {

    public static Map<String, Integer> stock = new ConcurrentHashMap<>();

    static {
        stock.put("mobile",5);
        stock.put("laptop", 2);
    }
}
