/*
@author: Nick Martin
@date: 11/2/2026
@purpose: show and complete dashboard operations
@where i left off: testing/adding entries,fix upload after dispatch route
*/


package com.labs;

import java.io.*;
import java.util.*;
import java.time.*;


public class Main {
        public static HashMap<Integer, Vehicle> vehicles = new HashMap<>();//hashmap of Vehicles
        public static HashMap<Integer, Driver> drivers = new HashMap<>();//hashmap of Drivers
        public static HashMap<Integer, Trip> trips = new HashMap<>();//hashmap of Trips
        public static HashMap<Integer, Maintenance> workOrders = new HashMap<>();//hashmap of maintenence work orders

    public static void main(String[] args) {

        String Vpath = "C:\\Users\\lh178-16\\Downloads\\-CSC_251_Nick_Martin\\finalproject\\vehicles.csv";//path for Vehicle csv
        String Dpath = "C:\\Users\\lh178-16\\Downloads\\-CSC_251_Nick_Martin\\finalproject\\drivers.csv";//path for drivers csv
        String Tpath = "C:\\Users\\lh178-16\\Downloads\\-CSC_251_Nick_Martin\\finalproject\\trips.csv";//path for trips csv
        String Mpath = "C:\\Users\\lh178-16\\Downloads\\-CSC_251_Nick_Martin\\finalproject\\workOrders.csv";//path for workOrders csv

        //DashBoard
        Boolean leave = false;
        Scanner speak = new Scanner(System.in);//make scanner
        loadItems(Dpath,"driver");//load driver hashmap
        loadItems(Vpath,"vehicle");//load vehicle hashmap
        loadItems(Tpath,"trip");//load trips hashmap
        loadItems(Mpath,"workOrders");//load workOrders hashmap
        while(leave == false){
            System.out.println("What is your company role (please input exact option) \n [Driver] [Dispatcher] [Maintenance Supervisor] [Maintenance Technician] [Fleet Manager] \n(input \"Leave\" to exit program)");
            String entry = speak.nextLine();
            

            if(entry.equals("Leave")){
                leave = true;
                break;
            }
            System.out.println("Welcome "+entry);

            if(entry.equals("Driver")){//if user enters driver
                

                System.out.println("Please enter employee ID");
                entry = speak.nextLine();//receive id
                Driver user = new Driver();
                try{
                    user= drivers.get(Integer.parseInt(entry));
                }catch(Exception e){
                    System.out.println("please input integer ID");
                    continue;
                }

                while(user != null && (!entry.equals("Leave"))){
                    System.out.println("What would you like to see? \n review assigned [trips], [Leave] program");
                    entry = speak.nextLine();//receive id

                    if (entry.equals("trips")){//iterate through trips and make list of those that belong to user
                        ArrayList<Trip> assigned = new ArrayList<>();
                        for (Trip trip : trips.values()) {
                            if (trip.driverId == user.empId){
                                System.out.println(trip.info());
                                assigned.add(trip);

                                
                            }
                        }
                        if(assigned.size() > 0){
                            System.out.println("What would you like to do with assigned trips? \n [confirm] trip completion, [report] vehicle problem, [Leave] program");
                            entry = speak.nextLine();//entry

                            if(entry.equals("confirm")){
                                System.out.println("give the ID number of the trip you would like to confirm");
                                entry = speak.nextLine();//entry

                                for (Trip trip : assigned){
                                    if (trip.tripId == Integer.parseInt(entry)){
                                        if(trip.status.equals("in-progress")){
                                        Boolean properEntry = false;
                                        while(properEntry == false){
                                            try{
                                            System.out.println("What was the Departure time for the trip \n in xxxx(year)-xx(month)-xx(day) format");
                                            String entryDeparture = speak.nextLine();//entry

                                            System.out.println("What was the Arrival time for the trip \n in xxxx(year)-xx(month)-xx(day) format");
                                            String entryArrival = speak.nextLine();//entry
                                            if(LocalDate.parse(entryArrival).isAfter(LocalDate.parse(entryDeparture))){
                                                try{
                                                    System.out.println("What is the new mileage on the vehicle");
                                                    String entryMiles = speak.nextLine();//entry


                                                    Vehicle used = vehicles.get(trip.vehicleId);
                                                    if(Integer.parseInt(entryMiles) > used.mileage){
                                                        trip.status = "completed";
                                                        trip.trueDeparture = LocalDate.parse(entryDeparture);
                                                        trip.trueArrival = LocalDate.parse(entryArrival);
                                                        used.mileage = Integer.parseInt(entryMiles);
                                                        used.mileageHistory.put(trip.tripId,Integer.parseInt(entryMiles));
                                                        System.out.println("Update complete");
                                                        properEntry = true;
                                                    }
                                                    else{
                                                        System.out.println("Improper entry, new mileage must be more than old mileage");
                                                    }
                                                }
                                                catch(Exception e){
                                                System.out.println("Improper entry, mileage must be a number");
                                            }
                                            }
                                            else{
                                                System.out.println("Improper entry, arrival date must be after departure date");
                                            }
                                            }
                                            catch(Exception e){
                                                System.out.println("Improper entry, format must be xxxx(year)-xx(month)-xx(day)");
                                            }

                                            
                                            

                                        }
                                        }else{
                                            System.out.println("Drivers cannot complete trips that are not in-progress");
                                        }

                                        
                                    }
                                }
                            }
                            if (entry.equals("report")){//make vehicle problem report
                                System.out.println("give the ID number of the trip you would like to report a problem");
                                entry = speak.nextLine();//entry

                                for (Trip trip : assigned){
                                    if (trip.tripId == Integer.parseInt(entry)){
                                        System.out.println("What is the problem you would like to report");
                                        entry = speak.nextLine();//entry

                                        Vehicle problem = vehicles.get(trip.vehicleId);
                                        problem.reports.put((trip.tripId),entry);

                                        System.out.println("report saved");

                                    }
                                }
                            }
                        }
                        else{
                            System.out.println("No assigned trips");
                        }
                    
                    }
                    
                }
                if(user == null){
                    System.out.println("Driver ID does not exist");
                }
                
                
                
                
            }
            if(entry.equals("Dispatcher")){//make/change trips with full variables
                while((!entry.equals("Leave"))){
                    System.out.println("What would you like to see? \n [alter] trips, [create] trip, [Leave] program");
                    entry = speak.nextLine();//receive id

                    if(entry.equals("alter")){//iterate through trips and make list 
                        ArrayList<Trip> assigned = new ArrayList<>();
                        for (Trip trip : trips.values()) {

                                System.out.println(trip.info());
                                assigned.add(trip);
                        }
                        System.out.println("give the ID number of the trip you would like to alter");
                        entry = speak.nextLine();//entry

                                for (Trip trip : assigned){
                                    if (trip.tripId == Integer.parseInt(entry)){
                                        
                                        
                                        while(!(entry.equals("Exit"))){
                                            
                                            System.out.println("What would you like to alter? \n[origin], [destination], [departure], [arrival], [purpose], assigned [driverID], assigned [vehicleID], [status] \n or [Exit] to go back");
                                            entry = speak.nextLine();//entry
                                            if(entry.equals("origin")){
                                                System.out.println("Enter new origin");
                                                entry = speak.nextLine();//entry
                                                trip.origin = entry;
                                                System.out.println("origin succesfully updated");
                                            }
                                            if(entry.equals("destination")){
                                                System.out.println("Enter new destination");
                                                entry = speak.nextLine();//entry
                                                trip.destination = entry;
                                                System.out.println("destination succesfully updated");
                                            }
                                            if(entry.equals("departure")){
                                                System.out.println("Enter new departure\nin xxxx(year)-xx(month)-xx(day) format");
                                                entry = speak.nextLine();//entry
                                                try{
                                                trip.expDeparture = LocalDate.parse(entry);
                                                System.out.println("departure succesfully updated");
                                                }
                                                catch(Exception e){
                                                    System.out.println("Improper entry, format must be xxxx(year)-xx(month)-xx(day)");
                                                }
                                            }
                                            if(entry.equals("arrival")){
                                                System.out.println("Enter new arrival\nin xxxx(year)-xx(month)-xx(day) format");
                                                entry = speak.nextLine();//entry
                                                if(LocalDate.parse(entry).isAfter(trip.expDeparture)){
                                                    try{
                                                    trip.expArrival = LocalDate.parse(entry);
                                                    System.out.println("arrival succesfully updated");
                                                    }
                                                    catch(Exception e){
                                                        System.out.println("Improper entry, format must be xxxx(year)-xx(month)-xx(day)");
                                                    }
                                                }
                                                else{
                                                    System.out.println("Improper entry, arrival date must be after departure date");
                                                }
                                            }
                                            if(entry.equals("purpose")){
                                                System.out.println("Enter new purpose");
                                                entry = speak.nextLine();//entry
                                                trip.purpose = entry;
                                                System.out.println("purpose succesfully updated");
                                            }
                                            if(entry.equals("driverID")){
                                                System.out.println("Enter new driverID");
                                                entry = speak.nextLine();//entry
                
                                                Driver driver = drivers.get(Integer.parseInt(entry));
                                                if(driver != null){
                                                    Boolean off = true;
                                                    for(LocalDate isoff:driver.offTime){
                                                        if(isoff.isBefore(trip.expDeparture) && isoff.isAfter(trip.expArrival)){
                                                            off = false;
                                                            
                                                        }
                                                        else{
                                                            off = true;
                                                            System.out.println("Cannot assign driver when driver is on offday");
                                                        }
                                                    }

                                                    Boolean used = true;
                                                    ArrayList<LocalDate[]> isSigned = new ArrayList<>();
                                                    for (Trip triping : trips.values()) {
                                                        if (triping.driverId == driver.empId){
                                                            LocalDate[] a = {triping.expDeparture,triping.expArrival};
                                                            isSigned.add(a);
                                                        }
                                                    }
                                                    for(LocalDate[] using:isSigned){
                                                        if(using[1].isBefore(trip.expDeparture) || using[0].isAfter(trip.expArrival)){
                                                            used = false;
                                                            
                                                        }
                                                        else{
                                                            used = true;
                                                            System.out.println("Cannot assign driver when driver is already on trip");
                                                        }
                                                    }
                                                    if(!off && !used){
                                                        trip.driverId = Integer.parseInt(entry);
                                                        System.out.println("Driver succesfully updated");
                                                    }
                                                }
                                            }

                                            if(entry.equals("vehicleID")){
                                                System.out.println("Enter new vehicleID");
                                                entry = speak.nextLine();//entry
                
                                                Vehicle vehicle = vehicles.get(Integer.parseInt(entry));
                                                if(vehicle != null){

                                                    Boolean used = true;
                                                    ArrayList<LocalDate[]> isSignedV = new ArrayList<>();
                                                    for (Trip triping : trips.values()) {
                                                        if (triping.vehicleId == vehicle.CompanyID){
                                                            LocalDate[] a = {triping.expDeparture,triping.expArrival};
                                                            isSignedV.add(a);
                                                        }
                                                    }
                                                    for(LocalDate[] using:isSignedV){
                                                        if(using[1].isBefore(trip.expDeparture) || using[0].isAfter(trip.expArrival)){
                                                            used = false;
                                                            
                                                        }
                                                        else{
                                                            used = true;
                                                            System.out.println("Cannot assign Vehicle is already on trip");
                                                        }
                                                    }
                                                    if( !used){
                                                        trip.vehicleId = Integer.parseInt(entry);
                                                        System.out.println("Vehicle succesfully updated");
                                                    }
                                                }
                                            }
                                            if(entry.equals("status")){
                                                System.out.println("Enter new status \n options are [delayed] [cancelled] [in-progress]");
                                                entry = speak.nextLine();//entry
                                                if(entry.equals("delayed")|| entry.equals("cancelled")|| entry.equals("in-progress")){
                                                //delayed, in-progress, completed, cancelled
                                                    trip.origin = entry;
                                                    System.out.println("status succesfully updated");
                                                }
                                                else{
                                                    System.out.println("Incorrect entry");
                                                }
                                            }
                                            
                                            

                                        
                                        }

                                        
                                    }
                                }
                            
                    }
                    if(entry.equals("create")){//iterate through trips and make list 
                        ArrayList<Trip> assigned = new ArrayList<>();
                        for (Trip trip : trips.values()) {

                                assigned.add(trip);
                        }
                        Trip created = new Trip();
                        created.tripId = assigned.get(assigned.size()-1).tripId + 1;
                        System.out.println("Enter origin");
                        entry = speak.nextLine();//entry
                        created.origin = entry;
                        System.out.println("origin succesfully added");

                        System.out.println("Enter destination");
                        entry = speak.nextLine();//entry
                        created.destination = entry;
                        System.out.println("destination succesfully added");

                        System.out.println("Enter departure\nin xxxx(year)-xx(month)-xx(day) format");
                        entry = speak.nextLine();//entry
                        try{
                            created.expDeparture = LocalDate.parse(entry);
                            System.out.println("departure succesfully added");
                        }
                        catch(Exception e){
                            System.out.println("Improper entry, format must be xxxx(year)-xx(month)-xx(day)");
                        }

                        System.out.println("Enter arrival\nin xxxx(year)-xx(month)-xx(day) format");
                        entry = speak.nextLine();//entry
                        if(LocalDate.parse(entry).isAfter(created.expDeparture)){
                            try{
                                created.expArrival = LocalDate.parse(entry);
                                System.out.println("arrival succesfully added");
                            }
                            catch(Exception e){
                                System.out.println("Improper entry, format must be xxxx(year)-xx(month)-xx(day)");
                                continue;
                            }
                        }
                        else{
                            System.out.println("Improper entry, arrival date must be after departure date");
                        }

                        System.out.println("Enter purpose");
                        entry = speak.nextLine();//entry
                        created.purpose = entry;
                        System.out.println("purpose succesfully added");

                        
                        System.out.println("Enter driverID");
                        entry = speak.nextLine();//entry
                
                        Driver driver = drivers.get(Integer.parseInt(entry));
                        if(driver != null){
                            Boolean off = true;
                            for(LocalDate isoff:driver.offTime){
                                if(isoff.isBefore(created.expDeparture) && isoff.isAfter(created.expArrival)){
                                    off = false;
                                                            
                                }
                                else{
                                    off = true;
                                    System.out.println("Cannot assign driver when driver is on offday");
                                }
                            }

                            Boolean used = true;
                            ArrayList<LocalDate[]> isSigned = new ArrayList<>();
                            for (Trip triping : trips.values()) {
                                if (triping.driverId == driver.empId){
                                    LocalDate[] a = {triping.expDeparture,triping.expArrival};
                                    isSigned.add(a);
                                }
                            }
                            for(LocalDate[] using:isSigned){
                                if(using[1].isBefore(created.expDeparture) || using[0].isAfter(created.expArrival)){
                                    used = false;
                                                            
                                }
                                else{
                                    used = true;
                                    System.out.println("Cannot assign driver when driver is already on trip");
                                    break;
                                }
                            }
                            if(!off && !used){
                                created.driverId = Integer.parseInt(entry);
                                System.out.println("Driver succesfully updated");
                                continue;
                            }
                        }

                        System.out.println("Enter vehicleID");
                        entry = speak.nextLine();//entry
                
                        Vehicle vehicle = vehicles.get(Integer.parseInt(entry));
                        if(vehicle != null){

                            Boolean used = true;
                            ArrayList<LocalDate[]> isSignedV = new ArrayList<>();
                            for (Trip triping : trips.values()) {
                                if (triping.vehicleId == vehicle.CompanyID){
                                    LocalDate[] a = {triping.expDeparture,triping.expArrival};
                                    isSignedV.add(a);
                                    break;
                                }
                            }
                            for(LocalDate[] using:isSignedV){
                                if(using[1].isBefore(created.expDeparture) || using[0].isAfter(created.expArrival)){
                                    used = false;
                                                            
                                }
                                else{
                                    used = true;
                                    System.out.println("Cannot assign Vehicle is already on trip");
                                    break;
                                }
                            }
                            if( !used){
                                created.vehicleId = Integer.parseInt(entry);
                                System.out.println("Vehicle succesfully added");
                            }
                        }

                        System.out.println("Enter status \n options are [delayed] [cancelled] [in-progress]");
                        entry = speak.nextLine();//entry
                        if(entry.equals("delayed")|| entry.equals("cancelled")|| entry.equals("in-progress")){
                        //delayed, in-progress, completed, cancelled
                            created.origin = entry;
                            
                            System.out.println("status succesfully added");
                        }
                        else{
                            System.out.println("Incorrect entry");
                            continue;
                        }

                        trips.put(created.tripId,created);
                            
                    }
                }
            }

            if(entry.equals("Maintenance Supervisor")){//create/ change maintenaince variables, see vehicle reports, see repair expenses
                while((!entry.equals("Leave"))){
                    System.out.println("What would you like to do? \n [alter] vehicle maintenaince schedules, [check] vehicle reports, see repair [costs], [Leave] program");
                    entry = speak.nextLine();

                    if(entry.equals("alter")){//ask for vehicle then offer change next sheduled maintenaince/frequency/mode
                        System.out.println("enter Vehicle ID");
                        entry = speak.nextLine();//receive id
                        Integer Vid = null;
                        try{
                            Vid = Integer.parseInt(entry);
                        }catch(Exception e){
                             System.out.println("entry is not a number");
                        }

                        if(vehicles.containsKey(Vid)){
                            Vehicle gotten = vehicles.get(Vid);

                            while((!entry.equals("Back"))){
                                System.out.println("What would you like to change for vehicle"+Vid+"? \n [next] scheduled maintenaince, Frequency [mode], Frequency of [days], Frequency of [miles], go [Back]");
                                entry = speak.nextLine();
                                if(entry.equals("next")){
                                    System.out.println("enter date for next maintenaince \nin xxxx(year)-xx(month)-xx(day) format ");
                                    entry = speak.nextLine();
                                    try{
                                        LocalDate next = LocalDate.parse(entry);
                                        gotten.scheduledMaint = next;
                                        System.out.println("scheduled maintenaince succesfully updated");
                                    }
                                    catch(Exception e){
                                        System.out.println("improper entry, should be in xxxx(year)-xx(month)-xx(day) format");
                                    }
                                }
                                else if(entry.equals("mode")){
                                    System.out.println("enter setting for auto schedule [Days], [Miles], or [Both]");
                                    entry = speak.nextLine();
                                    if(entry.equals("Days") || entry.equals("Miles") || entry.equals("Both")){
                                        gotten.maintFrequencyMode = entry;
                                        System.out.println("auto schedule mode succesfully updated to "+ entry);
                                    }
                                    else{
                                        System.out.println("entry is not a given option");
                                    }
                                }
                                else if(entry.equals("days")){
                                    System.out.println("enter number for frequency");
                                    entry = speak.nextLine();
                                    try{
                                        Integer day = Integer.parseInt(entry);
                                        gotten.maintFrequencyDays = day;
                                        System.out.println("maintenaince frequency succesfully updated");
                                    }
                                    catch(Exception e){
                                        System.out.println("improper entry, should be a number");
                                    }
                                }
                                else if(entry.equals("miles")){
                                    System.out.println("enter number for frequency");
                                    entry = speak.nextLine();
                                    try{
                                        Integer mile = Integer.parseInt(entry);
                                        gotten.maintFrequencyMiles = mile;
                                        System.out.println("maintenaince frequency succesfully updated");
                                    }
                                    catch(Exception e){
                                        System.out.println("improper entry, should be a number");
                                    }
                                }
                                else{
                                    System.out.println("entry is not an option");
                                }
                            }

                        }
                        else{
                            System.out.println("ID not recognized");
                        }
                    }
                    else if(entry.equals("check")){//print list of all vehicle reports
                        for (Vehicle vehicle :vehicles.values()){
                            System.out.println(vehicle.reports);
                        }
                    }
                    else if(entry.equals("costs")){//print list of costs for each maintenance then total 
                        Double totalTotal = 0.00;
                        for (Maintenance maint :workOrders.values()){
                            System.out.println(maint.maintId + maint.totalCost);
                            totalTotal += maint.totalCost;
                        }
                        System.out.println("final Cost: $"+totalTotal);
                    }
                    else{
                        System.out.println("that option doesn't exist");
                    }

                }
            }
            if(entry.equals("Maintenance Technician")){
                while((!entry.equals("Leave"))){
                    System.out.println("What would you like to do? \n [report] repair, [Leave] program");
                    entry = speak.nextLine();
                    if(entry.equals("report")){//ask for vehicle then give formatted report
                        System.out.println("enter Vehicle ID");
                        entry = speak.nextLine();//receive id
                        try{
                            Integer Vid = Integer.parseInt(entry);

                            if(vehicles.containsKey(Vid)){
                                Vehicle gotten = vehicles.get(Vid);
                                Boolean complete = false;

                                while((!complete)){
                                    Maintenance maint = new Maintenance();
                                    maint.maintVehicle = Vid;//work vehicle
                                    System.out.println("enter ID for workOrder");//work ID
                                    entry = speak.nextLine();
                                    try{
                                        Integer workID = Integer.parseInt(entry);
                                        if(workOrders.containsKey(workID)){
                                            System.out.println("ID already exists");
                                            continue;
                                        }
                                        else{
                                            maint.maintId = workID;
                                            System.out.println("enter date for workOrder\nin xxxx(year)-xx(month)-xx(day) format ");//work Day
                                            entry = speak.nextLine();
                                            try{
                                                LocalDate workDay = LocalDate.parse(entry);
                                                maint.maintDay = workDay;
                                                System.out.println("cost of repairs");//work cost
                                                entry = speak.nextLine();
                                                try{
                                                    Double workCost = Double.parseDouble(entry);
                                                    maint.totalCost = workCost;

                                                    System.out.println("repair notes");//work notes
                                                    entry = speak.nextLine();
                                                    maint.repairNotes = entry;

                                                    System.out.println("Employee ID");//work ID
                                                    entry = speak.nextLine();
                                                    try{
                                                        Integer workEmp = Integer.parseInt(entry);
                                                        maint.empID = workEmp;

                                                        System.out.println("Vehicle Repair report complete");//work ID
                                                    }catch(Exception e){
                                                        System.out.println("ID must be a number");
                                                    }

                                                }catch(Exception e){
                                                    System.out.println("cost must be a number");
                                                }
                                            }
                                            catch(Exception e){
                                                System.out.println("ID must be in xxxx(year)-xx(month)-xx(day) format");
                                            }
                                        }
                                    }catch(Exception e){
                                        System.out.println("ID must be a number");
                                    }

                                }   

                            }else{
                                System.out.println("Vehicle ID does not exist in system");
                            }

                        }catch(Exception e){
                             System.out.println("entry is not a number");
                        }
                    }
                    else{
                        System.out.println("that option doesn't exist");
                    }

                }
            }
            if(entry.equals("Fleet Manager")){
                while((!entry.equals("Leave"))){
                    System.out.println("What would you like to do? \n observe list of [vehicles],list of [drivers], list of [trips], [expense] review, [Leave] program");
                    entry = speak.nextLine();
                    if(entry.equals("vehicles")){//print list of vehicles with information
                    for (Vehicle veh :vehicles.values()){
                            System.out.println(veh.info());
                        }
                    }
                    else if(entry.equals("drivers")){//print list of drivers with information
                    for (Driver dri :drivers.values()){
                            System.out.println(dri.info());
                        }
                    }
                    else if(entry.equals("trips")){//print list of trips with information
                    for (Trip tri :trips.values()){
                            System.out.println(tri.info());
                        }
                    }
                    else if(entry.equals("expense")){//print list of costs for each repair then total 
                    Double totalTotal = 0.00;
                        for (Maintenance maint :workOrders.values()){
                            System.out.println(maint.maintId + maint.totalCost);
                            totalTotal += maint.totalCost;
                        }
                        System.out.println("final Cost: $"+totalTotal);
                    }
                    else{
                        System.out.println("that option doesn't exist");
                    }

                }
            }
        }

        //update all files
        
        UpdateItems(Dpath,"driver");//Update driver hashmap
        UpdateItems(Vpath,"vehicle");//Update vehicle hashmap
        UpdateItems(Tpath,"trip");//Update trips hashmap
        UpdateItems(Mpath,"workOrders");//Update workOrders hashmap

        
    }

