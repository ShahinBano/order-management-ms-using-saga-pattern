package in.sb.controller;

import in.sb.db.OrderDB;
import in.sb.kafka.OrderProducer;
import in.sb.model.Order;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/order")
public class OrderController {

    private final OrderProducer producer;

    public OrderController(OrderProducer producer) {
        this.producer = producer;
    }

    @PostMapping
    public String create(){
        Order order = new Order(1,"mobile",1,"CREATED");

        OrderDB.db.put(1,order);

        producer.sendOrderEvent();

        return "Order Created";
    }
}
