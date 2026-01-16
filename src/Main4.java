import java.util.Scanner;

interface Employee {
    void getDetails(int empid, String ename);
}

interface Manager2 extends Employee {
    void getDeptDetails(int deptid, String deptname);
}

class Head implements Manager2 {
    int empid, deptid;
    String ename, deptname;

    public void getDetails(int empid, String ename) {
        this.empid = empid;
        this.ename = ename;
    }

    public void getDeptDetails(int deptid, String deptname) {
        this.deptid = deptid;
        this.deptname = deptname;
    }

    void display() {
        System.out.println("Employee id - " + empid);
        System.out.println("Employee name - " + ename);
        System.out.println("Department id - " + deptid);
        System.out.println("Department name - " + deptname);
    }
}

public class Main4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int empid = sc.nextInt();
        sc.nextLine(); // clear buffer
        String ename = sc.nextLine();
        int deptid = sc.nextInt();
        sc.nextLine(); // clear buffer
        String deptname = sc.nextLine();

        Head h = new Head();
        h.getDetails(empid, ename);
        h.getDeptDetails(deptid, deptname);
        h.display();
    }
}
