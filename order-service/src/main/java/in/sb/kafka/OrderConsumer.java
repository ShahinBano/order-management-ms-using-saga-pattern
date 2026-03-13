package in.sb.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumer {

    @KafkaListener(topics = "payment-topic", groupId = "order-group")
    public void listen(String msg){
        if(msg.equals("PAY_SUCCESS")){
            System.out.println("Order Confirmed");
        }
        if (msg.equals("PAY_FAIL")){
            System.out.println("Order Cancelled");
        }
    }
}
