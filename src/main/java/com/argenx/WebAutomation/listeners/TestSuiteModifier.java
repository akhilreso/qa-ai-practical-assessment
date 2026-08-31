package com.argenx.WebAutomation.listeners;


import com.argenx.WebAutomation.utillib.TestHelper;
import java.util.ArrayList;
import java.util.List;

import org.testng.IAlterSuiteListener;
import org.testng.xml.XmlClass;
import org.testng.xml.XmlInclude;
import org.testng.xml.XmlSuite;
import org.testng.xml.XmlTest;
/**
 * @author Akhilesh Kumar
 * @since 14/01/2025
 * @see TestHelper
 * @implNote
 * 
 *           The {@code TestSuiteModifier} class implements the
 *           {@code IAlterSuiteListener} interface to dynamically modify a
 *           TestNG suite configuration before execution. This allows for
 *           inclusion or exclusion of test methods and classes based on custom
 *           logic.
 *           <p>
 *           The primary use case is to enable or disable specific test methods
 *           or entire test classes based on external configurations (CSV).
 *           <p>
 * 
 * 
 **/

public class TestSuiteModifier implements IAlterSuiteListener {

	@Override
	public void alter(List<XmlSuite> suites) {
		for (XmlSuite suite : suites) {
			suite.setParallel(XmlSuite.ParallelMode.TESTS); // Set parallel execution

			List<XmlTest> newTests = new ArrayList<>();
			for (XmlTest test : new ArrayList<>(suite.getTests())) {
				for (XmlClass xmlClass : test.getClasses()) {
					for (String method : getAllMethodsFromClass(xmlClass.getName())) {
						if (TestHelper.isTestEnabled(method)) {
							List<String> browsers = getEnabledBrowsers(method);
							suite.setThreadCount(TestHelper.getThreadCount(method)); // Set thread count dynamically or
																						// via configuration
							if (browsers.isEmpty()) {
								browsers.add("Not Test On Browser"); // Default to Chrome
							}

							for (String browser : browsers) {
								XmlTest browserSpecificTest = new XmlTest(suite);
								browserSpecificTest.setName(method + " - " + browser);

								// Add parameters required for preReportSetUp
								browserSpecificTest.addParameter("browser", browser);
								browserSpecificTest.addParameter("gridBrowser", browser);
						 		browserSpecificTest.addParameter("packageName", browser + "Test");

								List<XmlClass> xmlClasses = new ArrayList<>();
								XmlClass browserSpecificClass = new XmlClass(xmlClass.getName());
								browserSpecificClass.setIncludedMethods(List.of(new XmlInclude(method)));
								xmlClasses.add(browserSpecificClass);

								browserSpecificTest.setXmlClasses(xmlClasses);
								newTests.add(browserSpecificTest);
							}
						}
					}
				}
			}

			suite.setTests(newTests); // Replace tests with newly created ones
			System.out.println("Final XML for suite: " + suite.getName());
			System.out.println(suite.toXml());
		}
	}

	/**
	 * Reads the enabled browsers for a given test method from the CSV.
	 *
	 * @param testName The name of the test method.
	 * @return List of enabled browsers.
	 */
	private List<String> getEnabledBrowsers(String testName) {
		List<String> browsers = new ArrayList<>();
		String[] browserFlags = TestHelper.getBrowserFlags(testName);

		if (browserFlags != null && browserFlags.length >= 4) {
			if ("T".equalsIgnoreCase(browserFlags[0])) {
				browsers.add("chrome");
			}
			if ("T".equalsIgnoreCase(browserFlags[1])) {
				browsers.add("edge");
			}
			if ("T".equalsIgnoreCase(browserFlags[2])) {
				browsers.add("firefox");
			}
			if ("T".equalsIgnoreCase(browserFlags[3])) {
				browsers.add("safari");
			}
			if ("T".equalsIgnoreCase(browserFlags[4])) {
				browsers.add("Samsung Galaxy S22 Ultra");
			}
			if ("T".equalsIgnoreCase(browserFlags[5])) {
				browsers.add("iPad Pro 13 2024");
			}
			if ("T".equalsIgnoreCase(browserFlags[6])) {
				browsers.add("iPhone 15 Pro Max");
			}
			if ("T".equalsIgnoreCase(browserFlags[7])) {
				browsers.add("Samsung Galaxy Tab S9");
			}
			
		}
		System.out.println("#########################");
		System.out.println((browsers.toString()));
		return browsers;
	}

	/**
	 * Fetch all declared test methods from a class using reflection.
	 *
	 * @param className Fully qualified class name.
	 * @return List of method names.
	 */
	private List<String> getAllMethodsFromClass(String className) {
		List<String> methodNames = new ArrayList<>();
		try {
			Class<?> clazz = Class.forName(className);
			for (var method : clazz.getDeclaredMethods()) {
				methodNames.add(method.getName());
			}
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		return methodNames;
	}
}
