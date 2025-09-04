package utility;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

	private static ExtentReports extent;

	    public static ExtentReports getInstance() {
	        if (extent == null) {
	           // createInstance("C:\\Users\\anand.singh4\\Documents\\Extentreport\\ExtentReport.html");
	        	createInstance("src/test/resources/Extentreport/ExtentReport.html");
	        //	createInstance(System.getProperty("user.dir") + "/test-output/ExtentReport.html");
	        }
	        return extent;
	    }

	    public static ExtentReports createInstance(String fileName) {
	        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(fileName);
	        sparkReporter.config().setReportName("RestAssured Test Report");
	        sparkReporter.config().setDocumentTitle("MagicBricks Automation");
	        sparkReporter.config().setEncoding("utf-8");

	        extent = new ExtentReports();
	        extent.attachReporter(sparkReporter);
	        extent.setSystemInfo("QC Test Engineer", "Anand Singh");
	        extent.setSystemInfo("Environment", "Production");

	        return extent;
	    }
}
