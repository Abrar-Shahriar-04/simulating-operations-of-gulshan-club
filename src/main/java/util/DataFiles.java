package util;

import user_2411839_model.Employee;

import java.util.ArrayList;

/** File names used by the Kitchen Manager and HR Manager modules (all inside the data folder). */
public final class DataFiles {
    public static final String USERS = "data/users.bin";
    public static final String STOCK = "data/stock.bin";
    public static final String MENU = "data/menu.bin";
    public static final String HYGIENE = "data/hygiene.bin";
    public static final String GROCERY = "data/grocery.bin";
    public static final String DUTY = "data/duty_roster.bin";
    public static final String MEALS = "data/meals.bin";
    public static final String ORDERS = "data/orders.bin";
    public static final String EMPLOYEES = "data/employees.bin";
    public static final String ATTENDANCE = "data/attendance.bin";
    public static final String LEAVES = "data/leaves.bin";
    public static final String SALARY = "data/salary.bin";
    public static final String PAYROLL_SUMMARY = "data/payroll_summary.txt";

    private DataFiles() {
    }

    /** Looks for a staff member in the employee file. Returns null if the id does not exist. */
    public static Employee findEmployee(int staffId) {
        ArrayList<Employee> employees = BinaryFileUtil.readList(EMPLOYEES);
        for (Employee e : employees) {
            if (e.getStaffId() == staffId) {
                return e;
            }
        }
        return null;
    }
}
