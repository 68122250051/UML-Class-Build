import java.util.Date;

public class Report {
    private int reportCode;
    private Date reportDate;

    public Report(int reportCode, Date reportDate) {
        this.reportCode = reportCode;
        this.reportDate = reportDate;
    }

    public void viewReports() {
        System.out.println("View reports");
    }

    public void createReports() {
        System.out.println("Create reports");
    }
}
