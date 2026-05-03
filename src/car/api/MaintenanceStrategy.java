package car.api;

public interface MaintenanceStrategy {
	 String getStrategyType();
	 int getPriorityLevel();
	 boolean shouldExecute(int fuelLevel, int engineTemp, int mileage, boolean checkEngineLight);
	 void executeMaintenance(int fuelLevel, int engineTemp, int mileage, boolean checkEngineLight);
}
