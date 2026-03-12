import java.sql.Time;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;

enum SeatType {
    REGULAR,
    ACCESSIBLE,
    EMERGENCY_EXIT,
    EXTRA_LEG_ROOM
}

enum AccountStatus {
    ACTIVE,
    CLOSED,
    CANCELED,
    BLACKLISTED,
    BLOCKED
}
enum FlightStatus {
    ACTIVE,
    SCHEDULED,
    DELAYED,
    DEPARTED,
    LANDED,
    IN_AIR,
    ARRIVED,
    CANCELLED,
    DIVERTED,
    UNKNOWN
}
enum PaymentStatus {
    UNPAID,
    PENDING,
    COMPLETED,
    FILLED,
    DECLINED,
    CANCELLED,
    ABANDONED,
    SETTLING,
    SETTLED,
    REFUNDED
}

enum ReservationStatus {
    REQUESTED,
    PENDING,
    CONFIRMED,
    CHECKED_IN,
    CANCELLED,
    ABANDONED
}

enum SeatClass {
    ECONOMY,
    ECONOMY_PLUS,
    PREFERRED_ECONOMY,
    BUSINESS,
    FIRST_CLASS
}


class Address {
    private String streetAddress;
    private String city;
    private String zipcode;
    private String country;


  Address(String streetAddress,String city, String
            zipcode,String country){
        this.streetAddress=streetAddress;
        this.city=city;
        this.zipcode=zipcode;
        this.country=country;
    }
    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getZipcode() {
        return zipcode;
    }

    public void setZipcode(String zipcode) {
        this.zipcode = zipcode;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getStreetAddress() {
        return streetAddress;
    }

    public void setStreetAddress(String streetAddress) {
        this.streetAddress = streetAddress;
    }



}

public class Flight {
    private String flightNumber;
    private Airport departure;
    private Airport arrival;
    private int durationInMinutes;
    private List<WeeklySchedule> weeklySchedules = new ArrayList<>();
    private List<CustomSchedule> customSchedules = new ArrayList<>();
    private List<Flightinstance> flightInstances = new ArrayList<>();
}
   class WeeklySchedule {
    private int dayOfWeek;
    private Time departureTime;

     WeeklySchedule(int dayOfWeek,Time departureTime){
        this.dayOfWeek=dayOfWeek;
        this.departureTime=departureTime;
    }

    public Time getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(Time depatureTime) {
        this.departureTime = depatureTime;
    }

    public int getDayOfWeek() {
        return dayOfWeek;
    }

    public void setDayOfWeek(int dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
    }
}

  class CustomSchedule {
    private Date customDate;
    private Time departureTime;

    CustomSchedule(Date customDate, Time departureTime){
        this.customDate=customDate;
        this.departureTime=departureTime;
    }

    public void setCustomDate(Date customDate) {
        this.customDate = customDate;
    }
    public void setDepartureTime(Time departureTime){
        this.departureTime=departureTime;
    }

    public Date getCustomDate() {
        return customDate;
    }
    public Time  getDepartureTime() {
        return departureTime;
    }
}

class Airport{
    private String name;
    private Address address;
    private String code;
    private List<Flight> flights=new ArrayList<>();
    Airport(String name, Address address, String code){
        this.name=name;
        this.address=address;
        this.code=code;
    }

    public void setName(String name) {
        this.name = name;
    }
    public String getName(){
        return name;
    }
    public List<Flight> getFlights() {
        return flights;
    }

    public void addFlight(Flight flight){
        flights.add(flight);
    }

    public void removeFlight(Flight flight){
        flights.remove(flight);
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }
}


