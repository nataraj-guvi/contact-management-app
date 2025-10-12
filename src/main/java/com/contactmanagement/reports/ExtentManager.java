package com.contactmanagement.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.aventstack.extentreports.reporter.configuration.ViewName;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class ExtentManager {
	private static ExtentReports extent;
	private static Map<String, ExtentReports> extentMap = new HashMap<>();
	private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

	public static ExtentReports getInstance(String className) {
		if (!extentMap.containsKey(className)) {
			createInstance(className);
		}
		return extentMap.get(className);
	}

	public static ExtentTest getTest() {
		return test.get();
	}

	public static void setTest(ExtentTest extentTest) {
		test.set(extentTest);
	}

	private static ExtentReports createInstance(String className) {

		String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
		String reportPath = "C:\\Users\\91986\\eclipse-workspace\\Project1\\contact_list_app\\src\\main\\java\\Extent_Results\\"
				+ className + "_" + timeStamp + ".html";

		ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath).viewConfigurer().viewOrder()
				.as(new ViewName[] { ViewName.DASHBOARD, ViewName.TEST, ViewName.CATEGORY, ViewName.AUTHOR,
						ViewName.DEVICE, ViewName.EXCEPTION })
				.apply();

		sparkReporter.config().setDocumentTitle("Contact Management Test Report");
		sparkReporter.config().setReportName("Automation Test Results");
		sparkReporter.config().setTheme(Theme.STANDARD);
		sparkReporter.config().setEncoding("utf-8");
		sparkReporter.config().setTimeStampFormat("EEEE, MMMM dd, yyyy, hh:mm a '('zzz')'");

		extent = new ExtentReports();
		extent.attachReporter(sparkReporter);

		extent.setSystemInfo("OS", System.getProperty("os.name"));
		extent.setSystemInfo("OS Version", System.getProperty("os.version"));
		extent.setSystemInfo("Java Version", System.getProperty("java.version"));

		extent.setSystemInfo("Environment", "QA");
		extent.setSystemInfo("Application", "Contact Management System");
		return extentMap.put(className, extent);

	}

	public static void flushReport(String className) {
		if (extentMap.containsKey(className)) {
			extentMap.get(className).flush();
		}
	}
}