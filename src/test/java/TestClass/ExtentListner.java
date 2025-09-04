package TestClass;
import com.aventstack.extentreports.*;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
//import postPropFrameWork.BaseClass;
//import utility.EmailSend1;
import utility.ExtentManager;


	public class ExtentListner implements ITestListener {
		private ExtentReports extent = ExtentManager.getInstance();
		private ThreadLocal<ExtentTest> test = new ThreadLocal<>();

		@Override
		public void onTestStart(ITestResult result) {
			ExtentTest extentTest = extent.createTest(result.getMethod().getMethodName());
			test.set(extentTest);
		}

		@Override
		public void onTestSuccess(ITestResult result) {
			test.get().pass("Test Passed");
		}

		@Override
		public void onTestFailure(ITestResult result) {
			test.get().fail(result.getThrowable());
		}

		@Override
		public void onTestSkipped(ITestResult result) {
			test.get().skip("Test Skipped");
		}

		@Override
		public void onFinish(ITestContext context) {
			extent.flush(); // Important
			
			//EmailSend1.sendEmailWithReport("anand.singh4@magicbricks.com");
		//	EmailSender1.sendEmailWithReport("receiver@example.com");
		}
	}

