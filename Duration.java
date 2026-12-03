/*
 * Duration(int hours, int minutes, int seconds)
 * Duration(int totalSeconds)
 * getHours(), getMinutes(), getSeconds()
 * int getTotalSeconds()
 * Duration add(Duration other)
 * void increment(int secs)
 * boolean equals(Duration other)
 * String toString()
*/

public class Duration{
	
	private int hours;
	private int minutes;
	private int seconds; 
	private int totalSeconds;
	private int secs;
	
	public Duration(int hours, int minutes, int seconds){
		
		for(int i = 60; seconds >= i; seconds -= 60){
			minutes++;
			seconds = seconds;
		}
		
		for(int i = 60; minutes >= i; minutes -= 60){
			hours++;
			minutes = minutes;
		}
		
		this.hours = hours;
		this.minutes = minutes;
		this.seconds = seconds;
		
	}
	
	public Duration(int totalSeconds){
		
		this.totalSeconds = this.hours * 3600 + this.minutes * 60 + this.seconds;
		
	}
	
	public int getHours(){
		return this.hours;
	}
	
	public int getMinutes(){
		return minutes;
	}
	
	public int getSecond(){
		return seconds;
	}
	
	public int getTotalSeconds(){
		return totalSeconds;
	}
	
	public Duration add(Duration other){
		
		/*hours = other.hours;
		minutes = other.minutes;
		seconds = other.seconds;
		*/
		
	}
	
	public void increment(int secs){
		
		this.secs = totalSeconds;
		
	}
	
	public boolean equals(Duration other){
		
		if (totalSeconds == other.secs){
			return true;
		}
		
		return false; 
	} 
	
	public String toString(){
		
		if (minutes >= 10  && seconds >= 10){
			return hours + " :" + minutes + " :" + seconds;
		} else if (minutes >= 10 && seconds < 10){
			return hours + " :" + minutes + " : 0" + seconds;
		} else if (seconds >= 10 && minutes < 10){
			return hours + " : 0" + minutes + " :" + seconds;
		} else if (seconds < 10 && minutes < 10){
			return hours + " : 0" + minutes + " : 0" + seconds;
		}  
		
		return "idk";
	}
	
}
