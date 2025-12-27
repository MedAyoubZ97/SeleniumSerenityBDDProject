package runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
    features = "src/test/resource/features/LoginPage.feature",
    glue = "com.example.definitions"
    		//tags="@ForgetPassword"
)
public class RunWebSuitTest {} 