import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class LombokData {
    @BeforeClass
    public void setUp(){
        RestAssured.useRelaxedHTTPSValidation();
        RestAssured.baseURI = "https://bookstore.toolsqa.com/Account/v1/";
    }
    @Test
    public void testCreateUser(){
        CreateUserRequest newUser = new CreateUserRequest();
        newUser.setUserName("sandr711");
        newUser.setPassword("User123487@");

        Response response = RestAssured
                .given()
                .contentType("application/json")
                .body(newUser)
                .when()
                .post("User")
                .then()
                .log().all()
                .extract().response();

        Assert.assertEquals(response.getStatusCode(), 201, "Status code is not 201");
        Assert.assertTrue(response.getBody().asString().contains("userID"), "ResponseBody does not contain userId");

    }

    @Test
    public void testCreateUserWithInvalidPassword() {
        CreateUserRequest newUser = new CreateUserRequest();
        newUser.setUserName("sandr711");
        newUser.setPassword("wrongPassword");

        Response response = RestAssured
                .given()
                .contentType("application/json")
                .body(newUser)
                .when()
                .post("User")
                .then()
                .log().all()
                .extract().response();

        Assert.assertEquals(response.getStatusCode(), 400, "Status code is not 400");
        String message = response.jsonPath().getString("message");
        String expectedMessage = "Passwords must have at least one non alphanumeric character, one digit ('0'-'9'), one uppercase ('A'-'Z'), one lowercase ('a'-'z'), one special character and Password must be eight characters or longer.";
        Assert.assertEquals(message, expectedMessage, "Error message is incorrect");

    }
}
