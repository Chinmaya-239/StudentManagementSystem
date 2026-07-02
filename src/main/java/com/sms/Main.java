package com.sms;

import com.sms.view.ConsoleView;

/**
 * Application entry point. Kept intentionally tiny — all real
 * work is delegated to the View/Controller/DAO layers (MVC).
 */
public class Main {
    public static void main(String[] args) {
        new ConsoleView().start();
    }
}
