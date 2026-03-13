package in.sb.service;

import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class PaymentService {

    public boolean pay(){
        return new Random().nextBoolean();
    }
}
