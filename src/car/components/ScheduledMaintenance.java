package car.components;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;

import car.api.MaintenanceStrategy;

@Component(service = MaintenanceStrategy.class)
public class ScheduledMaintenance implements MaintenanceStrategy {
	
	@Activate
    void activate() {
        System.out.println("[ScheduledMaintenance] Scheduled service appointments ready - Activated");
    }

    @Deactivate
    void deactivate() {
        System.out.println("[ScheduledMaintenance] Scheduled service appointments stopped - Deactivated");
    }

	@Override
	public String getStrategyType() {
		return "Scheduled Service";
	}

	@Override
	public int getPriorityLevel() {
		return 2; // Bigger priority than preventive maintenance
	}

	@Override
	public boolean shouldExecute(int fuelLevel, int engineTemp, int mileage, boolean checkEngineLight) {
		return (mileage % 10000 < 100) || checkEngineLight || engineTemp > 115;
	}

	@Override
	public void executeMaintenance(int fuelLevel, int engineTemp, int mileage, boolean checkEngineLight) {
		System.out.println("[ScheduledMaintenance] Performing comprehensive service...");
		System.out.println("  - Full diagnostic scan");
		System.out.println("  - Engine performance analysis");
		System.out.println("  - Transmission fluid check");
		System.out.println("  - Emission system inspection");
		
		if (checkEngineLight) {
			System.out.println("  - URGENT: Check engine light diagnosis required");
			System.out.println("  - Reading diagnostic trouble codes");
			System.out.println("  - Scheduling service center visit");
		}
		
		if (mileage % 10000 < 100) {
			System.out.println("  - Major service interval reached");
			System.out.println("  - Timing belt inspection");
			System.out.println("  - Spark plug replacement check");
		}
		
		System.out.println("[ScheduledMaintenance] Comprehensive service completed");
	}
}
