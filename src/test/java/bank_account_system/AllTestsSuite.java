package bank_account_system;
import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({
        BankAccountTest.class,
        BankTest.class
})
public class AllTestsSuite {
}