package Week3.day1;

import static io.restassured.RestAssured.given;

import org.hamcrest.Matchers;

import io.restassured.http.ContentType;

public class howtosetPathparameter {

	public howtosetPathparameter() {
		// TODO Auto-generated constructor stub
	}
	 static String tableName = "incident";
	 public static String sys_id = "5263dc7f537222103550f7e0a0490e6b";
	public static void main(String[] args) {
	
		// TODO Auto-generated method stub
		  
	
		given()
	    .baseUri("https://dev271851.service-now.com/")
	     .basePath("api/now/table/{tableName}")
	     .pathParam("tableName", tableName)
	     //.pathParam("sys_id", sys_id)
	     .auth().basic("admin", "MYauth@658")
	     //.header("Accept","Application/xml")
	     .log().all()
	     .when()
	     .get()
	     .then()
	     .log().all()
	     .assertThat()
	     .statusCode(200)
	     .statusLine(Matchers.containsString("OK"))
	     .contentType(ContentType.JSON);
		 
		}


	}

