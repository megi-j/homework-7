package POJO;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Main {
    public static void main(String[] args) {
        //ობიექტის შექმნა

    }
        @Test
        public void testPojo(){
            RestAssured.useRelaxedHTTPSValidation();
            RestAssured.baseURI = "https://bookstore.toolsqa.com/Account/v1/";

            User user = new User("meg111", "Aa123123@@");
            Response response = RestAssured
                    .given()
                    .contentType("application/json")
                    .body(user)
                    .when()
                    .post("User")
                    .then()
                    .log().all()
                    .extract().response();

            Assert.assertEquals(response.getStatusCode(), 201, "Status code is not 201");
            Assert.assertTrue(response.getBody().asString().contains("userID"), "ResponseBody does not contain userId");



        }

}
