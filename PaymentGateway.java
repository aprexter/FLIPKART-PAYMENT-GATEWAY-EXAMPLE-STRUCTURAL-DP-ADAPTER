package Structural;

public interface PaymentGateway {
    Long payViaCreditCard(String cardNum,int cvv,int expMonth,int expYear);
    PaymentStatus getStatus(Long id);
}
