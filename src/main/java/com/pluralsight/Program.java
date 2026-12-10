package com.pluralsight;

import com.pluralsight.models.Film;
import org.apache.commons.dbcp2.BasicDataSource;

import java.io.FileWriter;
import java.sql.*;

public class Program {

    public static void main(String[] args) {

        UserInterface ui = new UserInterface();
        ui.start();

    }
}
