package methods.level3;

public class ZaraEmployeeBonus {
    public static double[][] generateSalaryAndService(int count) {
        double[][] data = new double[count][2];
        for (int i = 0; i < count; i++) {
            data[i][0] = (int) (Math.random() * 90000) + 10000;
            data[i][1] = (int) (Math.random() * 10) + 1;
        }
        return data;
    }

    public static double[][] calculateNewSalaryAndBonus(double[][] oldData) {
        double[][] newData = new double[oldData.length][2];
        for (int i = 0; i < oldData.length; i++) {
            double salary = oldData[i][0];
            double years = oldData[i][1];
            double bonusRate = (years > 5) ? 0.05 : 0.02;
            double bonus = salary * bonusRate;
            newData[i][0] = salary + bonus;
            newData[i][1] = bonus;
        }
        return newData;
    }

    public static void displaySummary(double[][] oldData, double[][] newData) {
        double totalOldSalary = 0.0;
        double totalNewSalary = 0.0;
        double totalBonus = 0.0;

        System.out.println("Emp\tOld Salary\tYears\tBonus\t\tNew Salary");
        for (int i = 0; i < oldData.length; i++) {
            totalOldSalary += oldData[i][0];
            totalBonus += newData[i][1];
            totalNewSalary += newData[i][0];
            System.out.printf("%d\t%.2f\t%.0f\t%.2f\t\t%.2f%n",
                    (i + 1), oldData[i][0], oldData[i][1], newData[i][1], newData[i][0]);
        }
        System.out.println("------------------------------------------------------------");
        System.out.printf("Total\t%.2f\t\t%.2f\t\t%.2f%n", totalOldSalary, totalBonus, totalNewSalary);
    }

    public static void main(String[] args) {
        double[][] oldData = generateSalaryAndService(10);
        double[][] newData = calculateNewSalaryAndBonus(oldData);
        displaySummary(oldData, newData);
    }
}