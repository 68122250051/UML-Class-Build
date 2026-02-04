public class Department {
    private int departmentId;
    private String departmentName;

    public Department(int departmentId, String departmentName) {
        this.departmentId = departmentId;
        this.departmentName = departmentName;
    }

    public void insertDepartment() {
        System.out.println("Insert department");
    }

    public void updateDepartment() {
        System.out.println("Update department");
    }

    public void deleteDepartment() {
        System.out.println("Delete department");
    }
}
