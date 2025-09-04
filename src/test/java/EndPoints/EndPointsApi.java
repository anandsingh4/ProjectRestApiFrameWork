package EndPoints;

import static io.restassured.RestAssured.given;

import java.util.HashMap;
import java.util.Map;

import ProjectPayload.PojoPayload;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.parsing.Parser;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class EndPointsApi {
	private static Map<String, String> cookies;
	static {
		AutehnticationSetUP(); // Automatically run this when class loads
	}

	public static void AutehnticationSetUP() {
		RestAssured.defaultParser = Parser.JSON;
		RestAssured.baseURI = RootUrl.Base_Url;

		cookies = new HashMap<>();
		cookies.put("SRVPRTLSESSION", "ZDBlYzExM2UtYzU0Ni00NmFhLTgyNjctZGIyMDhmMmE4MDFm");
		cookies.put("USERAUTHSESSIONID", "8aafbb98-d1b1-4678-b756-b506074da0ac");
		cookies.put("cookieDtfirstIntr", "20250904");
		cookies.put("firstInteractionCookie", "F");
	}

//	public static Response getUserData() {
//
//		Response userRes = given().cookies(cookies).header("User-Agent", "PostmanRuntime/7.6.0")
//				.header("Content-Type", "application/json").header("Accept", "application/json")
//				.contentType(ContentType.JSON).accept(ContentType.JSON).when().get(RootUrl.getUserData_Url);
//
//		return userRes;
//
//	}
	
	public static Response getUserData() {
		Response res= given().cookies(cookies).header("User-Agent", "PostmanRuntime/7.6.0")
				.header("Content-Type", "application/json").header("Accept", "application/json")
				.contentType(ContentType.JSON).accept(ContentType.JSON).when().get(RootUrl.getUserData_Url);
		
		return res;
		
	}

	public static Response GetProjectDetails() {
		Response projectRes = given().cookies(cookies).header("User-Agent", "PostmanRuntime/7.6.0")
				.header("Content-Type", "application/json").header("Accept", "application/json")
				.contentType(ContentType.JSON).accept(ContentType.JSON).when().get(RootUrl.getProjectDetail_Url);
		return projectRes;
	}

	public static Response CheckBlacklist(int orderId) {

		Response blacklistResponse = given().cookies(cookies).header("User-Agent", "PostmanRuntime/7.6.0")
				.header("Content-Type", "application/json").header("Accept", "application/json")
				.contentType(ContentType.JSON).accept(ContentType.JSON).queryParam("uotrfnum", orderId).when()
				.get(RootUrl.checkIsBlacklisted_Url);
		return blacklistResponse;

	}

	public static Response getProjectDescription(int userRefNo) {

		Response descRes = given().cookies(cookies).header("User-Agent", "PostmanRuntime/7.6.0")
				.header("Content-Type", "application/json").header("Accept", "application/json")
				.contentType(ContentType.JSON).accept(ContentType.JSON).queryParam("psmrfnum", 5027266)
				.queryParam("userId", userRefNo).when().get(RootUrl.getProjectDescription_Url);

		return descRes;
	}
	

	 public static Response postProject(PojoPayload payload) {

	        Response SaveProjectresponse = given().cookies(cookies).header("User-Agent", "PostmanRuntime/7.6.0")
					.header("Content-Type", "application/json").header("Accept", "application/json")
					.contentType(ContentType.JSON).accept(ContentType.JSON).body(payload).when().post(RootUrl.saveProject_Url);        		
	        return SaveProjectresponse;
	    }
}
