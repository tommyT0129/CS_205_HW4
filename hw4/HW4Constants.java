package edu.monmouth.hw4;

public class HW4Constants {

	private HW4Constants() {
	}

	// command line
	public static final int NUMARGS = 1;
	public static final int PROPERTIESFILEINDEX = 0;

	// exit codes
	public static final int ARGSERROR = 1;
	public static final int PROPERTIESFILEERROR = 2;
	public static final int DATAFILEPROPERTYERROR = 3;
	public static final int DATAFILEERROR = 4;

	// property names
	public static final String LOGFILENAMEPROPERTY = "LogFileName";
	public static final String DATAFILENAMEPROPERTY = "DataFileName";
	public static final String DELIMITERPROPERTY = "Delimiter";
	public static final String STAGEPROPERTY = "Stage";
	public static final String DEVELOPMENTSTAGE = "development";
	public static final String DEFAULTDELIMITER = ",";

	// data file layout: type<delim>powerSource<delim>size
	public static final int NUMFIELDS = 3;
	public static final int TYPEINDEX = 0;
	public static final int POWERINDEX = 1;
	public static final int SIZEINDEX = 2;
	public static final String COMMENTPREFIX = "#";
	public static final String BOATTYPE = "b";
	public static final String CARTYPE = "c";
	public static final String PLANETYPE = "p";

	// messages
	public static final String USAGE = "Usage: java edu.monmouth.hw4.HW4 <propertiesFile>";
	public static final String WRONGNUMARGS = "Expected " + NUMARGS + " command line argument but received: ";
	public static final String PROPERTIESOPENERROR = "Unable to open properties file: ";
	public static final String MISSINGPROPERTY = "Property not found in properties file: ";
	public static final String NOREDIRECT = "STDOUT and STDERR will not be redirected; output stays on the console";
	public static final String DEVELOPMENTNOREDIRECT = "Stage is '" + DEVELOPMENTSTAGE + "': " + NOREDIRECT;
	public static final String LOGFILEOPENERROR = "Unable to open log file: ";
	public static final String DEFAULTDELIMITERMSG = "Using default delimiter: " + DEFAULTDELIMITER;
	public static final String DATAFILEOPENERROR = "Unable to read data file: ";
	public static final String LINEPREFIX = "Line ";
	public static final String WRONGNUMFIELDS = "expected " + NUMFIELDS + " fields but found ";
	public static final String EMPTYFIELD = "field must not be empty";
	public static final String BADPOWERTYPE = "invalid power type: ";
	public static final String BADNUMBER = "invalid number: ";
	public static final String UNKNOWNTYPE = "unknown vehicle type: ";
}
