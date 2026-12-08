/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.workersorganizationandmanagementapp;

/**
 *
 * @author رهف
 */
//Reviewed by stakeholders
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
public class WorkersOrganizationAndManagementApp {
    
    public String viewRankedAvailableWorkers(String service)
            throws FileNotFoundException {

        Scanner input = new Scanner(new File("workers.txt"));

        ArrayList<String[]> workers = new ArrayList<>();

        while (input.hasNextLine()) {

            String[] data = input.nextLine().split(",");

            if (data[1].equalsIgnoreCase(service)
                    && !data[3].equals("No available times")) {

                workers.add(data);
            }
        }

        input.close();

        if (workers.isEmpty()) {
            return "No available workers";
        }

        workers.sort((a, b) -> Double.compare(
            Double.parseDouble(b[2]),
            Double.parseDouble(a[2])));

        String result = "";

        for (String[] worker : workers) {

            result += worker[0]
                + " - Rating: " + worker[2]
                + " - Available Times: " + worker[3] + "\n";
        }

        return result;
    
    }
    public String receiveOrder(int orderID)
        throws FileNotFoundException {

    Scanner input = new Scanner(new File("orders.txt"));

    while (input.hasNextLine()) {

        String[] data = input.nextLine().split(",");

        if (Integer.parseInt(data[0].trim()) == orderID) {

            input.close();

            String status = data[4].trim();

            if (status.equalsIgnoreCase("Pending")) {
                return "Request is not confirmed";
            }

            if (status.equalsIgnoreCase("Cancelled")) {
                return "Order is cancelled";
            }

            if (status.equalsIgnoreCase("Completed")) {
                return "Order closed. Customer can rate the worker";
            }

            if (status.equalsIgnoreCase("Confirmed")
                    || status.equalsIgnoreCase("In Progress")) {

                return "Order received successfully"
                    + "\nOrder ID: " + data[0]
                    + "\nWorker: " + data[1]
                    + "\nService: " + data[2]
                    + "\nAppointment: " + data[3]
                    + "\nStatus: " + status;
            }

            return "Invalid order status";
        }
    }

    input.close();
    return "Order not found";
    }
    
    public String rateWorkerPerformance(int orderID,double rating, String feedback) throws IOException {

    if (rating < 1 || rating > 5 || Double.isNaN(rating)) {
        return "Invalid rating";
    }

    Scanner input = new Scanner(new File("orders.txt"));

    while (input.hasNextLine()) {

        String[] data = input.nextLine().split(",");

        if (Integer.parseInt(data[0].trim()) == orderID) {

            input.close();

            if (!data[4].trim().equalsIgnoreCase("Completed")) {
                return "Order is not completed";
            }

            FileWriter writer = new FileWriter("ratings.txt", true);

            writer.write("\n"+orderID + "," + data[1] + ","
                    + rating + "," + feedback);

            writer.close();

            return "Rating submitted successfully";
        }
    }

    input.close();

    return "Order not found";
    
    }
    public String viewReport() throws IOException {

    Scanner workers = new Scanner(new File("workers.txt"));

    String report = "Workers Performance Report\n";
    report += "============================\n";

    while (workers.hasNextLine()) {

        String[] worker = workers.nextLine().split(",");

        String workerName = worker[0].trim();
        String service = worker[1].trim();

        int completedOrders = 0;
        int ratingCount = 0;
        double totalRating = 0;
        String feedback = "";

        // Read orders file
        Scanner orders = new Scanner(new File("orders.txt"));

        while (orders.hasNextLine()) {

            String[] order = orders.nextLine().split(",");

            if (order[1].trim().equalsIgnoreCase(workerName)
                    && order[4].trim().equalsIgnoreCase("Completed")) {

                completedOrders++;
            }
        }

        orders.close();

        // Read ratings file
        Scanner ratings = new Scanner(new File("ratings.txt"));

        while (ratings.hasNextLine()) {

            String[] rate = ratings.nextLine().split(",", 4);

            if (rate[1].trim().equalsIgnoreCase(workerName)) {

                totalRating += Double.parseDouble(rate[2]);
                ratingCount++;

                feedback += rate[3] + "\n";
            }
        }

        ratings.close();

        // Calculate average rating
        double average = 0;

        if (ratingCount > 0) {
            average = totalRating / ratingCount;
        }

        // Generate worker report
        report += "Worker: " + workerName + "\n";
        report += "Service: " + service + "\n";
        report += "Completed Orders: " + completedOrders + "\n";
        report += "Number of Ratings: " + ratingCount + "\n";

        if (ratingCount > 0) {
            report += "Average Rating: " + average + "\n";
            report += "Customer Feedback:\n" + feedback;
        } else {
            report += "Average Rating: No ratings yet\n";
            report += "Customer Feedback: No feedback yet\n";
        }

        report += "----------------------------\n";
    }

    workers.close();

    // Save report to file
    FileWriter writer = new FileWriter("reports.txt");

    writer.write(report);

    writer.close();

    return report;
    }
    public static void main(String[] args) throws FileNotFoundException, IOException{
        Scanner scanner = new Scanner(System.in);
        WorkersOrganizationAndManagementApp system = new WorkersOrganizationAndManagementApp();
        System.out.print("Enter service: ");
        String service = scanner.nextLine();
        System.out.println(system.viewRankedAvailableWorkers(service));
        System.out.print("Enter Order ID: ");
        int orderID = scanner.nextInt();
        System.out.println(system.receiveOrder(orderID));
        System.out.print("Enter rating (1-5): ");
        double rating = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Enter feedback: ");
        String feedback = scanner.nextLine();
        System.out.println(system.rateWorkerPerformance(orderID, rating, feedback));
        System.out.println(system.viewReport());
    }
}
