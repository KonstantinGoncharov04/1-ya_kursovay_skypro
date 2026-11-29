package homework;

public class EmployeeBook {
    private final Employee[] employees = new Employee[10];

    public void getAllEmployees() {
        System.out.println("Список всех сотрудников:");
        for (Employee e : employees) {
            if (e != null) {
                System.out.println(e);
            }
        }
    }

    public double averageSalary() {
        int count = 0;
        int sum = 0;
        for (Employee e : employees) {
            if (e == null) break;
            sum += e.getSalary();
            count++;
        }
        if (count == 0) return 0;
        return (double) sum / count;
    }

    public void calculateTaxes(String type) {
        System.out.println("Налоги (" + type + "):");
        for (Employee e : employees) {
            if (e == null) continue;
            double tax;
            switch (type) {
                case "PROPORTIONAL":
                    tax = e.getSalary() * 0.13;
                    break;
                case "PROGRESSIVE":
                    int salary = e.getSalary();
                    if (salary <= 150) {
                        tax = salary * 0.13;
                    } else if (salary <= 350) {
                        tax = salary * 0.17;
                    } else {
                        tax = salary * 0.21;
                    }
                    break;
                default:
                    System.out.println("Неизвестный тип налога: " + type);
                    return;
            }
            System.out.printf("Сотрудник %s (id=%d): налог = %.2f%n",
                    e.getFullName(), e.getId(), tax);
        }
    }

    public void indexSalaries(int department, int percent) {
        System.out.println("Индексация зарплат отдела " + department + " на " + percent + "%:");
        for (Employee e : employees) {
            if (e == null) continue;
            if (e.getDepartment() != department) continue;
            if (percent == 0) continue;
            int newSalary = e.getSalary() + e.getSalary() * percent / 100;
            e.setSalary(newSalary);
            System.out.println("Сотрудник " + e.getFullName() + " новая зарплата: " + e.getSalary());
        }
    }

    public void findFirstByDepartmentAndSalaryGreater(int department, int minSalary) {
        System.out.println("Поиск первого сотрудника отдела " + department +
                " с зарплатой больше " + minSalary + ":");
        for (int i = 0; i < employees.length; i++) {
            Employee e = employees[i];
            if (e == null) continue;
            if (e.getDepartment() == department && e.getSalary() > minSalary) {
                System.out.print("Порядковый номер: " + (i + 1) + ", ");
                e.printShortInfo();
                return;
            }
        }
        System.out.println("Сотрудник не найден");
    }

    @SuppressWarnings("ConditionalBreakInInfiniteLoop")
    public void findFirstNWithSalaryLess(int wage, int employeeNumber) {
        System.out.println("Первые " + employeeNumber +
                " сотрудников с зарплатой меньше " + wage + ":");
        int count = 0;
        int i = 0;
        while (true) {
            if (i >= employees.length || count >= employeeNumber) break;
            Employee e = employees[i];
            if (e != null && e.getSalary() < wage) {
                e.printShortInfo();
                count++;
            }
            i++;
        }
        if (count == 0) {
            System.out.println("Таких сотрудников нет");
        }
    }

    public boolean containsEmployee(Employee employee) {
        for (Employee e : employees) {
            if (e != null && e.equals(employee)) {
                return true;
            }
        }
        return false;
    }

    public boolean addEmployee(Employee employee) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                employees[i] = employee;
                return true;
            }
        }
        return false;
    }

    public Employee getEmployeeById(int id) {
        for (Employee e : employees) {
            if (e != null && e.getId() == id) {
                return e;
            }
        }
        return null;
    }
}