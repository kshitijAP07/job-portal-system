package com.jobportal.view;

import javax.swing.*;

public class ProfileView {

    private JPanel panel;

    public ProfileView() {
        panel = new JPanel();
        panel.add(new JLabel("Profile View"));
    }

    public ProfileView(Object... args) {
        panel = new JPanel();
        panel.add(new JLabel("Profile View with parameters"));
    }

    public JPanel getContentPanel() {
        return panel;
    }
}