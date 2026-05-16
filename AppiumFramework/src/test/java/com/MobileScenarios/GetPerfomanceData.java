package com.MobileScenarios;

import java.util.List;

import org.testng.annotations.Test;

import com.Generic.Utility;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;

public class GetPerfomanceData {
  @Test
  public void testPerformanceData() {
	 // String appPackage = "io.appium.android.apis";
	  
	  //Creat driver session
	  AppiumDriver driver = Utility.createDriverSession();
	  
	  //To get performance datatypes
	  
	  	List<String> allDatatypes=	((AndroidDriver)driver).getSupportedPerformanceDataTypes();
	  
	  	System.out.println(allDatatypes);
	  	
	  	//[cpuinfo, memoryinfo, batteryinfo, networkinfo]
	  	
	  	//Get package name
	  	String appPackage = ((AndroidDriver)driver).getCurrentPackage();
	  	
	  	//To get performance data
	  	List<List<Object>> batteryInfo  = ((AndroidDriver)driver).getPerformanceData(appPackage, "batteryinfo", 5);
	  	System.out.println( "Battery info is :"+batteryInfo);
	  	
	  	//Get network info
	  	List<List<Object>> networkInfo  = ((AndroidDriver)driver).getPerformanceData(appPackage, "networkinfo", 5);
	  	
	  	System.out.println("Network information is : "+ networkInfo);
	  	
	  	//Get memory info
	  	List<List<Object>> memoryInfo  = ((AndroidDriver)driver).getPerformanceData(appPackage, "memoryinfo", 5);
	  	
	  	System.out.println("Memory information is : "+ networkInfo);
	  	
	  	//Get cpuinfo 
	  	List<List<Object>> cpuInfo  = ((AndroidDriver)driver).getPerformanceData(appPackage, "cpuinfo", 5);
	  	
	  	System.out.println("CPU information is : "+ cpuInfo);
  }
}
