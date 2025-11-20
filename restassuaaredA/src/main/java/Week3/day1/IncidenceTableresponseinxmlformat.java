package Week3.day1;

import static io.restassured.RestAssured.*;

import io.restassured.http.ContentType;

public class IncidenceTableresponseinxmlformat {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		given()
	    .baseUri("https://dev271851.service-now.com/")
	     .basePath("api/now/table")
	     .auth().basic("admin", "MYauth@658")
	     .header("Accept","Application/xml")
	     .log().all()
	     .when()
	     .get("/incident")
	     .then()
	     .log().all()
	     .assertThat()
	     .contentType(ContentType.XML)
	     .statusCode(200);
		}


	}


