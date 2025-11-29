package ec.edu.cemlad.learning.strategies;

public class CardPaymentStrategy implements IPaymentStrategy {
    @Override
    public String pay() {
        return "Has pagado con tarjeta";
    }
}
