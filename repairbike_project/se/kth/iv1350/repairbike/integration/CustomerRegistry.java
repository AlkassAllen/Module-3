package se.kth.iv1350.repairbike.integration;

import se.kth.iv1350.repairbike.model.Customer;

public class CustomerRegistry {

    public Customer findCustomer(String phone) {
        if (phone.equals("0701234567")) {
            return new Customer("Ali", phone, "ali@email.com");
        }
        return null;
    }
}