package car.components;

import java.util.Random;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;

import car.api.CarStatusSensor;

@Component(service = CarStatusSensor.class)
public class CarStatusSensorService implements CarStatusSensor{

	 private final Random random = new Random();
	 private int kilometers = 45000;

	 @Activate
	 void activate() {
		 	System.out.println("[CarStatusSensorService] Vehicle diagnostics system online - Activated");
	 }

	@Deactivate
	void deactivate() {
		System.out.println("[CarStatusSensorService] Vehicle diagnostics system offline - Deactivated");
	}

	public int getFuelLevel() {
		int value = random.nextInt(101);
		System.out.println("[CarStatusSensorService] Fuel level: " + value + "%");
		return value;
	}
	
	public int getEngineTemperature() {
		int temp = 85 + random.nextInt(40);
		System.out.println("[CarStatusSensorService] Engine temperature: " + temp + "°C");
		return temp;
	}
	
	public int getMileage() {
		kilometers += random.nextInt(15000); 
		System.out.println("[CarStatusSensorService] Current mileage: " + kilometers + " km");
		return kilometers;
	}
	
	public boolean isCheckEngineLightOn() {
		boolean lightOn = random.nextInt(100) < 15;
		System.out.println("[CarStatusSensorService] Check engine light: " + (lightOn ? "ON" : "OFF"));
		return lightOn;
	}
}
