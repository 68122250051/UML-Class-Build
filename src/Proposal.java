import java.util.Date;

public class Proposal {
    private String proposalCode;
    private String title;
    private String text;
    private Date date;
    private StatusProposal status = StatusProposal.Waiting;
    private Applicant applicant;

    public Proposal(String proposalCode, String title, String text,
                    Date date, Applicant applicant) {
        this.proposalCode = proposalCode;
        this.title = title;
        this.text = text;
        this.date = date;
        this.applicant = applicant;
    }

    public void viewProposal() {
        System.out.println("View proposal");
    }

    public void viewStatus() {
        System.out.println("Status: " + status);
    }

    public void updateProposal() {
        System.out.println("Update proposal");
    }

    public void deleteProposal() {
        System.out.println("Delete proposal");
    }

    public void archiveProposal() {
        System.out.println("Archive proposal");
    }

    public void viewApplicant() {
        System.out.println("Applicant: " + applicant);
    }
}
