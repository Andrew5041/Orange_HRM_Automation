import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.orange_hrm.models.EmployeePIM;
import org.orange_hrm.pages.DashboardPage;
import org.orange_hrm.pages.PIMPage;

import java.util.List;
import java.util.Map;

public class MapPIMUserTest extends BaseTest {

    private DashboardPage dashboardPage;

    private PIMPage pimPage;

    @BeforeEach
    public void setUp() {
        dashboardPage = new DashboardPage();
        pimPage = new PIMPage();
    }

    @Test
    public void shouldGroupEmployeesByJobTitleCorrectly() {

        String expectedJobTitle = "QA Engineer";
        String employeeId = "0042";
        int expectedNumberOfEmployeesWithJobTitle = 1;

        dashboardPage.goToPIMPage();

        Map<String, List<EmployeePIM>> actualPIMEmployeesMap = pimPage.getEmployeesByJobTitle();

        Assertions.assertAll(
                () -> Assertions.assertTrue(actualPIMEmployeesMap.containsKey(expectedJobTitle)),
                () -> Assertions.assertEquals(expectedNumberOfEmployeesWithJobTitle, actualPIMEmployeesMap.get(expectedJobTitle).size()),
                () -> Assertions.assertEquals(expectedJobTitle, actualPIMEmployeesMap.entrySet().stream()
                                .filter(entry -> entry.getValue().stream().anyMatch(e -> e.employeeID().equals(employeeId)))
                                .map(entry -> entry.getKey())
                                .findFirst()
                                .orElse("Not found"),
                        "Employee with ID " + employeeId + " should have job title " + expectedJobTitle),
                () -> Assertions.assertEquals(pimPage.getNumberOfFoundRecords(), actualPIMEmployeesMap.values().stream()
                        .flatMap(entry -> entry.stream())
                        .map(entry -> entry.employeeID())
                        .count())
        );
    }
}
