import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Employee> zamestnanci = Arrays.asList(
                new Employee("Zuzana", 1200),
                new Employee("Peter", 900),
                new Employee("Anna", 1500),
                new Employee("Jozef", 1100)
        );

        List<String> mena = EmployeeService.filtrovatMenaZamestnancov(zamestnanci);

        System.out.println("Zamestnanci s platom nad 1000€, zoradeni podla mena: ");
        mena.forEach(System.out::println);
    }
}