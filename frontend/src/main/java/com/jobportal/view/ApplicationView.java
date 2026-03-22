package com.jobportal.view;

import javax.swing.*;

public class ApplicationView {

    private JPanel panel;

    public ApplicationView() {
        panel = new JPanel();
        panel.add(new JLabel("Application View"));
    }

    public ApplicationView(Object... args) {
        panel = new JPanel();
        panel.add(new JLabel("Application View with parameters"));
    }

    public JPanel getContentPanel() {
        return panel;
    }
}