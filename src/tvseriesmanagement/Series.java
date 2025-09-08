
package tvseriesmanagement;

import java.util.ArrayList;
import java.util.Scanner;

public class Series {
    // ArrayList to store TV series
    private ArrayList<SeriesModel> seriesList = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    
    // Method to run the main application
    public void runApplication() {
        if (displayWelcomeMessage()) {
            int choice;
            
            do {
                displayMenu();
                System.out.print("Enter your choice (1-6): ");
                
                // Validate input is a number
                while (!scanner.hasNextInt()) {
                    System.out.println("Invalid input! Please enter a number between 1-6.");
                    scanner.next();
                    System.out.print("Enter your choice (1-6): ");
                }
                
                choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline
                
                switch (choice) {
                    case 1:
                        CaptureSeries();
                        break;
                    case 2:
                        SearchSeries();
                        break;
                    case 3:
                        UpdateSeries();
                        break;
                    case 4:
                        DeleteSeries();
                        break;
                    case 5:
                        SeriesReport();
                        break;
                    case 6:
                        ExitSeriesApplication();
                        break;
                    default:
                        System.out.println("Invalid choice! Please enter a number between 1-6.");
                }
                
                System.out.println(); // Add empty line for readability
            } while (choice != 6);
        }
    }
    
    // Method to display welcome message (matches screenshot format)
    private boolean displayWelcomeMessage() {
        System.out.println("************************************");
        System.out.println("    TV SERIES MANAGEMENT SYSTEM");
        System.out.println("************************************");
        System.out.print("Enter (1) to launch menu or any other key to exit: ");
        
        String input = scanner.nextLine();
        if (input.equals("1")) {
            System.out.println();
            return true;
        } else {
            System.out.println("Exiting application. Goodbye!");
            return false;
        }
    }
    
    // Method to display the main menu (matches screenshot format)
    private void displayMenu() {
        System.out.println("Please select one of the following options:");
        System.out.println("1. Capture a new series");
        System.out.println("2. Search for a series");
        System.out.println("3. Update series details");
        System.out.println("4. Delete a series");
        System.out.println("5. View series report");
        System.out.println("6. Exit application");
        System.out.println("************************************");
    }
    
    // Method to capture a new series (matches screenshot format)
    public void CaptureSeries() {
        System.out.println("Capture a new series");
        System.out.println("********************");
        
        // Get series ID
        System.out.print("Enter the series id: ");
        String id = scanner.nextLine();
        
        // Check if ID already exists
        if (findSeriesById(id) != null) {
            System.out.println("Error: Series with this ID already exists!");
            return;
        }
        
        // Get series name
        System.out.print("Enter the series name: ");
        String name = scanner.nextLine();
        
        // Get age restriction with validation
        String age;
        while (true) {
            System.out.print("Enter the series age restriction: ");
            age = scanner.nextLine();
            
            if (isValidAge(age)) {
                break;
            } else {
                System.out.println("Invalid age restriction! Please enter a number between 2-18.");
            }
        }
        
        // Get number of episodes
        System.out.print("Enter the number of episodes: ");
        String episodes = scanner.nextLine();
        
        // Create new series object and add to list
        SeriesModel newSeries = new SeriesModel(id, name, age, episodes);
        seriesList.add(newSeries);
        
        System.out.println("Series details successfully saved!");
    }
    
    // Method to search for a series (matches screenshot format)
    public void SearchSeries() {
        System.out.println("Search for a series");
        System.out.println("********************");
        System.out.print("Enter the series id: ");
        String id = scanner.nextLine();
        
        SeriesModel foundSeries = findSeriesById(id);
        
        if (foundSeries != null) {
            System.out.println("Series details:");
            System.out.println("Series id: " + foundSeries.Seriesid);
            System.out.println("Series name: " + foundSeries.SeriesName);
            System.out.println("Series age restriction: " + foundSeries.SeriesAge);
            System.out.println("Series number of episodes: " + foundSeries.SeriesNumberOfEpisodes);
        } else {
            System.out.println("No series found with id: " + id);
        }
    }
    
