package in.sb.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderProducer {

    private final KafkaTemplate<String, String> kafka;

    public OrderProducer(KafkaTemplate<String, String> kafka) {
        this.kafka = kafka;
    }

    public void sendOrderEvent(){

        kafka.send("order-topic", "ORDER_CREATED");
    }

}
