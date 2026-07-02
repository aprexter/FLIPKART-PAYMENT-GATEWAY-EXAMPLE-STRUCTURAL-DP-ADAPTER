package Structural;

import Structural.razorpay.RazorPayGateWay;
//this is the adapter to RAZORPAY  if let's say Flipkart decided to change the payment gateway from Razorpay to pay u money
//it doesn't have to change the whole Flipkart code base , just create new adapter for that  payment gateway and implement it to

// paymnet gateway to interface
public class RazorPayAdapter  implements PaymentGateway{

     private RazorPayGateWay razorPayGateWay =new RazorPayGateWay();

    @Override
    public Long payViaCreditCard(String cardNum, int cvv, int expMonth, int expYear) {
        String cvvString=String.valueOf(cvv);
        String expiry =String.valueOf(expMonth)+"/"+String.valueOf(expYear);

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
