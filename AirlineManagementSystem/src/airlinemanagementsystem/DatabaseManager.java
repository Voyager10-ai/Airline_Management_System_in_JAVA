package airlinemanagementsystem;

import java.util.*;
import java.text.SimpleDateFormat;

/**
 * In-memory database manager for Airline Management System.
 * Provides realistic airline data and complete CRUD operations.
 */
public class DatabaseManager {

    private static DatabaseManager instance;

    // Tables stored as lists of maps
    public ArrayList<HashMap<String, String>> loginTable = new ArrayList<>();
    public ArrayList<HashMap<String, String>> passengerTable = new ArrayList<>();
    public ArrayList<HashMap<String, String>> flightTable = new ArrayList<>();
    public ArrayList<HashMap<String, String>> reservationTable = new ArrayList<>();
    public ArrayList<HashMap<String, String>> cancelTable = new ArrayList<>();

    private DatabaseManager() {
        initializeData();
    }

    public static DatabaseManager getInstance() {
        if (instance == null) {
            instance = new DatabaseManager();
        }
        return instance;
    }

    private void initializeData() {
        // Default logins
        HashMap<String, String> admin = new HashMap<>();
        admin.put("username", "admin");
        admin.put("password", "admin");
        loginTable.add(admin);

        HashMap<String, String> user = new HashMap<>();
        user.put("username", "user");
        user.put("password", "1234");
        loginTable.add(user);

        // Realistic flights with prices, times, and duration
        addFlight("AI101", "Air India", "Delhi", "Mumbai", "06:00", "08:10", "2h 10m", "4500");
        addFlight("AI202", "Air India", "Mumbai", "Delhi", "09:30", "11:40", "2h 10m", "4800");
        addFlight("6E301", "IndiGo", "Delhi", "Bangalore", "07:15", "10:00", "2h 45m", "5200");
        addFlight("6E302", "IndiGo", "Bangalore", "Delhi", "11:00", "13:45", "2h 45m", "5500");
        addFlight("SG401", "SpiceJet", "Mumbai", "Chennai", "08:00", "10:15", "2h 15m", "3800");
        addFlight("SG402", "SpiceJet", "Chennai", "Mumbai", "14:00", "16:15", "2h 15m", "3600");
        addFlight("UK501", "Vistara", "Delhi", "Kolkata", "10:30", "12:45", "2h 15m", "5800");
        addFlight("UK502", "Vistara", "Kolkata", "Delhi", "15:00", "17:15", "2h 15m", "6000");
        addFlight("AI601", "Air India", "Bangalore", "Mumbai", "06:45", "08:30", "1h 45m", "3200");
        addFlight("6E701", "IndiGo", "Chennai", "Delhi", "05:30", "08:15", "2h 45m", "4900");
        addFlight("UK801", "Vistara", "Mumbai", "Bangalore", "12:00", "13:50", "1h 50m", "4200");
        addFlight("SG901", "SpiceJet", "Delhi", "Chennai", "16:00", "18:30", "2h 30m", "4100");
        addFlight("AI102", "Air India", "Delhi", "Hyderabad", "07:00", "09:10", "2h 10m", "4700");
        addFlight("6E303", "IndiGo", "Hyderabad", "Delhi", "13:00", "15:10", "2h 10m", "4600");
        addFlight("UK503", "Vistara", "Mumbai", "Kolkata", "09:00", "11:30", "2h 30m", "5400");

        // Sample passengers
        addPassenger("Rahul Kumar", "Indian", "9876543210", "12 MG Road, Delhi", "123456789012", "Male");
        addPassenger("Priya Sharma", "Indian", "9876543211", "45 Park Street, Mumbai", "234567890123", "Female");
        addPassenger("Amit Patel", "Indian", "9876543212", "78 Brigade Road, Bangalore", "345678901234", "Male");
    }

    private void addFlight(String code, String name, String source, String destination, 
                           String departure, String arrival, String duration, String price) {
        HashMap<String, String> flight = new HashMap<>();
        flight.put("f_code", code);
        flight.put("f_name", name);
        flight.put("source", source);
        flight.put("destination", destination);
        flight.put("departure", departure);
        flight.put("arrival", arrival);
        flight.put("duration", duration);
        flight.put("price", price);
        flightTable.add(flight);
    }

    // === PASSENGER OPERATIONS ===

