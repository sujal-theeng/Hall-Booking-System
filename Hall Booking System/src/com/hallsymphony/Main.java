package com.hallsymphony;

import javax.swing.SwingUtilities;
import com.hallsymphony.view.LoginView;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new LoginView().setVisible(true);
            }
        });
    }
}