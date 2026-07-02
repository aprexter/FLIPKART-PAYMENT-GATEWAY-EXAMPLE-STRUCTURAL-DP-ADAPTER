package Structural;
//Flipkart bisiness , like ecommerce
public class Flipkart {
    //you can use the multiple payment gateway using the list of payment here
    //implement every payment adaptor to PAYMENT GATEWAY TO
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
