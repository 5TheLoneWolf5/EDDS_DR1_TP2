import net.jqwik.api.*;
import org.example.Exercicio_3_PaymentProcessor;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class Exercicio_3_OrderService {
    @InjectMocks
    org.example.Exercicio_3_OrderService orderService;

    @Mock
    Exercicio_3_PaymentProcessor paymentProcessor;

    @Test
    void pagamentoAprovadoDeveSerTrue() {
        double quantidade = 300.00;
        Mockito.when(paymentProcessor.processPayment(quantidade)).thenReturn(true);
        Assertions.assertTrue(orderService.processOrder(quantidade));
    }

    @Test
    void pagamentoRecusadoDeveSerFalse() {
        double quantidade = 0.0;
        Mockito.when(paymentProcessor.processPayment(quantidade)).thenReturn(false);
        Assertions.assertFalse(orderService.processOrder(quantidade));
    }

}