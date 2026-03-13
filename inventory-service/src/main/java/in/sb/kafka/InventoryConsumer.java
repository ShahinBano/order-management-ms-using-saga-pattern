package in.sb.kafka;

import in.sb.db.InventoryDB;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class InventoryConsumer {

    private final InventoryProducer producer;

    public InventoryConsumer(InventoryProducer producer) {
        this.producer = producer;
    }

    @KafkaListener(topics = "order-topic", groupId = "inventory-group")
    public void listenOrder(String msg){
        if(msg.equals("ORDER_CREATED")){
            int stock = InventoryDB.stock.get("mobile");
            if (stock>0){
                InventoryDB.stock.put("mobile",stock-1);
                producer.sendSuccess();
            }
            else {
                producer.sendFail();
            }
        }
    }

    @KafkaListener(topics = "rollback-topic", groupId = "inventory-group")
    public void rollback(String msg){
        if (msg.equals("ROLLBACK")){
            int stock = InventoryDB.stock.get("mobile");
            InventoryDB.stock.put("mobile", stock+1);
            System.out.println("Stock restored");
        }
    }
}
