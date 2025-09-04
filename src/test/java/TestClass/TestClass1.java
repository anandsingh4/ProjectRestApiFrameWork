//package TestClass;
//
//import static org.testng.Assert.assertEquals;
//import static org.testng.Assert.assertFalse;
//import static org.testng.Assert.assertNotNull;
//import static org.testng.Assert.assertTrue;
//
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.HashSet;
//import java.util.List;
//import java.util.Map;
//
//import org.apache.log4j.Logger;
//import org.json.JSONArray;
//import org.json.JSONObject;
//import org.testng.annotations.BeforeClass;
//import org.testng.annotations.Test;
//
////import ClubOfApi.TestPriorityApproach;
//import EndPoints.EndPointsApi;
//import ProjectPayload.PojoPayload;
//import ProjectPayload.ProjectUnit;
////import api.endpoints.EndPoints;
////import ClubOfApi.TestPriorityApproach;
//import io.restassured.RestAssured;
//import io.restassured.http.ContentType;
//import io.restassured.parsing.Parser;
//import io.restassured.response.Response;
//
//public class TestClass1 {
//
//	public static class TestProject {
//		private static int userRefNo;
//		private static int orderId;
//		private static int spmrfnum;
//		private static String packageName;
//
//		@BeforeClass
//		public void setup() {
//			RestAssured.defaultParser = Parser.JSON;
//
//		}
//
//		@Test(priority = 1)
//		public void GetDataOfUser() {
//
//			Response res = EndPointsApi.getUserData().then().log().all().extract().response();
//
//			userRefNo = res.path("userRefNo");
//			System.out.println("The userRefNo value is:" + userRefNo);
//
//		}
//		
//		@Test(priority=2)
//		
//		public void getprojectdetails() {
//		HashSet <Integer>spmrfnumValue= new HashSet<>();
//		HashMap <String,String>packageName=new HashMap<>();
//		List<Integer> orderId = new ArrayList<>();
//			
//			Response res1=EndPointsApi.GetProjectDetails().then().statusCode(200).log().all().extract().response();
//			
//			JSONArray root =new JSONArray(res1.asString());
//			
//			 Integer firstOrderId = null;
//			    if (root.length() > 0) {
//			        JSONObject firstObj = root.getJSONObject(0);
//			        firstOrderId = firstObj.optInt("orderId");
//			        orderId.add(firstOrderId);
//			    }
//			    
//			    
//			for(int i=0;i<root.length();i++) {
//				JSONObject DetailsUsefullobj=root.getJSONObject(i);
//				int spmrfnum =DetailsUsefullobj.optInt("spmrfnum");
//				System.out.println("The spmrfnum is:"+spmrfnum);
//				spmrfnumValue.add(spmrfnum);
//				packageName.put("packageName", "Test Package for Project Listing");
//				
//				
//		        orderId.add(firstOrderId);
//			}
//			System.out.println("The value of the hash set is :"+spmrfnumValue);
//			System.out.println("The package name is:"+packageName);
//			System.out.println("The orderid is:"+orderId);
//		}
//		
//		
//		
//	
//		
//		
//		
//		
//
//
////
//		@Test(priority = 3)
//		public void checkblacklist() {
//
//			Response res = EndPointsApi.CheckBlacklist(orderId);
//			res.then().statusCode(200).log().all().extract().response();
//			String RawResponse=res.asString().trim();
//			System.out.println("The Response value is:"+RawResponse);
//			
//			Boolean isBlackListed= Boolean.parseBoolean(RawResponse);
//				System.out.println("The parse bollean value is:"+isBlackListed);	
//			
//		}
//		
//		
//		@Test(priority=4)
//		
//		public void getProjectDescription_Url() {
//			
//			Response resresult=EndPointsApi.getProjectDescription(userRefNo)
//					.then().log().all().extract().response();
//			
//			
//			
//		}
//		
//		
//		@Test(priority=5)
//		
//		
//		public void GetProjectDescription() {
//		Response saveProject=EndPointsApi.postProject(null)
//			
//			
//			
//		}
//		
//		
//		
//		
//		
//		
//		
//		
//		
//		
//		
//		
//		
//		
//		
//		
////
////	//	@Test(priority = 4)
////		public void GetProjectDescription() {
////
////			Response Res = EndPointsApi.getProjectDescription(userRefNo);
////
////			List<Map<String, Object>> units = Res.path("projectUnitDetailBean");
////
////			assertNotNull(units, "projectUnitDetailBean should not be null");
////			assertFalse(units.isEmpty(), "projectUnitDetailBean should not be empty");
////
////			System.out.println("Project Unit Details: " + units);
////
////		}
//
//	}
//}
