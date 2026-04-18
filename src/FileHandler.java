import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Can do this last. I want to make the program first.
 * @author Mark
 *
 */
public class FileHandler {
	String surveyFile;
	FileWriter fileOutput;
	PrintWriter printWriter;
	/**
	 * FileHandler() constructor needs to create a csv file called survey_results.csv and create a header for the
	 * csv file
	 * 		i. Header:
	 * 			1. DateTime,FirstName,LastName,PhoneNumber,Email,Sex,Water,Meals,Wheat,Sugar,Dairy,Miles,Weight
	 * 		ii. See example in the survey_results_EXAMPLE.csv
	 */
	FileHandler(){
		File surveyResults = new File("survey_results.csv");
		try {
			surveyResults.createNewFile();
			PrintWriter surveyWriter = new PrintWriter(new FileWriter(surveyResults, true));
			surveyWriter.println("DateTime,FirstName,LastName,PhoneNumber,Email,Sex,Water,Meals,Wheat,Sugar,Dairy,Miles,Weight");
		}
		
		catch(IOException e) {
			System.out.println("File not found");
		}
	}
	
	public static void writeResults(String surveyData) {
		File surveyResults = new File("survey_results.csv");
		try {
			surveyResults.createNewFile();
			PrintWriter surveyWriter = new PrintWriter(new FileWriter(surveyResults, true));
			surveyWriter.println(surveyData);
			surveyWriter.close();
			
		}
		catch(IOException e) {
			System.out.println("File not found");
		}
	}
	
}
