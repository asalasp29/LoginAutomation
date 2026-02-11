package tests;

import loginproject.base.BaseTest;
import loginproject.pages.LoginPage;
import loginproject.pages.SignUpPage;
import loginproject.utils.ExcelUtils;
import loginproject.utils.UserColumnIndex;
import loginproject.utils.UserGenerator;
import org.testng.annotations.Test;

import java.util.List;

public class SignUpTest extends BaseTest {

    @Test
    public void signUpAndLogin() {
        SignUpPage signUp = new SignUpPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        UserGenerator userData = new UserGenerator();

        String username = userData.userDateFormatter();
        String password = "Password!";

        signUp.visitSignUpPage();
        signUp.openSignUpModal();
        signUp.sendUsername(username);
        signUp.sendPassword(password);
        signUp.clickSignUpButton();
        signUp.validateAndAcceptSignAlert("Sign up successful.");
        loginPage.successfulLoginFunctionality(username, password);
        loginPage.verifySuccessfulLogout();
    }

    @Test
    public void testUserExist() {
        SignUpPage signUp = new SignUpPage(driver);
        UserGenerator userData = new UserGenerator();
        String username = userData.userDateFormatter();
        String password = "Test123";

        signUp.signUser(username, password, "Sign up successful.");
        signUp.signUser(username, password, "This user already exist.");
    }

    @Test
    public void UserNameAndPasswordEmpty() {
        SignUpPage signPage = new SignUpPage(driver);
        signPage.signUser("", "", "Please fill out Username and Password.");
    }

    @Test
    public void UserNameEmpty() {
        SignUpPage signPage = new SignUpPage(driver);
        signPage.signUser("", "Test1234", "Please fill out Username and Password.");
    }

    @Test
    public void PasswordEmpty() {
        SignUpPage signPage = new SignUpPage(driver);
        UserGenerator userData = new UserGenerator();
        String username = userData.userDateFormatter();
        signPage.signUser(username, "", "Please fill out Username and Password.");
    }

    /*@Test
    public void massiveSign(){
        SignUpPage signUp = new SignUpPage(driver);
        UserGenerator userData = new UserGenerator();
        List<List<String>> data = ExcelUtils.getCSVData("/src/main/resources/dataFiles/UserData.csv", true);

       int maxUser = Math.min(data.size(),5); // Math.min function = compares two values and returns the smaller one.
        List<String> createdUsers = new ArrayList<>(); // Username ArrayList to save created users.


        for (int i = 0; i < maxUser; i++){
            List<String> userRow = data.get(i);
            String rawUsername = userRow.get(UserColumnIndex.username).trim();
            String password = userRow.get(UserColumnIndex.password).trim();
            System.out.println(rawUsername);

            if (rawUsername.isEmpty() || password.isEmpty()){
                signUp.signUser(rawUsername,password,"Please fill out Username and Password.");
                continue;
            }
            String username = rawUsername + userData.userCSVDate();
            System.out.println(username);
            boolean exists = false; // reset exists per iteration
            for (String row: createdUsers){
                if(row.equals(username)){
                    exists = true;
                    break;
                }
            }
            /*if(exists){
                signUp.signUser(username,password,"This user already exist.");
                continue;
            }
            signUp.signUser(username,password,"Sign up successful.");
            createdUsers.add(username);
            System.out.println(createdUsers);
        }
    }*/

    @Test
    public void massiveSign() {
        SignUpPage signUp = new SignUpPage(driver);
        UserGenerator userData = new UserGenerator();
        List<List<String>> data = ExcelUtils.getCSVData("/src/main/resources/dataFiles/UserData.csv", true);

        for (List<String> userRow : data) {
            String rawUsername = userRow.get(UserColumnIndex.username);
            String password = userRow.get(UserColumnIndex.password);
            String username = rawUsername + userData.userCSVDate();

            switch (userRow.get(UserColumnIndex.userType)) {
                case "new":
                    signUp.registerUser(username, password);
                    break;
                case "passwordEmpty":
                    signUp.passwordEmpty(rawUsername, password);
                    break;
                case "userEmpty":
                    signUp.userEmpty(rawUsername, password);
                    break;
                case "exist":
                    signUp.testUserExist(username, password);
                    break;
            }
        }
    }
}


