package com.jobportal.view;

import com.jobportal.controller.JobController;
import com.jobportal.model.JobProvider;

import javax.swing.*;
import java.awt.*;

public class JobPostingView {

    private JPanel panel;

    private JTextField titleField, locationField, typeField, categoryField, salaryField;
    private JTextArea descriptionArea, requirementsArea;
    private JButton submitButton;

    private JobProvider provider;
    private JobController jobController;

    // ✅ Constructor with provider (important)
    public JobPostingView(JobProvider provider) {
        this.provider = provider;
        this.jobController = new JobController();

        panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        panel.add(new JLabel("Post New Job"));

        titleField = new JTextField(20);
        locationField = new JTextField(20);
        typeField = new JTextField(20);
        categoryField = new JTextField(20);
        salaryField = new JTextField(20);

        descriptionArea = new JTextArea(3, 20);
        requirementsArea = new JTextArea(3, 20);

        submitButton = new JButton("Submit Job");

        panel.add(new JLabel("Title"));
        panel.add(titleField);

        panel.add(new JLabel("Location"));
        panel.add(locationField);

        panel.add(new JLabel("Type"));
        panel.add(typeField);

        panel.add(new JLabel("Category"));
        panel.add(categoryField);

        panel.add(new JLabel("Salary"));
        panel.add(salaryField);

        panel.add(new JLabel("Description"));
        panel.add(new JScrollPane(descriptionArea));

        panel.add(new JLabel("Requirements"));
        panel.add(new JScrollPane(requirementsArea));

        panel.add(submitButton);

        // 🔥 Submit button logic
        submitButton.addActionListener(e -> addJob());
    }

    private void addJob() {
        try {
            String title = titleField.getText();
            String location = locationField.getText();
            String type = typeField.getText();
            String category = categoryField.getText();
            double salary = Double.parseDouble(salaryField.getText());
            String description = descriptionArea.getText();
            String requirements = requirementsArea.getText();

            boolean success = jobController.addJob(
                    provider.getId(),
                    title,
                    description,
                    requirements,
                    location,
                    type,
                    category,
                    salary
            );

            if (success) {
                JOptionPane.showMessageDialog(panel, "Job Added Successfully!");
            } else {
                JOptionPane.showMessageDialog(panel, "Failed to Add Job!");
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(panel, "Error: " + ex.getMessage());
        }
    }

    public JPanel getContentPanel() {
        return panel;
    }
}