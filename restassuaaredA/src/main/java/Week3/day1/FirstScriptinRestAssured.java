package Week3.day1;

import io.restassured.RestAssured;

public class FirstScriptinRestAssured {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 RestAssured.given()
     .baseUri("https://dev271851.service-now.com/")
     .basePath("api/now/table")
     .auth().basic("admin", "MYauth@658")
     .log().all()
     .when()
     .get("/incident")
     .then()
     .log().all()
     .assertThat()
     .statusCode(200);
	}

}
