/*
 * Elevator(int topFloor)
 * getCurrentFloor(), getFloorsTravelled()
 * boolean goTo(int floor)
 * String toString()
*/ 

public class Elevator{
	
	private int topFloor;
	private int floor;
	
	
	public Elevator(int topFloor){
		
		this.topFloor = topFloor;
		floor = 1;
		
	}
	
	public int getCurrentFloor(){
		return floor;
	}
	
	public int getFloorsTravelled(){
		
	}

}
