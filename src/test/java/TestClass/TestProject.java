package TestClass;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

//import ClubOfApi.TestPriorityApproach;
import EndPoints.EndPointsApi;
import ProjectPayload.PojoPayload;
import ProjectPayload.ProjectUnit;
//import api.endpoints.EndPoints;
//import ClubOfApi.TestPriorityApproach;
import io.restassured.RestAssured;
import io.restassured.parsing.Parser;
import io.restassured.response.Response;

public class TestProject {
	private static int userRefNo;
	private static int orderId;
	private static int spmrfnum;
	private static String packageName;
	static Logger log = Logger.getLogger(TestProject.class);

	@BeforeClass
	public void setup() {
		RestAssured.defaultParser = Parser.JSON;

	}

	@Test(priority = 1)
	public void GetDataOfUser() {
		log.info("===== Test: GetDataOfUser started =====");

		Response res = EndPointsApi.getUserData();
		res.then().log().all().statusCode(200);
		userRefNo = res.path("userRefNo");

		System.out.println("User Data Response:\n" + res.prettyPrint());

		assertNotNull(userRefNo, "userRefNo is null in response");
		assertFalse(userRefNo == 0, "userRefNo should not be 0 or missing");

		if (userRefNo != 0) {
			System.out.println("The userRefNo is:: --" + userRefNo);
			log.info("The userRefNo is:: --" +userRefNo);
		} else {
			System.out.println("The userrefno is null or 0");
			log.error("log---> The userrefno is null or 0");
		}
		log.info("===== Test: GetDataOfUser completed =====");

	}

	@Test(priority = 2)
	public void getProjectDetails() {
		log.info("===== Test: getProjectDetails started =====");
		Response res = EndPointsApi.GetProjectDetails();
		res.then().statusCode(200).log().all().extract().response();

		List<Map> projects = res.jsonPath().getList("$", Map.class);
		/*
		 * extracts a list of JSON objects from the response body and stores them as a list of Java Map objects.
		 */

		if (projects.isEmpty()) {
			System.out.println("No project details found.");
			log.info("Log---> No project details found.");

		} else {
			System.out.println("Project found" + projects);
			log.error("Project found" + projects);
		}

		Map<String, Object> project = projects.get(0);
		/*
		 * get the 0 index data
		 */
		// Map<String, Object> project1 = projects.get(1);
		orderId = (int) project.get("orderId");
		spmrfnum = (int) project.get("spmrfnum");
		packageName = (String) project.get("packageName");
		assertTrue(orderId > 0, "Invalid orderId");
		assertTrue(spmrfnum > 0, "Invalid spmrfnum");
	

		System.out.println("Order ID: " + orderId);
		System.out.println("SPMRFNUM: " + spmrfnum);
		System.out.println("Package Name: " + packageName);
		
		log.info("===== Test: getProjectDetails completed =====");

	}

	@Test(priority = 3)
	public void checkblacklist() {
		log.info("===== Test: checkblacklist started =====");
		Response res = EndPointsApi.CheckBlacklist(orderId);
		res.then().statusCode(200).log().all().extract().response();

		String rawResponse = res.asString().trim();
		System.out.println("Raw blacklist response: " + rawResponse);

		Boolean isBlacklisted = Boolean.parseBoolean(rawResponse);
		System.out.println("Is blacklisted: " + isBlacklisted);
		

		assertFalse(isBlacklisted, "Project should not be blacklisted.");
		log.info("===== Test: checkblacklist completed =====");
	}

	@Test(priority = 4)
	public void GetProjectDescription() {
		log.info("===== Test: GetProjectDescription started =====");

		Response Res = EndPointsApi.getProjectDescription(userRefNo);

		List<Map<String, Object>> units = Res.path("projectUnitDetailBean");

		assertNotNull(units, "projectUnitDetailBean should not be null");
		assertFalse(units.isEmpty(), "projectUnitDetailBean should not be empty");

		System.out.println("Project Unit Details: " + units);
		log.info("Project Unit Details: " + units);
		log.info("===== Test: GetProjectDescription completed =====");
	}

	@Test(priority = 5)
	public void postProjectTest() {
		log.info("===== Test: postProjectTest completed =====");
		// 1. Build unit
		ProjectUnit unit = new ProjectUnit();

		unit.setPsmunitrfnum(917853);
		unit.setPropertyTypeCnd(10002);
		unit.setPropertyTypeDesc("Multistorey Apartment");
		unit.setBhkCnd(11702);
		unit.setBhkCndDesc("3 BHK");
		unit.setCoveredArea(1057);
		unit.setBathroomCnd(12002);
		unit.setBathroomDesc("3");
		unit.setBalconyCnd(14200);
		unit.setBalconyCndDesc("1");
		unit.setPrice(63420000);
		unit.setPricePerSqft(63420000);
		unit.setMinPrice(63420000);
		unit.setMaxPrice(63420000);
		unit.setCoveredAreaUnit("Sq-ft");
		unit.setCoveredAreaUnitCnd(12800);
		unit.setAreaShown("Carpet Area");

		// 2. Add unit to list
		List<ProjectUnit> unitList = new ArrayList<>();
		unitList.add(unit);

		// 3. Build main payload
		PojoPayload payload = new PojoPayload();
		payload.setUotrfnum(orderId);
		payload.setTotalListing(100);
		payload.setTotalSuperUserListing(100);
		payload.setUserId(userRefNo);
		payload.setSourcecnd(1007);
		payload.setMonth("December");
		payload.setYear(2025);
		payload.setDevName("Rustomjee");
		payload.setCityCnd(4320);
		payload.setProjectStatusCnd(10066);
		payload.setLocalityCnd(78838);
		payload.setPsmrfnum(5027266);
		payload.setAvailableFrom("");
		payload.setProjectUnitList(unitList);
		payload.setListingCount("1");

		// 4. POST
		Response response = EndPointsApi.postProject(payload);
		assertEquals(response.getStatusCode(), 200, "Expected HTTP 200 OK");
		System.out.println("Response: \n" + response.prettyPrint());
		log.info("Save Project Response:\n" + response.asString());
		log.info("===== Test: postProjectTest completed =====");
	}
	
}
