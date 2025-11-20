package Week3.day1;

import static io.restassured.RestAssured.given;

import java.util.HashMap;
import java.util.Map;

import org.hamcrest.Matchers;

import io.restassured.http.ContentType;

public class howtosetQueryParameters {

	static String tableName = "incident";
	
	public static void main(String[] args) {
		
		Map<String, String> queryMap = new HashMap<String, String>();
		queryMap.put("sysparm_query", "category=hardware");
		queryMap.put("sysparm_fields", "sys_id,number,category,description,short_description");
		queryMap.put("sysparm_limit", "5");
		
		given()
		 .baseUri("https://dev271851.service-now.com/")
		 .basePath("api/now/table/{tableName}")
		 .pathParam("tableName", tableName)
		 .queryParams(queryMap)
		 .auth().basic("admin", "MYauth@658")
		 .log().all()
		.when()
		 .get()
		.then()		
		 .log().all()
		 .assertThat()
		 .statusCode(200);

	}

}