    public static void loadItems(String path, String type){

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {//read csv
            String line;
            while ((line = br.readLine()) != null) {// go line by line
            
                
                String[] itemRay = line.split(",",-1);//comma seperated
                
                
                    //turn line into specified class
                    if (type == "vehicle"){//vehicle class
                    Vehicle newvehicle = new Vehicle();
                    //add all variables
                    newvehicle.CompanyID = Integer.parseInt(itemRay[0]);
                    newvehicle.VIN = itemRay[1];
                    newvehicle.licensePlate = itemRay[2];
                    newvehicle.make = itemRay[3];
                    newvehicle.model = itemRay[4];
                    newvehicle.year = itemRay[5];
                    newvehicle.type = itemRay[6];
                    newvehicle.acquisitionDate = LocalDate.parse(itemRay[7]);
                    for (String item : itemRay[8].split(".")){
                        newvehicle.OperationalStatus.add(item);
                    }
                    newvehicle.mileage = Integer.parseInt(itemRay[9]);

                    String[] mileged = itemRay[10].split(".");
                    HashMap<Integer, Integer> mileges = new HashMap<>();
                    if(mileged.length > 1){
                    for(int i = 0;i<=(mileged.length);i++){
                        if((i%2) == 0){
                            mileges.put(Integer.parseInt(mileged[i]),Integer.parseInt(mileged[i+1]));
                        }
                    }
                    }
                    newvehicle.mileageHistory = mileges;

                    if(itemRay[11].split(".").length > 1){
                    for (String item : itemRay[11].split(".")){
                        newvehicle.requirements.add(item);
                    }
                    }
                    //turn itemray[12] into hashmap
                    String[] reportsed = itemRay[12].split(".");
                    HashMap<Integer, String> reportses = new HashMap<>();
                    if(reportsed.length > 1){
                    for(int i = 0;i<=(reportsed.length);i++){
                        if((i%2) == 0){
                            reportses.put(Integer.parseInt(reportsed[i]),reportsed[i+1]);
                        }
                    }
                    }
                    newvehicle.reports = reportses;

                    //maint section
                    if(itemRay[13].split(".").length > 1){
                    for (String item : itemRay[13].split(".")){
                        newvehicle.maintHistory.add(Integer.parseInt(item));
                    }
                    }
                    newvehicle.lastMaint = LocalDate.parse(itemRay[14]);
                    newvehicle.scheduledMaint = LocalDate.parse(itemRay[15]);
                    newvehicle.maintFrequencyDays = Integer.parseInt(itemRay[16]);
                    newvehicle.maintFrequencyMiles = Integer.parseInt(itemRay[17]);
                    newvehicle.maintFrequencyMode = itemRay[18];

                    vehicles.put(newvehicle.CompanyID,newvehicle);//add to hashmap
                    
                    }
                    else if (type == "driver"){
                    Driver newdriver = new Driver();
                    //add all variables
                    newdriver.empId = Integer.parseInt(itemRay[0]);
                    newdriver.name = itemRay[1];
                    newdriver.empStatus = itemRay[2];
                    newdriver.licenseID = itemRay[3];
                    newdriver.licenseClassification = itemRay[4];
                    newdriver.licenseExpiration = LocalDate.parse(itemRay[5]);
                    for (String item : itemRay[6].split(".")){
                        newdriver.special.add(item);
                    }
                    if((itemRay[7].split(".")).length > 1){//prevent parse error if empty
                        for (String item : itemRay[7].split(".")){
                            
                                newdriver.offTime.add(LocalDate.parse(item));
                                
                        }
                    }
                    if((itemRay[7].split(".")).length > 1){//prevent parse error if empty
                    for (String item : itemRay[8].split(".")){
                        newdriver.history.add(Integer.parseInt(item));
                    }
                    }
                    
                    drivers.put(newdriver.empId,newdriver);//add to hashmap

                    }
                    else if (type == "trip"){
                    Trip newtrip = new Trip();
                    //add all variables
                    newtrip.tripId = Integer.parseInt(itemRay[0]);
                    newtrip.origin = itemRay[1];
                    newtrip.destination = itemRay[2];
                    newtrip.expDeparture = LocalDate.parse(itemRay[3]);
                    newtrip.expArrival = LocalDate.parse(itemRay[4]);
                    newtrip.purpose = itemRay[5];
                    newtrip.driverId = Integer.parseInt(itemRay[6]);
                    newtrip.vehicleId = Integer.parseInt(itemRay[7]);
                    if(itemRay[8].length() >0){
                        newtrip.trueDeparture = LocalDate.parse(itemRay[8]);
                    }
                    if(itemRay[9].length() >0){
                        newtrip.trueArrival = LocalDate.parse(itemRay[9]);
                    }
                    newtrip.status = itemRay[10];


                    trips.put(newtrip.tripId,newtrip);//add to hashmap
                    }
                    else{
                    Maintenance newmaint= new Maintenance();
                    //add all variables
                    newmaint.maintId = Integer.parseInt(itemRay[0]);
                    newmaint.maintDay = LocalDate.parse(itemRay[1]);
                    newmaint.maintVehicle = Integer.parseInt(itemRay[2]);
                    newmaint.totalCost = Double.parseDouble(itemRay[3]);
                    newmaint.repairNotes = itemRay[4];


                    
                    workOrders.put(newmaint.maintId,newmaint);//add to hashmap
                    }
                
                
            }
        }
        catch(IOException e){//if it can't find the file
            System.out.println(e);
        }



    }


