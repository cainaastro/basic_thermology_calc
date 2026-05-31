package util;

public class Conversions {

	public double getResult(double value, int nc1, double nc2) {
		
		double baseCelsius;
		
		if(nc1 == 2) {
			 baseCelsius = (value - 32) / 1.8;
		
		}
		else if(nc1 == 3) {
			 baseCelsius = value - 273.15;
		}
		else {
			 baseCelsius = value;
		}
		
		if (nc2 == 2) {
			return (baseCelsius * 1.8) + 32;
		}
		else if (nc2 == 3) {
			return baseCelsius + 273.15;
		}
		else {
			return baseCelsius;
		}
		
	}
	
}
