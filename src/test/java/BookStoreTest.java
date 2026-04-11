import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class BookStoreTest {
    @DataProvider(name="booksIsbn")
    public Object [][] createData(){
        return new Object[][]{
                {"9781449331818"},
                {"9781449337711"},
                {"9781449365035"},
                {"9781491904244"},
        };

    }
    @Test(dataProvider = "booksIsbn")
    public void getBookStore(String isbn){
        RestAssured.useRelaxedHTTPSValidation();
        RestAssured.baseURI = "https://bookstore.toolsqa.com/BookStore/v1/";
        Response response = RestAssured
                .given()
                .pathParam("isbn", isbn)
                .header("accept", "application/json")
                .when()
                .get("Book?ISBN={isbn}")
                .then()
                .extract().response();

        Assert.assertEquals(response.getStatusCode(), 200, "status code should be 200");

        String returnedIsbn = response.jsonPath().getString("isbn");
        Assert.assertEquals(returnedIsbn, isbn, "Returned ISBN does not match requested ISBN");


    }

}
