package calendario;

import java.util.ArrayList;
import java.util.Date;
// da
public class Day {
	private Date day;
	private String dayOfTheWeek;
	private ArrayList<Event> events;
	
	public Day(Date day, String dayOfTheWeek) {
		this.day = day;
		this.dayOfTheWeek = dayOfTheWeek;
		this.events = new ArrayList<Event>();
	}
	
	public void addEvent(Event newEvent) {
		this.events.add(newEvent);
	}
	
}
