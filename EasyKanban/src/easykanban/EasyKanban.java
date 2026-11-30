package easykanban;

import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class EasyKanban {

    private static String firstName, lastName, username, password; // Declare user information variables
    public static List<Task> tasks = new ArrayList<>(); // Initialize list to store tasks
    public static List<String> developers = new ArrayList<>(); // Initialize list to store developer names
    public static List<String> taskNames = new ArrayList<>(); // Initialize list to store task names
    public static List<String> taskIDs = new ArrayList<>(); // Initialize list to store task IDs
    public static List<Integer> taskDurations = new ArrayList<>(); // Initialize list to store task durations
    public static List<String> taskStatuses = new ArrayList<>(); // Initialize list to store task statuses

    public static void main(String[] args) // Main method
    {
        //registerUser(); // Call registerUser method
        //if (loginUser()) // Check if login is successful
        {
            JOptionPane.showMessageDialog(null, "Welcome to EasyKanban", "Welcome", JOptionPane.INFORMATION_MESSAGE);
            while (true) // Infinite loop to show menu
            {
                showMenu(); // Call showMenu method
            }
        }
    }

    /*public static void registerUser() // Method to register user
    {
        boolean userCheck = false; // Initialize userCheck flag
        boolean passCheck = false; // Initialize passCheck flag

        JOptionPane.showMessageDialog(null, "Welcome to user Registration.", "Registration", JOptionPane.INFORMATION_MESSAGE); 

        firstName = JOptionPane.showInputDialog("Enter your first name:"); // Get first name
        lastName = JOptionPane.showInputDialog("Enter your last name:"); // Get last name

        while (!userCheck) // Loop until a valid username is entered
        {
            username = JOptionPane.showInputDialog("Enter a username:"); // Get username
            if (checkUserName()) // Check if username is valid
            {
                JOptionPane.showMessageDialog(null, "Username successfully captured", "Success", JOptionPane.INFORMATION_MESSAGE); 
                userCheck = true; // Set userCheck flag to true
            } else // If username is not valid
            {
                JOptionPane.showMessageDialog(null, "Username is not correctly formatted, please ensure the username contains an underscore and is no longer than 5 characters in length.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        while (!passCheck) // Loop until a valid password is entered
        {
            password = JOptionPane.showInputDialog("Enter a password:"); // Get password
            if (checkPasswordComplexity()) // Check if password is valid
            {
                JOptionPane.showMessageDialog(null, "Password successfully captured", "Success", JOptionPane.INFORMATION_MESSAGE); 
                passCheck = true; // Set passCheck flag to true
            } else // If password is not valid
            {
                JOptionPane.showMessageDialog(null, "Password is not correctly formatted, please ensure that the password contains at least 8 characters, a capital letter, a number, and a special character.", "Error", JOptionPane.ERROR_MESSAGE); 
            }
        }

        JOptionPane.showMessageDialog(null, "Your account was successfully captured.", "Success", JOptionPane.INFORMATION_MESSAGE); 
    }

    public static boolean checkUserName() // Method to check if username is valid
    {
        return username.length() <= 5 && username.contains("_"); 
    }

    public static boolean checkPasswordComplexity() // Method to check if password is valid
    {
        return password.length() >= 8 && password.matches(".*[A-Z].*") && password.matches(".*\\d.*") && password.matches(".*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\/,.<>\\/?].*"); // Return true if password is valid
    }

    public static boolean loginUser() // Method to login user
    {
        JOptionPane.showMessageDialog(null, "Welcome to login!", "Login", JOptionPane.INFORMATION_MESSAGE); 
        while (true) // Loop until a successful login
        {
            String inputUsername = JOptionPane.showInputDialog("Enter your username:"); // Get username
            String inputPassword = JOptionPane.showInputDialog("Enter your password:"); // Get password

            if (confirmLogin(inputUsername, inputPassword)) // Check if login credentials are correct
            {
                return true; // Return true if login is successful
            } else // If login credentials are incorrect
            {
                JOptionPane.showMessageDialog(null, "Username or password incorrect, please try again.", "Error", JOptionPane.ERROR_MESSAGE); 
            }
        }
    }
    
    public static boolean confirmLogin(String inputUsername, String inputPassword) // Method to confirm login
    {
        if (inputUsername.equals(username) && inputPassword.equals(password)) // Check if input credentials match registered credentials
        {
            JOptionPane.showMessageDialog(null, "Welcome " + firstName + ", " + lastName + "! It's great to see you again.", "Login Successful", JOptionPane.INFORMATION_MESSAGE); 
            return true; // Return true if login is successful
        } else // If credentials do not match
        {
            return false; // Return false if login is not successful
        }
    }
     */
    public static void showMenu() // Method to show menu
    {
        String[] options = {"1. Add tasks", "2. Show report", "3. Display tasks with status Done", "4. Display task with longest duration", "5. Search for a task", "6. Search tasks assigned to a developer", "7. Delete a task", "8. Quit"}; // Menu options
        String input; // Variable to store user input
        int choice = -1; // Initialize choice variable

        while (choice == -1) // Loop until a valid option is selected
        {
            input = JOptionPane.showInputDialog("Choose an option:\n" + String.join("\n", options)); // Get user input
            try // Try block to handle invalid input
            {
                choice = Integer.parseInt(input); // Parse input to integer
                switch (choice) // Switch case for menu options
                {
                    case 1: // Option 1: Add tasks
                        addTasks(); // Call addTasks method
                        break;
                    case 2: // Option 2: Show report
                        displayReport(); // Call displayReport method
                        break;
                    case 3: // Option 3: Display tasks with status Done
                        displayDoneTasks(); // Call displayDoneTasks method
                        break;
                    case 4: // Option 4: Display task with longest duration
                        displayTaskLongestDuration(); // Call displayTaskLongestDuration method
                        break;
                    case 5: // Option 5: Search for a task
                        searchTask(); // Call searchTask method
                        break;
                    case 6: // Option 6: Search tasks assigned to a developer
                        searchTasksByDeveloper(); // Call searchTasksByDeveloper method
                        break;
                    case 7: // Option 7: Delete a task
                        deleteTask(); // Call deleteTask method
                        break;
                    case 8: // Option 8: Quit
                        JOptionPane.showMessageDialog(null, "Exiting the application...", "Goodbye", JOptionPane.INFORMATION_MESSAGE);
                        System.exit(0); // Exit the application
                        break;
                    default: // Default case for invalid option
                        JOptionPane.showMessageDialog(null, "Invalid option, please try again.", "Error", JOptionPane.ERROR_MESSAGE);
                        choice = -1; // Reset choice variable
                        break;
                }
            } catch (NumberFormatException e) // Catch block for invalid input
            {
                JOptionPane.showMessageDialog(null, "Invalid input. Please enter a numeric value corresponding to the menu option.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void addTasks() // Method to add tasks
    {
        int numTasks; // Variable to store number of tasks
        while (true) // Loop until a valid number of tasks is entered
        {
            try // Try block to handle invalid input
            {
                numTasks = Integer.parseInt(JOptionPane.showInputDialog("Enter the number of tasks you wish to add:")); // Get number of tasks
                break; // Break the loop if input is valid
            } catch (NumberFormatException e) // Catch block for invalid input
            {
                JOptionPane.showMessageDialog(null, "Invalid input. Please enter a numeric value for the number of tasks.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        for (int i = 0; i < numTasks; i++) // Loop to add tasks
        {
            String taskName = ""; // Variable to store task name
            while (taskName.trim().isEmpty()) { // Loop until a non-empty task name is entered
                taskName = JOptionPane.showInputDialog("Enter task name:");
                if (taskName == null) { // User pressed cancel
                    return; // Exit method if user cancels
                }
            }
            taskNames.add(taskName); // Add task name to list

            String taskDescription = JOptionPane.showInputDialog("Enter task description:");

            String developerDetails = ""; // Variable to store developer details
            while (developerDetails.trim().isEmpty()) { // Loop until non-empty developer details are entered
                developerDetails = JOptionPane.showInputDialog("Enter developer details (first and last name):");
                if (developerDetails == null) { // User pressed cancel
                    return; // Exit method if user cancels
                }
            }
            developers.add(developerDetails); // Add developer details to list

            int taskDuration = 0; // Variable to store task duration
            while (taskDuration <= 0) { // Loop until a valid task duration is entered
                try { // Try block to handle invalid input
                    taskDuration = Integer.parseInt(JOptionPane.showInputDialog("Enter task duration in hours:"));
                    if (taskDuration <= 0) {
                        JOptionPane.showMessageDialog(null, "Invalid input. Please enter a positive numeric value for the task duration.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (NumberFormatException e) { // Catch block for invalid input
                    JOptionPane.showMessageDialog(null, "Invalid input. Please enter a numeric value for the task duration.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
            taskDurations.add(taskDuration); // Add task duration to list

            String[] statusOptions = {"To Do", "Doing", "Done"}; // Task status options
            int statusOption; // Variable to store status option
            while (true) // Loop until a valid status option is selected
            {
                statusOption = JOptionPane.showOptionDialog(null, "Select task status:", "Task Status", JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, statusOptions, statusOptions[0]); // Get status option
                if (statusOption != JOptionPane.CLOSED_OPTION) // Check if a valid option is selected
                {
                    break; // Break the loop if input is valid
                } else // If no option is selected
                {
                    JOptionPane.showMessageDialog(null, "You must select a status for the task.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
            String taskStatus = statusOptions[statusOption]; // Get task status
            taskStatuses.add(taskStatus); // Add task status to list

            Task task = new Task(taskName, i, taskDescription, developerDetails, taskDuration, taskStatus); // Create a new Task object
            tasks.add(task); // Add task to list
            taskIDs.add(task.getTaskID()); // Add task ID to list

            JOptionPane.showMessageDialog(null, task.printTaskDetails(), "Task Details", JOptionPane.INFORMATION_MESSAGE); // Show task details
        }
        JOptionPane.showMessageDialog(null, "Total hours across all tasks: " + returnTotalHours() + " hours", "Total Hours", JOptionPane.INFORMATION_MESSAGE); // Show total hours across all tasks
    }

    public static void displayReport() {
        StringBuilder reportMessage = new StringBuilder(); // StringBuilder to build the report message

        // Iterate through each task in the tasks list
        for (Task task : tasks) {
            reportMessage.append(task.printTaskDetails()).append("\n\n"); // Append the formatted task details to the report message with double new lines for separation
        }

        // Display the complete report message in a dialog box with title "Task Report"
        JOptionPane.showMessageDialog(null, reportMessage.toString(), "Task Report", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void displayDoneTasks() {
        StringBuilder doneTasksMessage = new StringBuilder(); // StringBuilder to build the message of tasks with status "Done"

        // Iterate through each task in the tasks list
        for (int i = 0; i < tasks.size(); i++) {
            if (taskStatuses.get(i).equals("Done")) { // Check if the task status is "Done"
                // Append task details to the message for tasks with status "Done"
                doneTasksMessage.append("Task Name: ").append(taskNames.get(i)).append("\n")
                        .append("Developer: ").append(developers.get(i)).append("\n")
                        .append("Task Duration: ").append(taskDurations.get(i)).append(" hours\n\n");
            }
        }

        // Display the message of tasks with status "Done" in a dialog box
        JOptionPane.showMessageDialog(null, doneTasksMessage.toString(), "Tasks with Status Done", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void displayTaskLongestDuration() {
        int maxIndex = 0; // Variable to store the index of the task with the longest duration
        int maxDuration = 0; // Variable to store the longest duration found

        // Iterate through each task duration in the taskDurations list
        for (int i = 0; i < taskDurations.size(); i++) {
            if (taskDurations.get(i) > maxDuration) { // Check if the current task duration is longer than the previously found maximum
                maxDuration = taskDurations.get(i); // Update the maximum duration
                maxIndex = i; // Update the index of the task with the longest duration
            }
        }

        // Construct the message with details of the task with the longest duration
        String message = """
                         Task with Longest Duration:
                         Developer: """ + developers.get(maxIndex) + "\n"
                + "Task Duration: " + taskDurations.get(maxIndex) + " hours";

        // Display the message of the task with the longest duration in a dialog box
        JOptionPane.showMessageDialog(null, message, "Task with Longest Duration", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void searchTask() {
        while (true) { // Loop until a valid task name is entered or the user cancels
            String searchTaskName = JOptionPane.showInputDialog("Enter the task name to search:"); // Prompt user to enter task name to search
            int index = taskNames.indexOf(searchTaskName); // Find the index of the task name in the taskNames list
            if (index != -1) { // Check if the task name is found
                // Construct message with details of the found task
                String message = "Task Found:\n"
                        + "Task Name: " + taskNames.get(index) + "\n"
                        + "Developer: " + developers.get(index) + "\n"
                        + "Task Status: " + taskStatuses.get(index);
                // Display message of the found task in a dialog box
                JOptionPane.showMessageDialog(null, message, "Task Found", JOptionPane.INFORMATION_MESSAGE);
                break; // Exit the loop as the task is found
            } else {
                JOptionPane.showMessageDialog(null, "Task not found!", "Task Not Found", JOptionPane.ERROR_MESSAGE); // Show error message if task is not found
            }
        }
    }

    public static void searchTasksByDeveloper() {
        while (true) { // Loop until a valid developer name is entered or the user cancels
            String searchDeveloper = JOptionPane.showInputDialog("Enter the developer's name to search tasks:"); // Prompt user to enter developer's name to search tasks
            boolean taskFound = false; // Flag to track if tasks assigned to the developer are found

            StringBuilder message = new StringBuilder(); // StringBuilder to build the message of tasks assigned to the developer

            // Iterate through each developer in the developers list
            for (int i = 0; i < developers.size(); i++) {
                if (developers.get(i).equalsIgnoreCase(searchDeveloper)) { // Check if the current developer matches the searched developer (case-insensitive)
                    // Append task details to the message for tasks assigned to the developer
                    message.append("Task Name: ").append(taskNames.get(i)).append("\n")
                            .append("Task Status: ").append(taskStatuses.get(i)).append("\n\n");
                    taskFound = true; // Update flag indicating tasks are found for the developer
                }
            }

            if (taskFound) { // Check if tasks are found for the developer
                // Display message of tasks assigned to the developer in a dialog box
                JOptionPane.showMessageDialog(null, message.toString(), "Tasks Assigned to " + searchDeveloper, JOptionPane.INFORMATION_MESSAGE);
                break; // Exit the loop as tasks are found for the developer
            } else {
                JOptionPane.showMessageDialog(null, "No tasks found for developer " + searchDeveloper + "!", "Task Not Found", JOptionPane.ERROR_MESSAGE); // Show error message if no tasks are found for the developer
            }
        }
    }

    public static void deleteTask() {
        while (true) { // Loop until a valid task name is entered or the user cancels
            String deleteTaskName = JOptionPane.showInputDialog("Enter the task name to delete:"); // Prompt user to enter task name to delete
            int index = taskNames.indexOf(deleteTaskName); // Find the index of the task name in the taskNames list
            if (index != -1) { // Check if the task name is found
                // Remove task details from respective lists
                taskNames.remove(index);
                developers.remove(index);
                taskDurations.remove(index);
                taskStatuses.remove(index);
                tasks.remove(index); // Remove task from the tasks list
                JOptionPane.showMessageDialog(null, "Task deleted successfully!", "Task Deleted", JOptionPane.INFORMATION_MESSAGE); // Show success message indicating task deletion
                break; // Exit the loop as the task is deleted
            } else {
                JOptionPane.showMessageDialog(null, "Task not found!", "Task Not Found", JOptionPane.ERROR_MESSAGE); // Show error message if task is not found
            }
        }
    }

    public static int returnTotalHours() // Method to return total hours across all tasks
    {
        int totalHours = 0; // Initialize totalHours
        for (Integer duration : taskDurations) // Loop through task durations
        {
            totalHours += duration; // Add duration to totalHours
        }
        return totalHours; // Return totalHours
    }
}
