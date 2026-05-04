package se.kth.iv1350.repairbike.service;

import se.kth.iv1350.repairbike.integration.*;
import se.kth.iv1350.repairbike.model.*;

public class RepairService {

    private CustomerRegistry custReg = new CustomerRegistry();
    private RepairOrderRegistry orderReg = new RepairOrderRegistry();

    private RepairOrder currentOrder;
    private Customer currentCustomer;

    public Customer findCustomer(String phone) {
        currentCustomer = custReg.findCustomer(phone);
        return currentCustomer;
    }

    public void createRepairOrder(String desc) {
        if (currentCustomer == null) return;

        currentOrder = new RepairOrder(desc, currentCustomer);
        orderReg.addOrder(currentOrder);
    }

    public void addDiagnostic(String text) {
        if (currentOrder != null) {
            currentOrder.addDiagnostic(new DiagnosticReport(text));
        }
    }

    public void addRepairTask(String desc, int cost) {
        if (currentOrder != null) {
            currentOrder.addRepairTask(new RepairTask(desc, cost));
        }
    }

    public void acceptRepairOrder() {
        if (currentOrder != null) {
            currentOrder.accept();
        }
    }

    public String getRepairOrderInfo() {
        if (currentOrder == null) return "Ingen order finns";
        return currentOrder.toString();
    }
}