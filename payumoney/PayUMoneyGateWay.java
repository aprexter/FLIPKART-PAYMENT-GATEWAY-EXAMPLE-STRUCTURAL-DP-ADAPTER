package Structural.payumoney;
//this is also one of the payment gatewa i.e. PayU money
public class PayUMoneyGateWay {
    public String makeCCPayment(Long creditCard,Long cvv,Long expiry){
        System.out.println("payment already done by RazorPay");
        return "4819284-1084142491";
    }
    public PayUPaymentStatus checkPaymentStatus(String id){
        return  PayUPaymentStatus.FAILURE;
    }
}
