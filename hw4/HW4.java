package edu.monmouth.hw4;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Properties;
import java.util.Set;
import java.util.TreeSet;

import edu.monmouth.vehicle.*;

public class HW4 {

	public static void main(String[] args) {
		// 1. exactly one command line argument: the properties file name
		if (args.length != HW4Constants.NUMARGS) {
			System.err.println(HW4Constants.WRONGNUMARGS + args.length);
			System.err.println(HW4Constants.USAGE);
			System.exit(HW4Constants.ARGSERROR);
		}

		// 2. load and list the properties, then redirect STDOUT/STDERR
		Properties properties = loadProperties(args[HW4Constants.PROPERTIESFILEINDEX]);
		properties.list(System.out);
		if (redirectOutput(properties)) {
			// list again so the properties also appear in the log file
			properties.list(System.out);
		}

		// 3. verify equals(), compareTo() and hashCode() are consistent
		verifyBoats();
		verifyCars();
		verifyPlanes();

		// 4. data file name and delimiter
		String dataFileName = properties.getProperty(HW4Constants.DATAFILENAMEPROPERTY);
		if (dataFileName == null || dataFileName.isBlank()) {
			System.err.println(HW4Constants.MISSINGPROPERTY + HW4Constants.DATAFILENAMEPROPERTY);
			System.exit(HW4Constants.DATAFILEPROPERTYERROR);
		}
		String delimiter = properties.getProperty(HW4Constants.DELIMITERPROPERTY);
		if (delimiter == null || delimiter.isEmpty()) {
			System.err.println(HW4Constants.MISSINGPROPERTY + HW4Constants.DELIMITERPROPERTY);
			System.err.println(HW4Constants.DEFAULTDELIMITERMSG);
			delimiter = HW4Constants.DEFAULTDELIMITER;
		}

		// 5. read the data file, creating an object from every valid line
		List<Boat> boatsFromFile = new ArrayList<>();
		List<Car> carsFromFile = new ArrayList<>();
		List<Plane> planesFromFile = new ArrayList<>();
		readDataFile(dataFileName.trim(), delimiter, boatsFromFile, carsFromFile, planesFromFile);

		// 5-6. natural ordering (Comparable.compareTo)
		Set<Boat> boats = new TreeSet<>();
		populate(boats, boatsFromFile, "Boat TreeSet (natural ordering: length, then powerSource)");
		printSet("Boat TreeSet - ascending by length, then powerSource", boats);

		Set<Car> cars = new TreeSet<>();
		populate(cars, carsFromFile, "Car TreeSet (natural ordering: engineSize, then powerSource)");
		printSet("Car TreeSet - ascending by engineSize, then powerSource", cars);

		Set<Plane> planes = new TreeSet<>();
		populate(planes, planesFromFile, "Plane TreeSet (natural ordering: numSeat, then powerSource)");
		printSet("Plane TreeSet - ascending by numSeat, then powerSource", planes);

		// 7-10. Cars ordered descendingly by engine size only
		Set<Car> treeCarEngineSize = new TreeSet<Car>(new CarEngineSize());
		populate(treeCarEngineSize, carsFromFile, "Car TreeSet (CarEngineSize comparator)");
		printSet("Car TreeSet - descending by engineSize only (CarEngineSize)", treeCarEngineSize);

		// 11-14. Boats ordered descendingly by length only
		Set<Boat> treeBoatLength = new TreeSet<Boat>(new BoatLength());
		populate(treeBoatLength, boatsFromFile, "Boat TreeSet (BoatLength comparator)");
		printSet("Boat TreeSet - descending by length only (BoatLength)", treeBoatLength);

		// 15. Planes ordered descendingly by number of seats only
		Set<Plane> treePlaneNumSeat = new TreeSet<Plane>(new PlaneNumSeat());
		populate(treePlaneNumSeat, planesFromFile, "Plane TreeSet (PlaneNumSeat comparator)");
		printSet("Plane TreeSet - descending by numSeat only (PlaneNumSeat)", treePlaneNumSeat);
	}

