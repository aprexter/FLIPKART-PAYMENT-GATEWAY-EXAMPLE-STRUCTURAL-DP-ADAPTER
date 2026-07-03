package Structural;

import Structural.payumoney.PayUMoneyGateWay;
import Structural.payumoney.PayUPaymentStatus;
//adapter for pay u money
public class PayUMoneyAdapter implements PaymentGateway {
    private PayUMoneyGateWay payUMoneyGateWay=new PayUMoneyGateWay();

    //from here flipkart codebase interact with the razorpay
    @Override
    public Long payViaCreditCard(String cardNum, int cvv, int expMonth, int expYear) {
        Long cardNumLong=Long.parseLong(cardNum);
        Long cvvLong=Long.parseLong(String.valueOf(cvv));
        String expiry =String.valueOf(expMonth)+String.valueOf(expYear);

        Long expiryLong=Long.parseLong(expiry);
        String answwer=payUMoneyGateWay.makeCCPayment(cardNumLong,cvvLong,expiryLong);


        return Long.parseLong(answwer);
    }
    //to hceck for the succes for the payment
    @Override
    public PaymentStatus getStatus(Long id) {

        if(payUMoneyGateWay.checkPaymentStatus(String.valueOf(id)).equals(PayUPaymentStatus.FAILURE)){
            return PaymentStatus.FAILED;

        }
        return PaymentStatus.SUCCESS;
    }
}
