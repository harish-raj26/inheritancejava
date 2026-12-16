class Institution {
    String name;
    String location;

    Institution(String name, String location) {
        this.name = name;
        this.location = location;

        System.out.println("Institution object built");
    }

    @SuppressWarnings("removal")
    @Override
    protected void finalize() {
        System.out.println("Institution object cleaned up");
    }
}

class College extends Institution {
    String university;
    int departments;

    College(String name, String location,
            String university, int departments) {

        super(name, location);

        this.university = university;
        this.departments = departments;

        System.out.println("College object built");
    }

    @SuppressWarnings("removal")
    @Override
    protected void finalize() {
        System.out.println("College object cleaned up");
    }
}

class Department extends College {
    String deptName;
    String hod;

    Department(String name, String location,
               String university, int departments,
               String deptName, String hod) {

        super(name, location, university, departments);

        this.deptName = deptName;
        this.hod = hod;

        System.out.println("Department object built");
    }

    @SuppressWarnings("removal")
    @Override
    protected void finalize() {
        System.out.println("Department object cleaned up");
    }
}

public class inheritance6 {
    public static void main(String[] args) {

        // Creating Department object
        Department d1 = new Department(
            "ABC Institution",
            "Coimbatore",
            "Anna University",
            8,
            "Computer Science",
            "Dr. Kumar"
        );

        System.out.println("\n--- Department Details ---");
        System.out.println("Institution: " + d1.name);
        System.out.println("Location: " + d1.location);
        System.out.println("University: " + d1.university);
        System.out.println("Departments: " + d1.departments);
        System.out.println("Department: " + d1.deptName);
        System.out.println("HOD: " + d1.hod);

        // Remove reference and request garbage collection
        d1 = null;
        System.gc();
    }
}