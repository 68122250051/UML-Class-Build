public class Applicant {
    private int applicantId;
    private String name;
    private String job;
    private String address;
    private Gender gender;
    private char tel;

    public Applicant(int applicantId, String name, String job,
                     String address, Gender gender, char tel) {
        this.applicantId = applicantId;
        this.name = name;
        this.job = job;
        this.address = address;
        this.gender = gender;
        this.tel = tel;
    }

    public void insertApplicant() {
        System.out.println("Insert applicant");
    }

    public void updateApplicant() {
        System.out.println("Update applicant");
    }

    public void deleteApplicant() {
        System.out.println("Delete applicant");
    }
}
