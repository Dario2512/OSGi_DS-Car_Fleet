package car.api;

public interface CarStatusSensor {
	int getFuelLevel();
	int getEngineTemperature();
	int getMileage();
	boolean isCheckEngineLightOn();
}
