package car.components;

import java.util.concurrent.CopyOnWriteArrayList;
import java.util.Comparator;

import org.osgi.service.component.annotations.*;

import car.api.CarStatusSensor;
import car.api.MaintenanceStrategy;

@Component(service = CarMaintenanceEngine.class)
public class CarMaintenanceEngine {
	
	@Reference
	private CarStatusSensor sensor;
	
	private final CopyOnWriteArrayList<MaintenanceStrategy> strategies = new CopyOnWriteArrayList<>();

	@Reference(
	  service = MaintenanceStrategy.class,
	  cardinality = ReferenceCardinality.MULTIPLE,
	  policy = ReferencePolicy.DYNAMIC,
	  unbind = "removeStrategy"
	)
	void addStrategy(MaintenanceStrategy s) {
	  strategies.addIfAbsent(s);
	  System.out.println("[CarMaintenanceEngine] + registered " + s.getStrategyType() + " (priority: " + s.getPriorityLevel() + " - higher number first)");
	}

	void removeStrategy(MaintenanceStrategy s) {
	  strategies.remove(s);
	  System.out.println("[CarMaintenanceEngine] - unregistered " + s.getStrategyType());
	}

	@Activate
    void activate() {
        System.out.println("[CarMaintenanceEngine] Vehicle maintenance coordinator online - Activated");
    }

    @Deactivate
    void deactivate() {
        System.out.println("[CarMaintenanceEngine] Vehicle maintenance coordinator offline - Deactivated");
    }

    @Modified
    void modified() {
        System.out.println("[CarMaintenanceEngine] Maintenance configuration updated");
    }
    
    public void evaluateVehicleStatus() {
        System.out.println("\n=== VEHICLE HEALTH ASSESSMENT ===");
        
        // Collect all vehicle data
        int fuelLevel = sensor.getFuelLevel();
        int engineTemp = sensor.getEngineTemperature();
        int mileage = sensor.getMileage();
        boolean checkEngineLight = sensor.isCheckEngineLightOn();
        
        System.out.println("Vehicle Status Summary:");
        System.out.println("  Fuel: " + fuelLevel + "% | Temp: " + engineTemp + "°C | Mileage: " + mileage + " | Check Engine: " + (checkEngineLight ? "ON" : "OFF"));
        
        if (strategies.isEmpty()) {
            System.out.println(" No maintenance strategies available!");
            return;
        }
        
        // Sort strategies by priority (highest number first)
        strategies.stream()
            .sorted(Comparator.comparingInt(MaintenanceStrategy::getPriorityLevel).reversed())
            .forEach(strategy -> {
                if (strategy.shouldExecute(fuelLevel, engineTemp, mileage, checkEngineLight)) {
                    System.out.println("-> Executing: " + strategy.getStrategyType());
                    strategy.executeMaintenance(fuelLevel, engineTemp, mileage, checkEngineLight);
                } else {
                    System.out.println("-> Skipping: " + strategy.getStrategyType() + " (conditions not met)");
                }
            });
        
        System.out.println("=== ASSESSMENT COMPLETE ===\n");
    }
}
