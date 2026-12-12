// CREATE DATE: 11/4/2026
// PURPOSE: Displays a menu with various options to read a given file in a given file path. 
// AUTHOR: Hobo Wizard

package college.hobowizard.studentgrade;

import java.util.Scanner;

public class MainClass {

	private static final int MAX_STUDENTS = 12;
	private static final String FILE_PATH = "grades.txt";
	
	private static final char MAX_GRADE_TOKEN = 'A';
	private static final char MIN_GRADE_TOKEN = 'B';
	private static final char FIND_NAME_TOKEN = 'C';
	private static final char SHOW_AVERAGE_TOKEN = 'D';
	private static final char SHOW_STUDENTS_TOKEN = 'E';
	private static final char QUIT_TOKEN = 'Q';
	
	private static final String MAX_GRADE_OPTION = "Show Highest Grade";
	private static final String MIN_GRADE_OPTION = "Show Lowest Grade";
	private static final String FIND_NAME_OPTION = "Find Student by Name";
	private static final String SHOW_AVERAGE_OPTION = "Show Class Average";
	private static final String SHOW_STUDENTS_OPTION = "Show All Students";
	private static final String QUIT_OPTION = "Quit";
	
	public static void main(String[] args) {
		ClassRoom room = new ClassRoom(MAX_STUDENTS);
		
		char selection = ' ';
		
		Scanner input = new Scanner(System.in);
		
		room.loadGrades(FILE_PATH);
		
		if (room.getHasFileLoaded()) {
			System.out.println("Welcome to Classroom Database.");
			System.out.println("");
			
			selection = getValidSelection(input);
			
			while (selection != QUIT_TOKEN) {
				System.out.println("");
				
				if (selection == MAX_GRADE_TOKEN) {
					int index = room.findMaxGrade();
					System.out.println("Student with highest average grade:");
					System.out.printf("%-15s%-5.1f\n", room.getNameByIndex(index), room.getGradeByIndex(index));	
				}
				else if (selection == MIN_GRADE_TOKEN) {
					int index = room.findMinGrade();
					System.out.println("Student with lowest average grade:");
					System.out.printf("%-15s%-5.1f\n", room.getNameByIndex(index), room.getGradeByIndex(index));	
				}
				else if (selection == FIND_NAME_TOKEN) {
					System.out.println("Type name to search: ");
					String name = input.next();
					int index = room.findIndexByName(name);
					
					if (index >= 0) {
						System.out.println("Student found! Here is the average grade:");
						System.out.printf("%-15s%-5.1f\n", room.getNameByIndex(index), room.getGradeByIndex(index));	
					}
					else {
						System.out.println("The name you're looking for doesn't seem to exist. Try again.");
					}
				}
				else if (selection == SHOW_AVERAGE_TOKEN) {
					System.out.printf("Average grade for all students %-5.1f\n", room.calculateClassAverage());	
				}
				else {
					System.out.println("List of all students and average grades: ");
					for (int i = 0; i < MAX_STUDENTS; i++) {
						if (room.getNameByIndex(i) != null) {
							System.out.printf("%-15s%-5.1f\n", room.getNameByIndex(i), room.getGradeByIndex(i));		
						}
					}
				}
				
				System.out.println("");
				selection = getValidSelection(input);
			}	
		}
		else {
			System.out.printf("The %s file path has failed to load. The program will now close.\n", FILE_PATH);
		}
		
		System.out.println("Classroom Database has closed.");
	}
	
	// Accepts Scanner object as a parameter
	// Initializes a local variable called sel
	// While sel is not equal to ANY of the menu tokens, display menu and prompt user for new input
	// If user input is not equal to ANY of the menu token, display an error message
	// Returns validated character input
	public static char getValidSelection(Scanner input) {
		char sel = ' ';
		while (sel != MAX_GRADE_TOKEN && sel != MIN_GRADE_TOKEN && sel != FIND_NAME_TOKEN
				&& sel != SHOW_AVERAGE_TOKEN && sel != SHOW_STUDENTS_TOKEN && sel != QUIT_TOKEN) {
			
			displayMenu();
			sel = input.next().toUpperCase().charAt(0);
			
			if (sel != MAX_GRADE_TOKEN && sel != MIN_GRADE_TOKEN && sel != FIND_NAME_TOKEN
					&& sel != SHOW_AVERAGE_TOKEN && sel != SHOW_STUDENTS_TOKEN && sel != QUIT_TOKEN) {
				System.out.println("Invalid input. Please refer to the menu for available options.");
			}
		}
		return sel;
	}
	
	// Displays menu header
	// Displays all 6 options for the user to input using named constants
	public static void displayMenu() {
		System.out.println("--==- Classroom Database Menu -==--");
		System.out.printf("%s) %-25s\n", MAX_GRADE_TOKEN, MAX_GRADE_OPTION);
		System.out.printf("%s) %-25s\n", MIN_GRADE_TOKEN, MIN_GRADE_OPTION);
		System.out.printf("%s) %-25s\n", FIND_NAME_TOKEN, FIND_NAME_OPTION);
		System.out.printf("%s) %-25s\n", SHOW_AVERAGE_TOKEN, SHOW_AVERAGE_OPTION);
		System.out.printf("%s) %-25s\n", SHOW_STUDENTS_TOKEN, SHOW_STUDENTS_OPTION);
		System.out.printf("%s) %-25s\n", QUIT_TOKEN, QUIT_OPTION);
		System.out.println("Enter selection: ");
	}

}
