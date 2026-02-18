package calendario;

import java.time.LocalTime;
// hola
public class Event {
	private String name;
	private int length;
	private LocalTime start;
	private LocalTime end;
	
	public Event(String pName, LocalTime pStart, LocalTime pEnd) {
		this.name = pName;
		this.length = pEnd.getMinute() - pStart.getMinute();
		this.start = pStart;
		this.end = pEnd;
	}
}