    public static void UpdateItems(String path, String type){

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))) {//write csv

            if (type == "vehicle"){//vehicle class

                for (Vehicle vehicle : vehicles.values()) {
                    //arraylist iterate to string
                    String opStatus = "";
                    for (String item : vehicle.OperationalStatus){
                        opStatus += item+".";
                    }
                    //hashmap iterate to string
                    String mileHist = "";
                    for (Integer item : vehicle.mileageHistory.keySet()){
                        mileHist += item+"."+vehicle.mileageHistory.get(item);
                    }
                    String require = "";
                    for (String item : vehicle.requirements){
                        require += item+".";
                    }
                    String reported = "";
                    for (Integer item : vehicle.reports.keySet()){
                        reported += item+"."+vehicle.reports.get(item);
                    }
                    
                    String maintHis = "";
                    for (Integer item : vehicle.maintHistory){
                        maintHis += item+".";
                    }
                    bw.write(vehicle.CompanyID+","+vehicle.VIN+","+vehicle.licensePlate+","+vehicle.make+","+vehicle.model+","+vehicle.year+","+vehicle.type+","+vehicle.acquisitionDate+","+opStatus+","+vehicle.mileage+","+mileHist+","+require+","+reported+","+maintHis+","+vehicle.scheduledMaint+","+vehicle.maintFrequencyDays+","+vehicle.maintFrequencyMiles+","+vehicle.maintFrequencyMode);
                    bw.newLine();  // add line break
                }


            }if (type == "driver"){//driver class

                for (Driver driver : drivers.values()) {
                    //arraylist iterate to string
                    String spec = "";
                    for (String item : driver.special){
                        spec += item+".";
                    }
                    
                    String off = "";
                    for (LocalDate item : driver.offTime){
                        off += item+".";
                    }
                    String tripHist = "";
                    for (Integer item : driver.history){
                        off += item+".";
                    }
                    
                    bw.write(driver.empId+","+driver.name+","+driver.empStatus+","+driver.licenseID+","+driver.licenseClassification+","+driver.licenseExpiration+","+spec+","+off+","+tripHist);
                    bw.newLine();  // add line break
                }


            }if (type == "trip"){//trip class

                for (Trip trip : trips.values()) {
                    //to prevent string = "null"
                    String tdepart;
                    if(trip.trueDeparture == null){
                        tdepart = "";
                    }
                    else{
                        tdepart = ""+trip.trueDeparture;
                    }

                    String tarrive;
                    if(trip.trueArrival == null){
                        tarrive = "";
                    }
                    else{
                        tarrive = ""+trip.trueArrival;
                    }
                    bw.write(trip.tripId+","+trip.origin+","+trip.destination+","+trip.expDeparture+","+trip.expArrival+","+trip.purpose+","+trip.driverId+","+trip.vehicleId+","+tdepart+","+tarrive+","+trip.status);
                    bw.newLine();  // add line break
                }


            }if (type == "workOrders"){//trip class
                for (Maintenance maint : workOrders.values()) {
                    
                    bw.write(maint.maintId+","+maint.maintDay+","+maint.maintVehicle+","+maint.totalCost+","+maint.repairNotes);
                    bw.newLine();  // add line break
                }
            }
        }
        catch(IOException e){//if it can't find the file
            System.out.println(e);
        }
    }
}