package in.sb.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class PaymentProducer {
    private final KafkaTemplate<String, String> kafka;

    public PaymentProducer(KafkaTemplate<String, String> kafka) {
        this.kafka = kafka;
    }

    public void success(){
        kafka.send("payment-topic", "PAY_SUCCESS");
    }

    public void fail() {
        kafka.send("payment-topic", "PAY_FAIL");
        kafka.send("rollback-topic", "ROLLBACK");
    }
}
