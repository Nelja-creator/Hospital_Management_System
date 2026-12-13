package com.mycompany.hospital_management_system;

import com.formdev.flatlaf.FlatLightLaf;

public class Hospital_Management_System {

    public static void main(String[] args) {
        FlatLightLaf.setup();
        java.awt.EventQueue.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}
