import java.sql.Time;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;

public class Flightinstance {
  private Time departureTime;
  private String gate;
  private FlightStatus status;


  public Flightinstance(Time departureTime, String gate, FlightStatus status){
      this.departureTime=departureTime;
      this.gate=gate;
      this.status=status;
  }
  public void updateStatus(FlightStatus status){
      this.status=status;
  }
  public boolean cancel(){
      updateStatus(Status CANCELLED);
      return false;
  }
}
