package ec.edu.cemlad.learning.strategies;

public class CashPaymentStrategy implements IPaymentStrategy {
    @Override
    public String pay() {
        return "Has pagado en efectivo";
    }
}
