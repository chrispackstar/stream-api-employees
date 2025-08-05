import java.util.List;
import java.util.stream.Collectors;

public class EmployeeService {

    public static List<String> filtrovatMenaZamestnancov(List<Employee> zamestnanci) {
        return zamestnanci.stream()
                .filter(zam -> zam.getPlat() > 1000)
                .sorted((zam1, zam2) -> zam1.getMeno().compareToIgnoreCase(zam2.getMeno()))
                .map(Employee::getMeno)
                .collect(Collectors.toList());
    }
}