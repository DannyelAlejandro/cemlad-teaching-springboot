package ec.edu.cemlad.learning.factories;

import ec.edu.cemlad.learning.services.CartService;
import ec.edu.cemlad.learning.strategies.CardPaymentStrategy;
import ec.edu.cemlad.learning.strategies.CashPaymentStrategy;
import ec.edu.cemlad.learning.strategies.IPaymentStrategy;
import org.springframework.stereotype.Service;

@Service
public class PaymentFactory implements IPaymentFactory {
    @Override
    public IPaymentStrategy getPaymentMethod(String paymentMethod) {
        return switch (paymentMethod) {
            case CartService.CARD_METHOD -> new CardPaymentStrategy();
            case CartService.CASH_METHOD -> new CashPaymentStrategy();
            default -> throw new IllegalArgumentException("Invalid PaymentMethod");
        };
    }
}
