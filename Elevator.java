/*
 * Elevator(int topFloor)
 * getCurrentFloor(), getFloorsTravelled()
 * boolean goTo(int floor)
 * String toString()
*/ 

public class Elevator{
	
	private int topFloor;
	private int floor;
	private int currentFloor;
	private int floorTravelled;
	
	
	public Elevator(int topFloor){
		
		this.topFloor = topFloor;
		floor = 12;
		currentFloor = 1;
		floorTravelled = 0;
		
	}
	
	public int getCurrentFloor(){
		return currentFloor;
	}
	
	public int getFloorsTravelled(){
		return floorTravelled;
	}
	
	public boolean goTo(int floor){
		
		if (currentFloor != floor && floor < topFloor && floor > 0){
			return true;
			currentFloor = floor;
		}
		
		return false;
	}
	
	String toString(){
		return "Floor" + currentFloor + "of" + floor;
	}

}
