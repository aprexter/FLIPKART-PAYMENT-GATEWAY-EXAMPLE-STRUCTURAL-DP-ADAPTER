package Structural;

import Structural.razorpay.RazorPayGateWay;

public class RazorPayAdapter  implements PaymentGateway{

     private RazorPayGateWay razorPayGateWay =new RazorPayGateWay();

    @Override
    public Long payViaCreditCard(String cardNum, int cvv, int expMonth, int expYear) {
        String cvvString=String.valueOf(cvv);
        String expiry =String.valueOf(expMonth)+String.valueOf(expYear);

        String answer=razorPayGateWay.payByCreditCard(cardNum,cvvString,expiry);



        return Long.parseLong(answer);
    }

    @Override
    public PaymentStatus getStatus(Long id) {
        boolean status= razorPayGateWay.checkPaymentStatus(String.valueOf(id));
        if(status){
            return PaymentStatus.SUCCESS;
        }
        return PaymentStatus.FAILED;
    }
}
