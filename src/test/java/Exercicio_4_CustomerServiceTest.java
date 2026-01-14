import net.jqwik.api.*;
import org.example.Exercicio_4_Customer;
import org.example.Exercicio_4_CustomerService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Exercicio_4_CustomerServiceTest {

    Exercicio_4_Customer customer;
    Exercicio_4_CustomerService customerService = new Exercicio_4_CustomerService();

    @Test
    void registrarClienteIgualOuAcimaDe18TemIdadeValida() {
        customer = new Exercicio_4_Customer(1, "Adam", "adam@gmail.com", 18, true);
        Assertions.assertTrue(customerService.registerCustomer(customer));
    }

    @Test
    void registrarClienteIgualOuAbaixoDe99TemIdadeValida() {
        customer = new Exercicio_4_Customer(1, "Adam", "adam@gmail.com", 99, true);
        Assertions.assertTrue(customerService.registerCustomer(customer));
    }

    @Test
    void registrarClienteIgualOuAbaixoDe17TemIdadeInvalida() {
        customer = new Exercicio_4_Customer(5, "Sophie", "sophie@gmail.com", 17, true);
        Assertions.assertFalse(customerService.registerCustomer(customer));
    }

    @Test
    void registrarClienteIgualOuAcimaDe100TemIdadeInvalida() {
        customer = new Exercicio_4_Customer(5, "Sophie", "sophie@gmail.com", 100, true);
        Assertions.assertFalse(customerService.registerCustomer(customer));
    }

    @Test
    void atualizarClienteAtivoDeveSerTrue() {
        customer = new Exercicio_4_Customer(1, "Adam", "adam@gmail.com", 25, true);
        Assertions.assertTrue(customerService.updateCustomer(customer, "Sophie", "sophie@gmail.com", 25));
    }

    @Test
    void atualizarClienteInativoDeveSerFalse() {
        customer = new Exercicio_4_Customer(1, "Adam", "adam@gmail.com", 25, false);
        Assertions.assertFalse(customerService.updateCustomer(customer, "Sophie", "sophie@gmail.com", 25));
    }

    @Test
    void deletarClienteAtivoDeveSerTrue() {
        customer = new Exercicio_4_Customer(1, "Adam", "adam@gmail.com", 25, true);
        Assertions.assertTrue(customerService.deleteCustomer(customer));
    }

    @Test
    void deletarClienteInativoDeveSerFalse() {
        customer = new Exercicio_4_Customer(1, "Adam", "adam@gmail.com", 25, false);
        Assertions.assertFalse(customerService.deleteCustomer(customer));
    }

    @Test
    void cadastrarClienteCompletoComSucesso() {
        customer = new Exercicio_4_Customer(10, "Peter", "peter@gmail.com", 35, true);
        Assertions.assertTrue(customerService.registerCustomer(customer));
    }

    @Test
    void registrarClienteComEmailValidoDeveRetornarTrue() {
        customer = new Exercicio_4_Customer(10, "Sam", "sam@outlook.com", 20, false);
        Assertions.assertTrue(customerService.registerCustomer(customer));
    }

    @Test
    void registrarClienteComEmailSemArrobaDeveRetornarFalse() {
        customer = new Exercicio_4_Customer(13, "Joseph", "joseph123gmail.com", 42, true);
        Assertions.assertFalse(customerService.registerCustomer(customer));
    }

    @Test
    void registrarClienteComEmailSemDominioDeveRetornarFalse() {
        customer = new Exercicio_4_Customer(15, "John", "john@.com", 50, true);
        Assertions.assertFalse(customerService.registerCustomer(customer));
    }

}