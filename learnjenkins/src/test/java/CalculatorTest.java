
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.example.Calculator;
// moving test work from main source tree to test source tree worked because Maven separates main application code from test code and gives each its own classpath based on dependency <scope> in pom.xml.
// In pom.xml, junit-jupiter has <scope>test</scope>, which tells Maven and the Java tooling to include JUnit only when compiling and running test sources (src/test/java), not production code (src/main/java).
// please provide a different name for test file expect just test because it is a default annotation in java to speify test
@DisplayName("Test class")
public class CalculatorTest {

 private Calculator calculator;
 @BeforeEach 
 void setUp(){
    calculator = new Calculator();
 }

 @Test 
 @DisplayName("Adds two positive numbers")
 public void addTwoPositiveNumbers(){
    assertEquals(5,calculator.add(2,3));
 }

     
    

}
