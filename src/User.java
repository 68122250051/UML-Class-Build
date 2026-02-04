public class User {
    private int userId;
    private Department department;
    private String username;
    private String password;
    private String name;
    private Gender gender;
    private String email;
    private RoleUser role;

    public User(int userId, Department department, String username,
                String password, String name, Gender gender,
                String email, RoleUser role) {
        this.userId = userId;
        this.department = department;
        this.username = username;
        this.password = password;
        this.name = name;
        this.gender = gender;
        this.email = email;
        this.role = role;
    }

    public boolean userLogin() {
        return username.equals("admin") && password.equals("1234");
    }

    public void addProposal() {
        System.out.println("Add proposal");
    }

    public void viewProposal() {
        System.out.println("View proposal");
    }

    public void confirmProposal() {
        System.out.println("Confirm proposal");
    }

    public void createReports() {
        System.out.println("Create report");
    }

    public void viewReports() {
        System.out.println("View reports");
    }

    public void updateDepartment() {
        System.out.println("Update department");
    }
}
