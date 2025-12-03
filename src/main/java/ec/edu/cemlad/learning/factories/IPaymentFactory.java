package ec.edu.cemlad.learning.factories;

import ec.edu.cemlad.learning.strategies.IPaymentStrategy;

public interface IPaymentFactory {
    public IPaymentStrategy getPaymentMethod(String paymentMethod);
}
