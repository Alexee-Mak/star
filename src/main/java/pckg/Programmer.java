package pckg;

import java.time.LocalDate;
import java.time.DayOfWeek;

public class Programmer {

    private Integer id;
    private Integer projectId;
    private String lastName;
    private String firstName;
    private String middleName;
    private String prRole;
    private LocalDate startDate;
    private LocalDate endDate;
    private Double money;
    private boolean fullTime;
    private Double totalSalary = 0.0;
    private String projectName;

    public Programmer() {}


    public double calculateSalary() {
        if (startDate == null || endDate == null || money == null)
            return 0.0;
        int hoursPerDay = fullTime ? 8 : 4;
        int workDays = countWorkDays(startDate, endDate);
        return money * hoursPerDay * workDays * 1.77;
    }
    private int countWorkDays(LocalDate start, LocalDate end) {
        int count = 0;
        LocalDate date = start;
        while (!date.isAfter(end)) {
            DayOfWeek dow = date.getDayOfWeek();
            if (dow != DayOfWeek.SATURDAY && dow != DayOfWeek.SUNDAY)
                count++;
            date = date.plusDays(1);
        }
        return count;
    }


    public Integer getId() { return id; }
    public Integer getProjectId() { return projectId; }
    public String getLastName() { return lastName; }
    public String getFirstName() { return firstName; }
    public String getMiddleName() { return middleName; }
    public String getPrRole() { return prRole; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public Double getMoney() { return money; }
    public boolean isFullTime() { return fullTime; }
    public String getProjectName() { return projectName; }
    public Double getTotalSalary() { return calculateSalary(); }


    public void setId(Integer id) { this.id = id; }
    public void setProjectId(Integer projectId) { this.projectId = projectId; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setMiddleName(String middleName) { this.middleName = middleName; }
    public void setPrRole(String prRole) { this.prRole = prRole; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public void setMoney(Double money) { this.money = money; }
    public void setFullTime(boolean fullTime) { this.fullTime = fullTime; }
    public void setProjectName(String projectName) { this.projectName = projectName; }
}