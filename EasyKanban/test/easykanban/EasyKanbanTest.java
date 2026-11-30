package easykanban;

import java.util.Arrays;
import org.junit.Assert;
import org.junit.Test;

public class EasyKanbanTest {

    private String[] getdevelopers() // Method to get developer names
    {
        return new String[]{
            "Mike Smith",
            "Edward Harrington",
            "Samantha Paulson",
            "Glenda Oberholzer"
        };
    }

    private String[] getTasksNames() // Method to get task names
    {
        return new String[]{
            "Create Login",
            "Create Add Features",
            "Create Reports",
            "Add Arrays"
        };
    }

    private int[] getTaskDurations() // Method to get task durations
    {
        return new int[]{5, 8, 2, 11}; // Task durations in hours
    }

    private String[] getTaskStatuses() // Method to get task statuses
    {
        return new String[]{
            "To Do",
            "Doing",
            "Done",
            "To Do"
        };
    }

    private String displayReport(String[] taskNames, String[] developers, int[] taskDurations, String[] taskStatuses) {
        StringBuilder report = new StringBuilder("Report:\n"); // Initialize report with title
        for (int i = 0; i < taskNames.length; i++) // Loop through tasks
        {
            report.append("Task Name: ").append(taskNames[i]).append("\n"); // Add task name to report
            report.append("Developer: ").append(developers[i]).append("\n"); // Add developer name to report
            report.append("Duration: ").append(taskDurations[i]).append("\n"); // Add task duration to report
            report.append("Status: ").append(taskStatuses[i]).append("\n\n"); // Add task status to report
        }
        return report.toString(); // Return the complete report
    }

    @Test
    public void testDeveloperArrayPopulated() // Test if developer array is populated correctly
    {
        String[] developers = getdevelopers(); // Get developer array
        String[] expecteddevelopers = {"Mike Smith", "Edward Harrington", "Samantha Paulson", "Glenda Oberholzer"}; // Expected developer array

        Assert.assertArrayEquals(expecteddevelopers, developers); // Check if both arrays are equal
        System.out.println(Arrays.toString(developers));
    }

    @Test
    public void testDeveloperAndDurationForLongestDurationTask() // Test for the developer and duration of the longest task
    {
        String[] developers = getdevelopers(); // Get developer array
        int[] durations = getTaskDurations(); // Get task durations

        int longestDuration = Integer.MIN_VALUE; // Initialize longest duration
        int longestDurationIndex = -1; // Initialize index for longest duration
        for (int i = 0; i < durations.length; i++) // Loop through durations
        {
            if (durations[i] > longestDuration) // Check if current duration is longer
            {
                longestDuration = durations[i]; // Update longest duration
                longestDurationIndex = i; // Update index for longest duration
            }
        }
        String expected = "Glenda Oberholzer, 11"; // Expected developer and duration
        String actual = developers[longestDurationIndex] + ", " + durations[longestDurationIndex]; // Actual developer and duration

        Assert.assertEquals(expected, actual); // Check if expected equals actual
        System.out.println(actual);
    }

    @Test
    public void testSearchForTask() // Test for searching a task by name
    {
        String[] developers = getdevelopers(); // Get developer array
        String[] taskNames = getTasksNames(); // Get task names array

        String searchTask = "Create Login"; // Task to search for
        String expected = "Mike Smith, Create Login"; // Expected developer and task
        String actual = ""; // Initialize actual result

        for (int i = 0; i < taskNames.length; i++) // Loop through task names
        {
            if (taskNames[i].equals(searchTask)) // Check if current task matches search task
            {
                actual = developers[i] + ", " + taskNames[i]; // Set actual result
                break; // Break loop once found
            }
        }
        Assert.assertEquals(expected, actual); // Check if expected equals actual
        System.out.println(actual);
    }

    @Test
    public void testSearchTasksByDeveloper() // Test for searching tasks by developer
    {
        String[] developers = getdevelopers(); // Get developer array
        String[] tasknames = getTasksNames(); // Get task names array
        String[] taskStatuses = getTaskStatuses(); // Get task statuses array

        String searchdeveloper = "Samantha Paulson"; // Developer to search for
        String expected = "Create Reports"; // Expected task name
        String actual = ""; // Initialize actual result

        for (int i = 0; i < developers.length; i++) // Loop through developers
        {
            if (developers[i].equals(searchdeveloper)) // Check if current developer matches search developer
            {
                actual = tasknames[i]; // Set actual result
                break; // Break loop once found
            }
        }
        Assert.assertEquals(expected, actual); // Check if expected equals actual
        System.out.println(actual);
    }

    @Test
    public void testDeleteTaskFromArray() // Test for deleting a task from array
    {
        String[] taskNames = getTasksNames(); // Get task names array
        String deleteTask = "Create Reports"; // Task to delete

        boolean taskDeleted = false; // Initialize task deleted flag

        for (int i = 0; i < taskNames.length; i++) // Loop through task names
        {
            if (taskNames[i].equals(deleteTask)) // Check if current task matches delete task
            {
                taskNames[i] = ""; // Delete task by setting it to empty string
                taskDeleted = true; // Set task deleted flag to true
                break; // Break loop once deleted
            }
        }
        Assert.assertTrue(taskDeleted); // Check if task was deleted
        System.out.println("Entry \"" + deleteTask + "\" successfully deleted");
    }

    @Test
    public void testDisplayReport() // Test for displaying the report
    {
        String[] developers = getdevelopers(); // Get developer array
        String[] taskNames = getTasksNames(); // Get task names array
        int[] taskDurations = getTaskDurations(); // Get task durations array
        String[] taskStatuses = getTaskStatuses(); // Get task statuses array

        StringBuilder expectedReport = new StringBuilder("Report:\n"); // Initialize expected report
        for (int i = 0; i < taskNames.length; i++) // Loop through tasks
        {
            expectedReport.append("Task Name: ").append(taskNames[i]).append("\n"); // Add task name to expected report
            expectedReport.append("Developer: ").append(developers[i]).append("\n"); // Add developer name to expected report
            expectedReport.append("Duration: ").append(taskDurations[i]).append("\n"); // Add task duration to expected report
            expectedReport.append("Status: ").append(taskStatuses[i]).append("\n\n"); // Add task status to expected report
        }
        String actualReport = displayReport(taskNames, developers, taskDurations, taskStatuses); // Get actual report
        Assert.assertEquals(expectedReport.toString(), actualReport); // Check if expected report equals actual report
        System.out.println("Display Report:\n" + actualReport);
    }
}
