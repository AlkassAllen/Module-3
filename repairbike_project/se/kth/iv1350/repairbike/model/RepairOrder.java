package se.kth.iv1350.repairbike.model;

import java.util.ArrayList;
import java.util.List;

public class RepairOrder {

    private String description;
    private Customer customer;
    private List<RepairTask> tasks = new ArrayList<>();
    private DiagnosticReport report;

    private String state = "NEW";

    public RepairOrder(String desc, Customer cust) {
        this.description = desc;
        this.customer = cust;
    }

    public void addDiagnostic(DiagnosticReport rep) {
        this.report = rep;
    }

    public void addRepairTask(RepairTask task) {
        tasks.add(task);
    }

    public void accept() {
        state = "ACCEPTED";
    }

    public String getState() {
        return state;
    }

    public String toString() {
        return "Order: " + description + ", State: " + state;
    }
}