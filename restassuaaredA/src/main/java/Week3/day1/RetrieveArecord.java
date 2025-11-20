package Week3.day1;

import static io.restassured.RestAssured.*;

import org.hamcrest.Matchers;

import io.restassured.http.ContentType;
public class RetrieveArecord {


		// TODO Auto-generated method stub
		
		static String tableName = "incident";
		static String sysId = "5263dc7f537222103550f7e0a0490e6b";

		public static void main(String[] args) {
			given()
			 .baseUri("https://dev271851.service-now.com")
			 .basePath("/api/now/table/{tableName}/{id}")
			 .pathParam("tableName", tableName)
			 .pathParam("id", sysId)
			 .auth().basic("admin", "MYauth@658")		
			 .log().all()
			.when()
			 .get()
			.then()	
			 .log().all()
			 .assertThat()
			 .statusCode(200)
			 .statusLine(Matchers.containsString("OK"))
			 .contentType(ContentType.JSON)
			 .body("result.sys_id", Matchers.equalTo(sysId));

	}

}
