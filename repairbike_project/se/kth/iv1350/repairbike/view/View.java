package se.kth.iv1350.repairbike.view;

import se.kth.iv1350.repairbike.controller.Controller;
import se.kth.iv1350.repairbike.model.Customer;

public class View {
    private Controller contr;

    public View(Controller contr) {
        this.contr = contr;
    }

    public void start() {
        System.out.println("Startar system...");

        String phone = "0701234567";

        Customer cust = contr.findCustomer(phone);

        if (cust == null) {
            System.out.println("Ingen kund hittades.");
            return;
        }

        System.out.println("Kund: " + cust.getName());

        contr.createRepairOrder("Motorn funkar inte");

        contr.submitDiagnostic("Batteriet trasigt", "Byt batteri", 1200);

        contr.acceptRepairOrder();

        String info = contr.getRepairOrderInfo();
        System.out.println(info);
    }
}