    // Method to update series details (matches screenshot format)
    public void UpdateSeries() {
        System.out.println("Update series details");
        System.out.println("********************");
        System.out.print("Enter the series id: ");
        String id = scanner.nextLine();
        
        SeriesModel seriesToUpdate = findSeriesById(id);
        
        if (seriesToUpdate == null) {
            System.out.println("No series found with id: " + id);
            return;
        }
        
        // Display current details
        System.out.println("Current series details:");
        System.out.println("Series id: " + seriesToUpdate.Seriesid);
        System.out.println("Series name: " + seriesToUpdate.SeriesName);
        System.out.println("Series age restriction: " + seriesToUpdate.SeriesAge);
        System.out.println("Series number of episodes: " + seriesToUpdate.SeriesNumberOfEpisodes);
        System.out.println();
        
        // Get updated information
        System.out.print("Enter the new series name: ");
        String newName = scanner.nextLine();
        if (!newName.isEmpty()) {
            seriesToUpdate.SeriesName = newName;
        }
        
        // Get updated age restriction with validation
        String newAge;
        while (true) {
            System.out.print("Enter the new series age restriction: ");
            newAge = scanner.nextLine();
            
            if (newAge.isEmpty()) {
                break; // Keep current age
            }
            
            if (isValidAge(newAge)) {
                seriesToUpdate.SeriesAge = newAge;
                break;
            } else {
                System.out.println("Invalid age restriction! Please enter a number between 2-18.");
            }
        }
        
        // Get updated number of episodes
        System.out.print("Enter the new number of episodes: ");
        String newEpisodes = scanner.nextLine();
        if (!newEpisodes.isEmpty()) {
            seriesToUpdate.SeriesNumberOfEpisodes = newEpisodes;
        }
        
        System.out.println("Series details successfully updated!");
    }
    
    // Method to delete a series (matches screenshot format)
    public void DeleteSeries() {
        System.out.println("Delete a series");
        System.out.println("********************");
        System.out.print("Enter the series id: ");
        String id = scanner.nextLine();
        
        SeriesModel seriesToDelete = findSeriesById(id);
        
        if (seriesToDelete == null) {
            System.out.println("No series found with id: " + id);
            return;
        }
        
        // Display series details
        System.out.println("Series details:");
        System.out.println("Series id: " + seriesToDelete.Seriesid);
        System.out.println("Series name: " + seriesToDelete.SeriesName);
        System.out.println("Series age restriction: " + seriesToDelete.SeriesAge);
        System.out.println("Series number of episodes: " + seriesToDelete.SeriesNumberOfEpisodes);
        
        // Confirm deletion
        System.out.print("Are you sure you want to delete this series? (yes/no): ");
        String confirmation = scanner.nextLine();
        
        if (confirmation.equalsIgnoreCase("yes")) {
            seriesList.remove(seriesToDelete);
            System.out.println("Series successfully deleted!");
        } else {
            System.out.println("Deletion cancelled.");
        }
    }
    
    // Method to display series report (matches screenshot format)
    public void SeriesReport() {
        System.out.println("View series report");
        System.out.println("********************");
        
        if (seriesList.isEmpty()) {
            System.out.println("No series available.");
            return;
        }
        
        System.out.println("Series Report");
        System.out.println("==========================================");
        System.out.println("ID\tName\t\tAge\tEpisodes");
        System.out.println("==========================================");
        
        for (SeriesModel series : seriesList) {
            // Format the output to match the screenshot
            String name = series.SeriesName;
            if (name.length() > 10) {
                name = name.substring(0, 7) + "...";
            }
            
            System.out.println(series.Seriesid + "\t" + 
                             name + "\t\t" + 
                             series.SeriesAge + "\t" + 
                             series.SeriesNumberOfEpisodes);
        }
        
        System.out.println("==========================================");
        System.out.println("Total series: " + seriesList.size());
    }
    
    // Method to exit application
    public void ExitSeriesApplication() {
        System.out.println("Thank you for using the TV Series Management System!");
        System.out.println("Goodbye!");
    }
    
    // Helper method to find series by ID
    public SeriesModel findSeriesById(String id) {
        for (SeriesModel series : seriesList) {
            if (series.Seriesid.equals(id)) {
                return series;
            }
        }
        return null;
    }
    
    // Helper method to validate age restriction
    public boolean isValidAge(String age) {
        try {
            int ageValue = Integer.parseInt(age);
            return ageValue >= 2 && ageValue <= 18;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    
    // Getter for seriesList for testing purposes
    public ArrayList<SeriesModel> getSeriesList() {
        return seriesList;
    }
    
    // Setter for seriesList for testing purposes
    public void setSeriesList(ArrayList<SeriesModel> seriesList) {
        this.seriesList = seriesList;
    }
}