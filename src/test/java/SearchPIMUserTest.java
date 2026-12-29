import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.orange_hrm.pages.DashboardPage;
import org.orange_hrm.pages.PIMPage;

public class SearchPIMUserTest extends BaseTest {

    private DashboardPage dashboardPage;

    private PIMPage pimPage;

    @BeforeEach
    public void setUp() {
        dashboardPage = new DashboardPage();
        pimPage = new PIMPage();
    }

    @Test
    public void userShouldBeFoundAcrossAllPages() {

        dashboardPage.goToPIMPage();

        Assertions.assertTrue(pimPage.findEmployeeAcrossAllPages("324").isPresent(), "User was not found on any page");
    }
}
