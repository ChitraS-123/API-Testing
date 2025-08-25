package files;

import org.testng.annotations.DataProvider;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

import java.io.IOException;

import java.nio.file.Files;

import java.nio.file.Paths;

import io.restassured.RestAssured;

import io.restassured.path.json.JsonPath;

import io.restassured.response.Response;

import files.ReUsableMethods;

import files.payload;


public class DynamicJson {

    @Test(dataProvider = "BooksData")
    public void addBook(String isbn, String aisle) {
        RestAssured.baseURI = "http://216.10.245.166";

        Response resp = given()
                .header("Content-Type", "application/json")
                .body(payload.Addbook(isbn, aisle))   // ✅ pass dynamic values
                .when()
                .post("/Library/Addbook.php")
                .then()
                .assertThat().statusCode(200)
                .extract().response();

        JsonPath js2 = ReUsableMethods.rawToJson(resp);
        String id = js2.get("ID");
        System.out.println("Book ID: " + id);
    }

    @DataProvider(name = "BooksData")
    public Object[][] getData() {
        // ✅ Make sure there are no hidden characters
        return new Object[][] {
                {"ojfwty","9363"},
                {"cwetee","4253"},
                {"okmfet","533"}
        };
    }
}






