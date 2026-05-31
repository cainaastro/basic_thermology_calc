package util;

public class Measures {

	public static String[] list = {"Celsius", "Fahrenheit", "Kelvin"};
	public static String[] listsign = {" ºC", " ºF", " K"};
	
	public static String getMeasure(int nc1) {
		return list[nc1 - 1];
	}
	
	public static String getSign(int nc1) {
		return listsign[nc1 - 1];
	}
	
}
