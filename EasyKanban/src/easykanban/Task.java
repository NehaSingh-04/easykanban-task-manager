/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package easykanban;

import java.util.ArrayList;
import java.util.List;

class Task {

    private String taskName; // Stores the name of the task
    private int taskNumber; // Stores the task number
    private String taskDescription; // Stores the description of the task
    private String developerDetails; // Stores the details of the developer
    private int taskDuration; // Stores the duration of the task in hours
    private String taskStatus; // Stores the status of the task
    private String taskID; // Stores the unique ID of the task

    private static String firstName, lastName, username, password; // Declare user information variables
    public static List<Task> tasks = new ArrayList<>(); // Initialize list to store tasks
    public static List<String> developers = new ArrayList<>(); // Initialize list to store developer names
    public static List<String> taskNames = new ArrayList<>(); // Initialize list to store task names
    public static List<String> taskIDs = new ArrayList<>(); // Initialize list to store task IDs
    public static List<Integer> taskDurations = new ArrayList<>(); // Initialize list to store task durations
    public static List<String> taskStatuses = new ArrayList<>(); // Initialize list to store task statuses

    public Task(String taskName, int taskNumber, String taskDescription, String developerDetails, int taskDuration, String taskStatus) {
        this.taskName = taskName; // Initializes taskName with the provided value
        this.taskNumber = taskNumber; // Initializes taskNumber with the provided value
        this.taskDescription = taskDescription; // Initializes taskDescription with the provided value
        this.developerDetails = developerDetails; // Initializes developerDetails with the provided value
        this.taskDuration = taskDuration; // Initializes taskDuration with the provided value
        this.taskStatus = taskStatus; // Initializes taskStatus with the provided value
        this.taskID = createTaskID(); // Generates and initializes taskID by calling createTaskID method
    }

    public boolean checkTaskDescription() {
        return taskDescription.length() <= 50; // Checks if the task description length is less than or equal to 50 characters
    }

    public String createTaskID() {
        String firstTwoLetters = taskName.substring(0, 2).toUpperCase(); // Extracts the first two letters of taskName and converts to uppercase
        String firstName = developerDetails.split(" ")[0]; // Extracts the first name from developerDetails
        String lastThreeLetters = firstName.substring(Math.max(firstName.length() - 3, 0)).toUpperCase(); // Extracts the last three letters of first name and converts to uppercase
        return firstTwoLetters + ":" + taskNumber + ":" + lastThreeLetters; // Concatenates parts to form the taskID
    }

    public String printTaskDetails() {
        return "Task Status: " + taskStatus + "\n" // Returns a string containing taskStatus
                + "Developer Details: " + developerDetails + "\n" // Appends developerDetails to the string
                + "Task Number: " + taskNumber + "\n" // Appends taskNumber to the string
                + "Task Name: " + taskName + "\n" // Appends taskName to the string
                + "Task Description: " + taskDescription + "\n" // Appends taskDescription to the string
                + "Task ID: " + taskID + "\n" // Appends taskID to the string
                + "Duration: " + taskDuration + " hours"; // Appends taskDuration to the string
    }

    public String getTaskID() {
        return taskID; // Returns the taskID
    }

}
