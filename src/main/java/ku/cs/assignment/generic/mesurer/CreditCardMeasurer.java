package ku.cs.assignment.generic.mesurer;

import ku.cs.assignment.generic.CreditCard;
import ku.cs.assignment.generic.Measurer;

public class CreditCardMeasurer implements Measurer<CreditCard> {
    @Override
    public double mesure(CreditCard creditCard) {
        return creditCard.getBalance();
    }
}
