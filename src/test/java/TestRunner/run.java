package TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions

        (features = "src/main/resources/Features",
                glue = "example.StepDefs",
                tags = "",
                plugin = {"pretty",
                        "html:reports/report.html"
        }

        )

public class run extends AbstractTestNGCucumberTests {
}