    public void addPassenger(String name, String nationality, String phone, String address, String aadhar, String gender) {
        // Check if passenger with same aadhar exists
        HashMap<String, String> existing = getPassengerByAadhar(aadhar);
        if (existing != null) return; // Don't add duplicate

        HashMap<String, String> passenger = new HashMap<>();
        passenger.put("name", name);
        passenger.put("nationality", nationality);
        passenger.put("phone", phone);
        passenger.put("address", address);
        passenger.put("aadhar", aadhar);
        passenger.put("gender", gender);
        passengerTable.add(passenger);
    }

    public HashMap<String, String> getPassengerByAadhar(String aadhar) {
        for (HashMap<String, String> p : passengerTable) {
            if (p.get("aadhar").equals(aadhar)) return p;
        }
        return null;
    }

    public boolean isAadharRegistered(String aadhar) {
        return getPassengerByAadhar(aadhar) != null;
    }

    // === FLIGHT OPERATIONS ===

    public HashMap<String, String> getFlightByRoute(String source, String destination) {
        for (HashMap<String, String> f : flightTable) {
            if (f.get("source").equals(source) && f.get("destination").equals(destination)) return f;
        }
        return null;
    }

    public ArrayList<HashMap<String, String>> getFlightsByRoute(String source, String destination) {
        ArrayList<HashMap<String, String>> results = new ArrayList<>();
        for (HashMap<String, String> f : flightTable) {
            if (f.get("source").equals(source) && f.get("destination").equals(destination)) {
                results.add(f);
            }
        }
        return results;
    }

    public Set<String> getAllCities() {
        Set<String> cities = new TreeSet<>();
        for (HashMap<String, String> f : flightTable) {
            cities.add(f.get("source"));
            cities.add(f.get("destination"));
        }
        return cities;
    }

    // === RESERVATION OPERATIONS ===

    public String addReservation(String aadhar, String name, String nationality, 
                                  String flightname, String flightcode, String src, 
                                  String des, String ddate, String price) {
        Random random = new Random();
        String pnr = "PNR" + String.format("%06d", random.nextInt(1000000));
        String tic = "TIC" + String.format("%04d", random.nextInt(10000));

        HashMap<String, String> res = new HashMap<>();
        res.put("PNR", pnr);
        res.put("TIC", tic);
        res.put("aadhar", aadhar);
        res.put("name", name);
        res.put("nationality", nationality);
        res.put("flightname", flightname);
        res.put("flightcode", flightcode);
        res.put("src", src);
        res.put("des", des);
        res.put("ddate", ddate);
        res.put("price", price);
        res.put("status", "CONFIRMED");
        res.put("booking_time", new SimpleDateFormat("dd-MM-yyyy HH:mm").format(new Date()));
        reservationTable.add(res);
        return pnr;
    }

    public HashMap<String, String> getReservationByPNR(String pnr) {
        for (HashMap<String, String> r : reservationTable) {
            if (r.get("PNR").equals(pnr)) return r;
        }
        return null;
    }

    public ArrayList<HashMap<String, String>> getReservationsByAadhar(String aadhar) {
        ArrayList<HashMap<String, String>> results = new ArrayList<>();
        for (HashMap<String, String> r : reservationTable) {
            if (r.get("aadhar").equals(aadhar)) results.add(r);
        }
        return results;
    }

    // === CANCELLATION OPERATIONS ===

    public String cancelReservation(String pnr) {
        HashMap<String, String> res = getReservationByPNR(pnr);
        if (res == null) return null;

        Random random = new Random();
        String cancelNo = "CAN" + String.format("%06d", random.nextInt(1000000));

        HashMap<String, String> cancel = new HashMap<>();
        cancel.put("pnr", pnr);
        cancel.put("name", res.get("name"));
        cancel.put("cancelno", cancelNo);
        cancel.put("fcode", res.get("flightcode"));
        cancel.put("ddate", res.get("ddate"));
        cancel.put("refund", res.get("price"));
        cancel.put("cancel_time", new SimpleDateFormat("dd-MM-yyyy HH:mm").format(new Date()));
        cancelTable.add(cancel);

        // Remove from reservations
        reservationTable.removeIf(r -> r.get("PNR").equals(pnr));
        return cancelNo;
    }

    // === LOGIN ===

    public boolean validateLogin(String username, String password) {
        for (HashMap<String, String> login : loginTable) {
            if (login.get("username").equals(username) && login.get("password").equals(password)) {
                return true;
            }
        }
        return false;
    }

    // === STATS ===

    public int getTotalFlights() { return flightTable.size(); }
    public int getTotalPassengers() { return passengerTable.size(); }
    public int getTotalBookings() { return reservationTable.size(); }
    public int getTotalCancellations() { return cancelTable.size(); }
    public int getTotalCities() { return getAllCities().size(); }
}