	private static Properties loadProperties(String fileName) {
		Properties properties = new Properties();
		try (FileReader reader = new FileReader(fileName)) {
			properties.load(reader);
		} catch (IOException e) {
			System.err.println(HW4Constants.PROPERTIESOPENERROR + fileName + " - " + e.getMessage());
			System.exit(HW4Constants.PROPERTIESFILEERROR);
		}
		return properties;
	}

	private static boolean redirectOutput(Properties properties) {
		String stage = properties.getProperty(HW4Constants.STAGEPROPERTY);
		if (stage != null && stage.trim().equalsIgnoreCase(HW4Constants.DEVELOPMENTSTAGE)) {
			System.out.println(HW4Constants.DEVELOPMENTNOREDIRECT);
			return false;
		}

		String logFileName = properties.getProperty(HW4Constants.LOGFILENAMEPROPERTY);
		if (logFileName == null || logFileName.isBlank()) {
			System.err.println(HW4Constants.MISSINGPROPERTY + HW4Constants.LOGFILENAMEPROPERTY);
			System.err.println(HW4Constants.NOREDIRECT);
			return false;
		}

		try {
			// one stream for both so STDOUT and STDERR lines stay in order in the log
			PrintStream logStream = new PrintStream(new FileOutputStream(logFileName.trim()), true);
			System.setOut(logStream);
			System.setErr(logStream);
			return true;
		} catch (FileNotFoundException e) {
			System.err.println(HW4Constants.LOGFILEOPENERROR + logFileName + " - " + e.getMessage());
			System.err.println(HW4Constants.NOREDIRECT);
			return false;
		}
	}

	private static void verifyBoats() {
		printHeader("Verifying Boat equals(), compareTo() and hashCode()");
		try {
			Boat boat1 = new Boat(PowerTypes.GASOLINE, 100);
			Boat boat2 = new Boat(PowerTypes.GASOLINE, 100);
			Boat boat3 = new Boat(PowerTypes.FUELOIL, 100);
			System.out.println("boat1=" + boat1 + " boat2=" + boat2 + " boat3=" + boat3);
			System.out.println("boat1.equals(boat2)=" + boat1.equals(boat2) + " compareTo=" + boat1.compareTo(boat2) + " hashCodes " + boat1.hashCode() + " " + boat2.hashCode());
			System.out.println("boat1.equals(boat3)=" + boat1.equals(boat3) + " compareTo=" + boat1.compareTo(boat3) + " hashCodes " + boat1.hashCode() + " " + boat3.hashCode());
		} catch (BoatException e) {
			System.err.println("Boat creation failed: " + e.getMessage());
		} 
	}

	private static void verifyCars() {
		printHeader("Verifying Car equals(), compareTo() and hashCode()");
		try {
			Car car1 = new Car(PowerTypes.GASOLINE, 4);
			Car car2 = new Car(PowerTypes.GASOLINE, 4);
			Car car3 = new Car(PowerTypes.GASOLINE, 6);
			System.out.println("car1=" + car1 + " car2=" + car2 + " car3=" + car3);
			System.out.println("car1.equals(car2)=" + car1.equals(car2) + " compareTo=" + car1.compareTo(car2) + " hashCodes " + car1.hashCode() + " " + car2.hashCode());
			System.out.println("car1.equals(car3)=" + car1.equals(car3) + " compareTo=" + car1.compareTo(car3) + " hashCodes " + car1.hashCode() + " " + car3.hashCode());
		} catch (CarException e) {
			System.err.println("Car creation failed: " + e.getMessage());
		}
	}

	private static void verifyPlanes() {
		printHeader("Verifying Plane equals(), compareTo() and hashCode()");
		try {
			Plane plane1 = new Plane(PowerTypes.FUELOIL, 180);
			Plane plane2 = new Plane(PowerTypes.FUELOIL, 180);
			Plane plane3 = new Plane(PowerTypes.ELECTRICITY, 180);
			System.out.println("plane1=" + plane1 + " plane2=" + plane2 + " plane3=" + plane3);
			System.out.println("plane1.equals(plane2)=" + plane1.equals(plane2) + " compareTo=" + plane1.compareTo(plane2) + " hashCodes " + plane1.hashCode() + " " + plane2.hashCode());
			System.out.println("plane1.equals(plane3)=" + plane1.equals(plane3) + " compareTo=" + plane1.compareTo(plane3) + " hashCodes " + plane1.hashCode() + " " + plane3.hashCode());
		} catch (PlaneException e) {
			System.err.println("Plane creation failed: " + e.getMessage());
		}
	}

