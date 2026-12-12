package college.hobowizard.studentgrade;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ClassRoom {
	private static final int NULL_NUMBER = -1;
	private static final double FINAL_WEIGHT_MULTIPLIER = 6.5f;
	private static final double TOTAL_GRADE_DIVIDER = 12.5f;
	
	private String nameOfCourse;
	private String[] names;
	private double[] totalGrades;
	private int numStudents;
	private boolean hasFileLoaded;
	
	// Base constructor for ClassRoom class
	// Accepts integer as the maximum array length
	// Initializes names and totalGrades to a length of the given int value
	// Loops through each value in totalGrades and sets it to NULL_NUMBER
	public ClassRoom(int maxNumStudents) {
		names = new String[maxNumStudents];
		
		totalGrades = new double[maxNumStudents];
		for (int i = 0; i < totalGrades.length; i++) {
			totalGrades[i] = NULL_NUMBER;
		}
		
	}
	
	// Accepts a file path as a String
	// Tries to start a FileInputStream using the given path
	// If true:
	//		Initialize a Scanner object using the FileInputStream object
	//		Sets nameOfCourse to the first line of the file
	//		While file.hasNext() is true:
	//			Saves first field to a local String called name
	//			Initializes a double array called grades set to size 7
	//			Loops through the double array and assigns each index the value of file.nextDouble()
	// 			Calls addStudent using name and the grades local variables as parameters
	// If false:
	//		Sets hasFileLoaded to false
	public void loadGrades(String path) {
		try {
			FileInputStream stream = new FileInputStream(path);
			hasFileLoaded = true;
			
			Scanner input = new Scanner(stream);
			
			nameOfCourse = input.nextLine();
			
			while (input.hasNext() && numStudents < names.length) {
				String name = input.next();
				
				double[] grades = new double[7];
				for (int i = 0; i < grades.length; i++) {
					grades[i] = input.nextDouble();
				}
				
				addStudent(name, grades);
			}
			
			input.close();
		} catch (FileNotFoundException e) {
			hasFileLoaded = false;
		}
	}
	
	// Loops through totalGrades array
	// Returns index associated with the HIGHEST value
	public int findMaxGrade() {
		int maxIndex = 0;
		for (int i = 0; i < totalGrades.length; i++) {
			if (totalGrades[maxIndex] < totalGrades[i]) {
				maxIndex = i;
			}
		}
		return maxIndex;
	}
	
	// Loops through totalGrades array
	// Returns index associated with the LOWEST value
	public int findMinGrade() {
		int minIndex = 0;
		for (int i = 0; i < totalGrades.length; i++) {
			if (totalGrades[minIndex] > totalGrades[i] && totalGrades[i] >= 0) {
				minIndex = i;
			}
		}
		return minIndex;
	}
	
	// Accepts an integer as an Index
	// Returns the name of the student associated with the given Index
	public String getNameByIndex(int index) {
		return names[index];
	}
	
	// Accepts an integer as an Index
	// Returns the average grade of the student associated with the given Index
	public double getGradeByIndex(int index) {
		return totalGrades[index];
	}

	// Accepts a String called name
	// Loops through names array and checks if any index is equal to given name parameter
	// If so, returns the index. If not, returns -1
	public int findIndexByName(String name) {
		int index = -1;
		for (int i = 0; i < names.length; i++) {
			if (names[i] != null) {
				if (name.toUpperCase().equals(names[i].toUpperCase())) {
					index = i;
				}	
			}
		}
		
		return index;
	}
	
	// Loops through the total grades array
	// Adds any positive value to a local double variable
	// Adds 1 to a local integer variable every time a value is added to the double variable
	// Returns total positive grades divided by total number of values that are positive
	public double calculateClassAverage() { 
		double average = 0;
		double totalValues = 0;
		
		for (int i = 0; i < totalGrades.length; i++) {
			if (totalGrades[i] >= 0) {
				average += totalGrades[i];
				totalValues++;
			}
		}
		
		return average / totalValues;
	}
	
	// Returns hasFileLoaded
	public boolean getHasFileLoaded() {
		return hasFileLoaded;
	}
	
	// Accepts a String for student name and a double array for student grades
	// Checks if number of students added is higher than the student arrays can hold
	// If true:
	//		Loops through the studentGrades array 
	//		Calculates the weighted average of a students grades
	//		Sets the current students name to given name
	//		Sets the current students average grade to the average calculated in the loop
	//		Adds 1 to the current student index
	private void addStudent(String studentName, double[] studentGrades) {
		if (numStudents < names.length) {
			double totalGrade = 0;
			for (int i = 0; i < studentGrades.length; i++) {				
				if (i < 6) {
					totalGrade += studentGrades[i];
				}
				else {
					totalGrade += studentGrades[i] * FINAL_WEIGHT_MULTIPLIER;
				}
			}
			totalGrade /= TOTAL_GRADE_DIVIDER;
			
			names[numStudents] = studentName;
			totalGrades[numStudents] = totalGrade;
			numStudents++;
		}
	}
}
