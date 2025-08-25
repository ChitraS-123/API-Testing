package files;



import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

import java.io.File;

public class BugTest {
    public static void main(String[] args) {
        RestAssured.baseURI = "https://chitra-team.atlassian.net/";

        // Create issue
        String createIssueResponse = given()
                .header("Content-Type", "application/json")
                .header("Authorization",
                		"Basic c2Fob280Y2hpdHJhQGdtYWlsLmNvbTpBVEFUVDN4RmZHRjA1Y0NnN3RaZXR4QXVSMWQ5ZE1VOWFKSEw3aUlhRmUwQWNuNFZDcVpfN3BLRGp0aTMxUkhwbVFuQ25SelBRRXUwZTJLSzE5Mkh2ZVBNSkZrdXNuaHl0Nmg2QVp3bjVRTEE5X3FtTjA1UEx2T2FUajU1QWtReGJRUGMwaW1fYktkeTdxLTJjVXFWMGp1Q3hYT3N2RU0wdHI2eHNFUVFSRklRTWZZRGZsUlo2bTQ9NDkwNTdGREQ=>")
                .body("{\n" +
                        "    \"fields\": {\n" +
                        "       \"project\": { \"key\": \"MBA\" },\n" +
                        "       \"summary\": \"Menu items are not working - automation Rest Assured\",\n" +
                        "       \"issuetype\": { \"name\": \"Bug\" }\n" +
                        "   }\n" +
                        "}")
                .log().all()
                .post("rest/api/2/issue")
                .then().log().all()
                .assertThat().statusCode(201)
                .extract().response().asString();

        JsonPath js = new JsonPath(createIssueResponse);
        String issueKey = js.getString("key"); // ✅ Use key, not id
        System.out.println("Created Issue: " + issueKey);

        // Add attachment
        given()
                .pathParam("key", issueKey)
                .header("X-Atlassian-Token", "no-check")
                .header("Authorization", "Basic c2Fob280Y2hpdHJhQGdtYWlsLmNvbTpBVEFUVDN4RmZHRjA1Y0NnN3RaZXR4QXVSMWQ5ZE1VOWFKSEw3aUlhRmUwQWNuNFZDcVpfN3BLRGp0aTMxUkhwbVFuQ25SelBRRXUwZTJLSzE5Mkh2ZVBNSkZrdXNuaHl0Nmg2QVp3bjVRTEE5X3FtTjA1UEx2T2FUajU1QWtReGJRUGMwaW1fYktkeTdxLTJjVXFWMGp1Q3hYT3N2RU0wdHI2eHNFUVFSRklRTWZZRGZsUlo2bTQ9NDkwNTdGREQ=>")
                .multiPart("file", new File("C:\\Users\\chitr\\OneDrive\\Pictures\\Screenshots\\Screenshot 2025-02-21 121146.png")) // ✅ update path
                .log().all()
                .post("rest/api/3/issue/{key}/attachments")
                .then().log().all()
                .assertThat().statusCode(200);

        System.out.println("Attachment uploaded successfully!");
    }
}



	


