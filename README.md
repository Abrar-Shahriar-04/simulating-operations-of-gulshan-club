# Gulshan Club (CSE213) - Kitchen Manager and HR Manager

JavaFX + Maven project, organised like the reference `Public_Service_Commission` project.
Covers **User-5 Kitchen Manager** and **User-6 HR Manager** (8 goals each) from the CRA report.

## Run
Open the folder in IntelliJ IDEA (JDK 21+), let Maven load, then run `cse213.gulshan_club.GulshanClubApplication`
(or `Launcher`, or `mvn clean javafx:run`). Sample data is created in `data/` on the first run.

| Role | User ID | Password |
|------|---------|----------|
| Kitchen Manager | 7777 | Kitchen2026 |
| HR Manager | 8888 | HRManager2026 |

Sample staff IDs: 3001 - 3005.

## Structure
- `user_2411839` - abstract `User`, `KitchenManager`, `HRManager`
- `user_2411839_model` - StockItem, FoodItem, HygieneLog, GroceryRequest, DutyShift, KitchenOrder, MealRecord, Employee, AttendanceRecord, LeaveApplication, SalaryRecord (all `Serializable`)
- `user_2411839_controller` - LoginController, 2 dashboard controllers, 8 Kitchen + 8 HR page controllers
- `resources/user2411839` - `login-view.fxml`, `KitchenManager/*.fxml`, `HRManager/*.fxml`
- `util` - SceneSwitcher, BinaryFileUtil (from the reference), DataFiles, DataSeeder, StatusUtil
- `cse213.gulshan_club` - GulshanClubApplication, Launcher

Data is stored with `BinaryFileUtil` in `data/*.bin`; the payroll export writes a real text file `data/payroll_summary.txt`.
