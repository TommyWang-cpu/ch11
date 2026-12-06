/*
 * Elevator(int topFloor)
 * getCurrentFloor(), getFloorsTravelled()
 * boolean goTo(int floor)
 * String toString()
*/ 

public class Elevator {

    private int topFloor;
    private int currentFloor;
    private int floorsTravelled;

    public Elevator(int topFloor) {
        this.topFloor = topFloor;
        this.currentFloor = 1;
        this.floorsTravelled = 0;
    }

    public int getCurrentFloor() {
        return currentFloor;
    }

    public int getFloorsTravelled() {
        return floorsTravelled;
    }

    public boolean goTo(int floor) {
		
        if (floor < 1 || floor > topFloor || floor == currentFloor) {
            return false;
        }
        
        floorsTravelled += Math.abs(floor - currentFloor);
        currentFloor = floor;
        return true;
    }

    public String toString() {
        return "Floor " + currentFloor + " of " + topFloor;
    }
}
