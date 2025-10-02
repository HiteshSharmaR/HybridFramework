package page.steps;

import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;

@CucumberOptions(
        features = "src/test/resources/Features",   // Path of feature files
        glue = {"page.steps"},                      // 👈 Must match the package name
        plugin = {"pretty",
                "html:target/cucumber-reports.html",
                "json:target/cucumber.json"},
        monochrome = true,
        dryRun = false,
        tags = "@Smoke"                             // Run scenarios with @Smoke tag
)
public class RunnerClass extends AbstractTestNGCucumberTests {
}