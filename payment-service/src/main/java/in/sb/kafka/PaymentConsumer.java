package in.sb.kafka;

import in.sb.service.PaymentService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class PaymentConsumer {

    private final PaymentService service;
    private final PaymentProducer producer;

    public PaymentConsumer(PaymentService service, PaymentProducer producer) {
        this.service = service;
        this.producer = producer;
    }

    @KafkaListener(topics = "inventory-topic", groupId = "payment-group")
    public void listen(String msg){
        if (msg.equals("INV_SUCCESS")){
            boolean paid = service.pay();
            if (paid){
                producer.success();
                System.out.println("Payment Success");
            }else {
                producer.fail();
                System.out.println("Payment failed");
            }
        }
    }
}
