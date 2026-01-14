package org.example;
import org.example.Exercicio_4_Customer;

public class Exercicio_4_CustomerService {
    public boolean registerCustomer(Exercicio_4_Customer customer) {
        if (customer.getAge() < 18 || customer.getAge() > 99) {
            return false;
        } else if (!customer.getEmail().matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
            return false;
        }
        return true;
    }


    public boolean updateCustomer(Exercicio_4_Customer customer, String newName, String newEmail,int newAge) {
        if (!customer.isActive()) {
            return false; // Cliente inativo não pode ser atualizado
        }
        customer.setName(newName);
        customer.setEmail(newEmail);
        customer.setAge(newAge);
        return true;
    }

    public boolean deleteCustomer(Exercicio_4_Customer customer) {
        if (!customer.isActive()) {
            return false; // Cliente inativo não pode ser excluído
        }
        return true;
    }
}