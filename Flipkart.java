package Structural;

public class Flipkart {
    PaymentGateway paymentGateway;


    public Flipkart(PaymentGateway paymentGateway){
        this.paymentGateway=paymentGateway;
    }

    public void makePaymentViaCC(String cardNumber,int cvv, int expMonth,int expYear){
        Long transctionID=paymentGateway.payViaCreditCard(cardNumber,
                cvv, expMonth, expYear);


        while(!paymentGateway.getStatus(transctionID)
                .equals(PaymentStatus.SUCCESS)){
            System.out.println("Waiting");
        }

    }


}
