package org.example;

public class Exercicio_3_OrderService {
    private Exercicio_3_PaymentProcessor paymentProcessor;
    public Exercicio_3_OrderService(Exercicio_3_PaymentProcessor paymentProcessor) {
        this.paymentProcessor = paymentProcessor;
    }

    public boolean processOrder(double amount) {
        if (paymentProcessor.processPayment(amount)) {
            System.out.println("Pedido confirmado.");
            return true;
        } else {
            System.out.println("Pagamento recusado.");
            return false;
        }
    }
}