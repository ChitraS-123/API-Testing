package files;


import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class ReUsableMethods {

    public static JsonPath rawToJson(Response resp) {
        String responseString = resp.toString(); // Convert Response to String
        return new JsonPath(responseString);     // Pass string to JsonPath
    }

	

	}

