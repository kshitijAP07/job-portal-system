package com.jobportal.view;

import javax.swing.*;

public class JobSearchView {

    private JPanel panel;

    public JobSearchView() {
        panel = new JPanel();
        panel.add(new JLabel("Job Search View"));
    }

    public JobSearchView(Object... args) {
        panel = new JPanel();
        panel.add(new JLabel("Job Search View with parameters"));
    }

    public JPanel getContentPanel() {
        return panel;
    }
}