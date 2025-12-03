package ec.edu.cemlad.learning.factories;

import ec.edu.cemlad.learning.strategies.CardPaymentStrategy;
import ec.edu.cemlad.learning.strategies.CashPaymentStrategy;
import ec.edu.cemlad.learning.strategies.IPaymentStrategy;
import org.springframework.stereotype.Service;

@Service
public class PaymentFactory implements IPaymentFactory {
    @Override
    public IPaymentStrategy getPaymentMethod(String paymentMethod) {
        return switch (paymentMethod) {
            case "CARD" -> new CardPaymentStrategy();
            case "CASH" -> new CashPaymentStrategy();
            default -> throw new IllegalArgumentException("Invalid PaymentMethod");
        };
    }
}