	private static void readDataFile(String fileName, String delimiter, List<Boat> boats, List<Car> cars, List<Plane> planes) {
		printHeader("Reading data file " + fileName + " (delimiter '" + delimiter + "')");
		String splitPattern = delimiter;
		int lineNumber = 0;

		try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
			String line;
			while ((line = reader.readLine()) != null) {
				lineNumber++;
				String trimmed = line.trim();
				if (trimmed.isEmpty() || trimmed.startsWith(HW4Constants.COMMENTPREFIX)) {
					System.out.println(HW4Constants.LINEPREFIX + lineNumber + ": skipped (blank or comment)");
					continue;
				}
				parseLine(trimmed, splitPattern, lineNumber, boats, cars, planes);
			}
		} catch (IOException e) {
			System.err.println(HW4Constants.DATAFILEOPENERROR + fileName + " - " + e.getMessage());
			System.exit(HW4Constants.DATAFILEERROR);
		}
		System.out.println("Valid objects created: " + boats.size() + " Boat, " + cars.size() + " Car, " + planes.size() + " Plane");
	}

	private static void parseLine(String line, String splitPattern, int lineNumber, List<Boat> boats, List<Car> cars, List<Plane> planes) {
		String prefix = HW4Constants.LINEPREFIX + lineNumber + " [" + line + "]: ";

		// limit -1 keeps trailing empty fields, so "b,," is seen as 3 fields
		String[] fields = line.split(splitPattern, -1);
		if (fields.length != HW4Constants.NUMFIELDS) {
			System.err.println(prefix + HW4Constants.WRONGNUMFIELDS + fields.length);
			return;
		}
		for (int i = 0; i < fields.length; i++) {
			fields[i] = fields[i].trim();
			if (fields[i].isEmpty()) {
				System.err.println(prefix + HW4Constants.EMPTYFIELD);
				return;
			}
		}

		PowerTypes power;
		try {
			power = PowerTypes.valueOf(fields[HW4Constants.POWERINDEX].toUpperCase());
		} catch (IllegalArgumentException e) {
			System.err.println(prefix + HW4Constants.BADPOWERTYPE + fields[HW4Constants.POWERINDEX]);
			return;
		}

		int size;
		try {
			size = Integer.parseInt(fields[HW4Constants.SIZEINDEX]);
		} catch (NumberFormatException e) {
			System.err.println(prefix + HW4Constants.BADNUMBER + fields[HW4Constants.SIZEINDEX]);
			return;
		}

		String type = fields[HW4Constants.TYPEINDEX].toLowerCase();
		try {
			switch (type) {
				case HW4Constants.BOATTYPE -> {
					Boat boat = new Boat(power, size);
					boats.add(boat);
					System.out.println(prefix + "created " + boat);
				}
				case HW4Constants.CARTYPE -> {
					Car car = new Car(power, size);
					cars.add(car);
					System.out.println(prefix + "created " + car);
				}
				case HW4Constants.PLANETYPE -> {
					Plane plane = new Plane(power, size);
					planes.add(plane);
					System.out.println(prefix + "created " + plane);
				}
				default -> System.err.println(prefix + HW4Constants.UNKNOWNTYPE + fields[HW4Constants.TYPEINDEX]);
			}
		} catch (BoatException | CarException | PlaneException e) {
			System.err.println(prefix + e.getMessage());
		}
	}

	private static <T> void populate(Set<T> set, Collection<T> objects, String description) {
		printHeader("Populating " + description);
		for (T object : objects) {
			boolean added = set.add(object);
			System.out.println("add(" + object + ") > " + (added ? "added" : "NOT added (duplicate per ordering)"));
		}
	}

	private static <E> void printSet(String title, Set<E> set) {
		printHeader(title + " - " + set.size() + " element(s)");
		for (E object : set) {
			System.out.println("  " + object);
		}
	}

	private static void printHeader(String title) {
		System.out.println();
		System.out.println("===== " + title + " =====");
	}
}
