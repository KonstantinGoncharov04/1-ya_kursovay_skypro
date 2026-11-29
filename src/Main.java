public class Main {
    public static void main(String[] args) {
        EmployeeBook book = new EmployeeBook();

        // === Проверка на пустом массиве ===
        System.out.println("=== Пустой массив ===");
        book.getAllEmployees();
        System.out.println("Средняя зарплата: " + book.averageSalary());
        book.calculateTaxes("PROPORTIONAL");
        book.indexSalaries(1, 10);
        book.findFirstByDepartmentAndSalaryGreater(1, 100);
        book.findFirstNWithSalaryLess(200, 3);
        System.out.println("Содержит сотрудника с зарплатой 100: " +
                book.containsEmployee(new Employee("Тест", 1, 100)));
        System.out.println("Сотрудник по id=1: " + book.getEmployeeById(1));

        // === Добавление 11 сотрудников ===
        System.out.println("\n=== Добавление сотрудников ===");
        for (int i = 1; i <= 11; i++) {
            Employee emp = new Employee("Сотрудник " + i, (i % 5) + 1, 50 + i * 10);
            boolean added = book.addEmployee(emp);
            System.out.println("Добавление сотрудника " + i +
                    " (id=" + emp.getId() + "): " + added);
        }

        // === Проверка после добавления ===
        System.out.println("\n=== После добавления ===");
        book.getAllEmployees();
        System.out.println("Средняя зарплата: " + book.averageSalary());
        book.calculateTaxes("PROPORTIONAL");
        book.calculateTaxes("PROGRESSIVE");
        book.indexSalaries(1, 10);
        book.findFirstByDepartmentAndSalaryGreater(1, 100);
        book.findFirstNWithSalaryLess(200, 3);
        System.out.println("Содержит сотрудника с зарплатой 100: " +
                book.containsEmployee(new Employee("Тест", 1, 100)));
        System.out.println("Сотрудник по id=1: " + book.getEmployeeById(1));
        System.out.println("Сотрудник по id=100: " + book.getEmployeeById(100));
    }
}