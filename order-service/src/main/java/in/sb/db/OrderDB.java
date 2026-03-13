package in.sb.db;

import in.sb.model.Order;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class OrderDB {

    public static Map<Integer, Order> db = new ConcurrentHashMap<>();

}
