package car.components;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;

import car.api.MaintenanceStrategy;

@Component(service = MaintenanceStrategy.class)
public class PreventiveMaintenance implements MaintenanceStrategy{

	@Activate
    void activate() {
        System.out.println("[PreventiveMaintenance] Routine maintenance service ready - Activated");
    }

    @Deactivate
    void deactivate() {
        System.out.println("[PreventiveMaintenance] Routine maintenance service stopped - Deactivated");
    }

	@Override
	public String getStrategyType() {
		return "Preventive Care";
	}

	@Override
	public int getPriorityLevel() {
		return 1; // lower priority
	}

	@Override
	public boolean shouldExecute(int fuelLevel, int engineTemp, int mileage, boolean checkEngineLight) {
		// Execute preventive maintenance every 5000 miles or when fuel is low
		return (mileage % 5000 < 100) || (fuelLevel < 50);
	}

	@Override
	public void executeMaintenance(int fuelLevel, int engineTemp, int mileage, boolean checkEngineLight) {
		System.out.println("[PreventiveMaintenance] Performing routine vehicle check...");
		System.out.println("  - Oil and filter inspection");
		System.out.println("  - Tire pressure check");
		System.out.println("  - Brake pad inspection");
		System.out.println("  - Fluid level verification");
		
		if (fuelLevel < 25) {
			System.out.println("  - Recommendation: Refuel soon");
		}
		if (engineTemp > 110) {
			System.out.println("  - Recommendation: Check cooling system");
		}
		System.out.println("[PreventiveMaintenance] Routine maintenance completed");
	}
}
