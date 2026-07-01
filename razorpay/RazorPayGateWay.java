package Structural.razorpay;

public class RazorPayGateWay {
     public String payByCreditCard(String creditCard,String cvv,String expiry){
        System.out.println("payment already done by RazorPay");
        return "4819284-1084142491";
    }
   public boolean checkPaymentStatus(String id){
        return  false;
    }


}
