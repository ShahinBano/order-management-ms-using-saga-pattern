package in.sb.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class InventoryProducer {

    private final KafkaTemplate<String, String> kafka;

    public InventoryProducer(KafkaTemplate<String, String> kafka) {
        this.kafka = kafka;
    }

    public void sendSuccess(){
        kafka.send("inventory-topic", "INV_SUCCESS");
    }

    public void sendFail(){
        kafka.send("inventory-topic", "INV_FAIL");
    }

    public void sendRollback(){
        kafka.send("rollback-topic","ROLLBACK");
    }
}
