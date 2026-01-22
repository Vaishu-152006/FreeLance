package com.wipro.fpts.service;

import java.util.ArrayList;

import com.wipro.fpts.entity.*;
import com.wipro.fpts.util.*;

public class FreelanceService {

    private ArrayList<Client> clients;
    private ArrayList<Project> projects;
    private ArrayList<PaymentRecord> payments;

    public FreelanceService(ArrayList<Client> clients,ArrayList<Project> projects,ArrayList<PaymentRecord> payments) {
        this.clients = clients;
        this.projects = projects;
        this.payments = payments;
    }

    public void addClient(Client c) {
        clients.add(c);
    }

    public Client findClient(String clientId) throws ClientNotFoundException {
    	for (int i = 0; i < clients.size(); i++) {
    	    Client c = clients.get(i);
    	    if (c.getClientId().equals(clientId)) {
    	        return c;
    	    }
    	}
        throw new ClientNotFoundException("Client not found: " + clientId);
    }

    public void createProject(Project p) throws ClientNotFoundException {
        findClient(p.getClientId()); 
        p.setAmountReceived(0);
        p.setStatus("ONGOING");
        projects.add(p);
    }

    public Project findProject(String projectId) throws ProjectNotFoundException {
    	for (int i = 0; i < projects.size(); i++) {
    	    Project p = projects.get(i);
    	    
    	    if (p.getProjectId().equals(projectId)) {
    	        return p;
    	    }
    	}

        throw new ProjectNotFoundException("Project not found: " + projectId);
    }

    public void recordPayment(String paymentId, String projectId,double amount, String date)throws ProjectNotFoundException, InvalidPaymentException {

        Project project = findProject(projectId);

        if (amount <= 0) {
            throw new InvalidPaymentException("Payment must be positive");
        }

        double outstanding = calculateOutstanding(projectId);

        if (amount > outstanding) {
            throw new InvalidPaymentException("Payment exceeds outstanding balance");
        }

        if (project.getStatus().equals("COMPLETED")) {
            throw new InvalidPaymentException("Cannot pay for completed project");
        }

        PaymentRecord record = new PaymentRecord(paymentId, projectId, amount, date);
        payments.add(record);

        project.setAmountReceived(project.getAmountReceived() + amount);
    }

    public double calculateOutstanding(String projectId)throws ProjectNotFoundException {
        Project p = findProject(projectId);
        return p.getBudget() - p.getAmountReceived();
    }

    public ArrayList<PaymentRecord> getPaymentsForProject(String projectId) {
    	ArrayList<PaymentRecord> result = new ArrayList<>();

    	for (int i = 0; i < payments.size(); i++) {
    	    PaymentRecord pr = payments.get(i);

    	    if (pr.getProjectId().equals(projectId)) {
    	        result.add(pr);
    	    }
    	}

        return result;
    }

    public void updateProjectStatus(String projectId, String newStatus)throws ProjectNotFoundException {
        Project p = findProject(projectId);
        p.setStatus(newStatus);
    }

    public String generateProjectSummary(String projectId) {
        try {
            Project p = findProject(projectId);
            Client c = findClient(p.getClientId());

            return " PROJECT SUMMARY :\n"
                    + "Client Name: " + c.getName() + "\n"
                    + "Project Title: " + p.getTitle() + "\n"
                    + "Description: " + p.getDescription() + "\n"
                    + "Budget: " + p.getBudget() + "\n"
                    + "Amount Received: " + p.getAmountReceived() + "\n"
                    + "Outstanding Balance: " + calculateOutstanding(projectId) + "\n"
                    + "Status: " + p.getStatus();

        } catch (Exception e) {
            return e.getMessage();
        }
    }
}
