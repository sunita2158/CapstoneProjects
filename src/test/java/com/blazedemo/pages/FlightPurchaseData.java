package com.blazedemo.pages;

import org.testng.annotations.DataProvider;

public class FlightPurchaseData {

	@DataProvider(name = "flightData")
	public Object[][] data_PurchaseFlight() { 
		
		 Object[][] data =  {
										{"Sunita","1st Main","Hospet","Karnataka", "583232", "Visa", "12458795858","12", "2011", "Sunita H"},
										{"Anita","Devangapete","Koppal","Karnataka", "583032", "American Express", "8521479633","12", "2012", "Anitha G"}
			};

	        Object[][] newData = new Object[data.length][11];

	        for (int i = 0; i < data.length; i++) {
	            newData[i][0] = data[i][0];
	            newData[i][1] = data[i][1];
	            newData[i][2] = data[i][2];
	            newData[i][3] = data[i][3];
	            newData[i][4] = data[i][4];
	            newData[i][5] = data[i][5];
	            newData[i][6] = data[i][6];
	            newData[i][7] = data[i][7];
	            newData[i][8] = data[i][8];
	            newData[i][9] = data[i][9];
	            newData[i][10] =(i == data.length - 1); //  last row flag
	        }
	        return newData;
	}

}
