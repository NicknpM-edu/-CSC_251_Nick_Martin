/*
@author: Nick Martin
@date: 11/2/2026
@purpose: contained variables for each vehicle in company
*/


package com.labs;

import java.util.*;
import java.time.*;

public class Vehicle{//traits of every held vehicle

Integer CompanyID;//must be unique, key in hashmap maybe?

String VIN;// also must be unique
String licensePlate;
String make;
String model;
String year;
String type;
LocalDate acquisitionDate;
ArrayList<String> OperationalStatus = new ArrayList<>();//[1] is status(operational, maintenance, retired, unavailable), any after are "outstanding safety restrictions or maintenance requirements"
Integer mileage;// have the ability to keep history somehow
HashMap<Integer, Integer> mileageHistory = new HashMap<>();;// have the ability to keep history somehow
ArrayList<String> requirements = new ArrayList<>();//each are a different requirement or equipment for operation
HashMap<Integer, String> reports = new HashMap<>();//hashmap of problem reports history with an associated trip id for each?

//maintenance info
ArrayList<Integer> maintHistory = new ArrayList<>();//id of historical info of each maintenance job as well 

LocalDate lastMaint;//last time maintenance was performed (calculated from last day in maintHistory)
LocalDate scheduledMaint;//next maintenance scheduled for vehicle
Integer maintFrequencyDays;//how many days between each scheduled maintenance(if based on elapsed time)
Integer maintFrequencyMiles;//how many miles between each scheduled maintenance(if based on elapsed time)
String maintFrequencyMode;//whether to calculate frequency with days, miles, or both


public void maintSchedule(LocalDate lastMaint){//change scheduled maintenance depending on mode and numbers
    switch (maintFrequencyMode){
        case "Days":

            scheduledMaint = lastMaint.plusDays(maintFrequencyDays);
            break;

        case "Miles":
            scheduledMaint = lastMaint.plusDays(maintFrequencyMiles);
            break;

        case "Both"://uses the shorter timeperiod of the tw
            Integer closer;
            if (maintFrequencyDays > maintFrequencyMiles){
                scheduledMaint = lastMaint.plusDays(maintFrequencyDays);
            }
            else{
                scheduledMaint = lastMaint.plusDays(maintFrequencyMiles);
            }
            break;
    }
}

public String info(){
    
                    //arraylist iterate to string
String opStatus = "";
for (String item : OperationalStatus){
    opStatus += item+".";
}
//hashmap iterate to string
String mileHist = "";
for (Integer item : mileageHistory.keySet()){
                        mileHist += item+"."+mileageHistory.get(item);
                    }
                    String require = "";
                    for (String item : requirements){
                        require += item+".";
                    }
                    String reported = "";
                    for (Integer item : reports.keySet()){
                        reported += item+"."+reports.get(item);
                    }
                    
                    String maintHis = "";
                    for (Integer item : maintHistory){
                        maintHis += item+".";
                    }
                    return("ID: "+CompanyID+" VIN: "+VIN+" Liscense Plate: "+licensePlate+" Make: "+make+" Model: "+model+" Year: "+year+" Type: "+type+" Date Acquired: "+acquisitionDate+" Operational Status: "+opStatus+" Mileage: "+mileage+" Mileage History: "+mileHist+" Requirements: "+require+" Reports: "+reported+" Maintenance History: "+maintHis+" Next Scheduled Maintenance: "+scheduledMaint+" Frequency of days for Maintenance: "+maintFrequencyDays+" Frequency of miles for Maintenance: "+maintFrequencyMiles+" Auto Schedule Mode: "+maintFrequencyMode);
    
}



}