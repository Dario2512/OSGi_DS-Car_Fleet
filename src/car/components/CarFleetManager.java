package car.components;

import org.osgi.service.component.annotations.*;

@Component(immediate = true)
public class CarFleetManager {

	@Reference
	private CarMaintenanceEngine maintenanceEngine;

	private Thread monitorThread;
	private int assessmentCount = 0;

	@Activate
	void activate() {
		System.out.println("[CarFleetManager] Fleet monitoring system initiated - Activated");
		
		monitorThread = new Thread(() -> {
			while (assessmentCount < 8) {
				try {
					System.out.println("[CarFleetManager] Starting vehicle health assessment #" + (assessmentCount + 1));
					maintenanceEngine.evaluateVehicleStatus();
					assessmentCount++;
					
					if (assessmentCount < 8) {
						Thread.sleep(5000);
					}
				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			System.out.println("[CarFleetManager] Fleet monitoring cycle completed");
		});

		monitorThread.start();
	}

	@Deactivate
	void deactivate() {
		System.out.println("[CarFleetManager] Fleet monitoring system shutdown - Deactivated");
		if (monitorThread != null) {
			monitorThread.interrupt();
		}
		System.out.println("[CarFleetManager] Total assessments performed: " + assessmentCount);
	}
}
