package pckg;

import java.time.LocalDate;

public class Project {
    private Integer id;
    private String name;
    private String customer;
    private int programmersCount;
    private LocalDate startDate;
    private LocalDate endDate;
    private Double totalCost;

    public Project() {}

    public Integer getId() { return id; }
    public String getName() { return name; }
    public String getCustomer() { return customer; }
    public int getProgrammersCount() { return programmersCount; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public Double getTotalCost() { return totalCost; }


    public void setId(Integer id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setCustomer(String customer) { this.customer = customer; }
    public void setProgrammersCount(int programmersCount) { this.programmersCount = programmersCount; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public void setTotalCost(Double totalCost) { this.totalCost = totalCost; }
}