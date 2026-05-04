package se.kth.iv1350.repairbike.controller;

import se.kth.iv1350.repairbike.model.Customer;
import se.kth.iv1350.repairbike.service.RepairService;

public class Controller {
    private RepairService service;

    public Controller() {
        service = new RepairService();
    }

    public Customer findCustomer(String phoneNr) {
        return service.findCustomer(phoneNr);
    }

    public void createRepairOrder(String desc) {
        service.createRepairOrder(desc);
    }

    public void submitDiagnostic(String report, String taskDesc, int cost) {
        service.addDiagnostic(report);
        service.addRepairTask(taskDesc, cost);
    }

    public void acceptRepairOrder() {
        service.acceptRepairOrder();
    }

    public String getRepairOrderInfo() {
        return service.getRepairOrderInfo();
    }
}