package com.acme.portal.common;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.acme.portal.service.pojo.Person;
import com.acme.portal.service.pojo.XMLMessage;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DataBaseServer {

    @GetMapping(value = "/resetdb")
    public ResponseEntity<List<XMLMessage>> getOtherOrder(
            @RequestBody Person model, HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        ArrayList<XMLMessage> resp = new ArrayList<XMLMessage>();
        resp.add(new XMLMessage("Not Implemented."));
        return new ResponseEntity<List<XMLMessage>>(resp, HttpStatus.OK);
    }

    @PostMapping(value = "/testdb")
    public ResponseEntity<List<XMLMessage>> createOrder2(
            @RequestBody Person model, HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<XMLMessage> resp = new ArrayList<XMLMessage>();
        resp.add(new XMLMessage("Not Implemented."));
        return new ResponseEntity<List<XMLMessage>>(resp, HttpStatus.OK);
    }

    @GetMapping(value = "/getall")
    public ResponseEntity<List<XMLMessage>> getAll(
            HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<XMLMessage> resp = new ArrayList<XMLMessage>();
        String sql = "SELECT * from USERS";
        try {
            java.sql.Connection connection =
                    com.acme.portal.common.DatabaseHelper.getSqlConnection();
            java.sql.PreparedStatement statement = connection.prepareStatement(sql);
            statement.execute();
            com.acme.portal.common.DatabaseHelper.printResults(statement, sql, resp);
        } catch (java.sql.SQLException e) {
            if (com.acme.portal.common.DatabaseHelper.hideSQLErrors) {
                e.printStackTrace();
                resp.add(new XMLMessage("Error processing request: " + e.getMessage()));
                return new ResponseEntity<List<XMLMessage>>(resp, HttpStatus.OK);
            } else throw new ServletException(e);
        }
        return new ResponseEntity<List<XMLMessage>>(resp, HttpStatus.OK);
    }

    public static void main(String[] args) {
        // This empty main() method is required to be able to start the Database. Otherwise you get
        // the error:

        /*
        [java] Error: Main method not found in class com.acme.portal.common.DataBaseServer, please define the main method as:
        [java]    public static void main(String[] args)
        [java] or a JavaFX application class must extend javafx.application.Application
        */
    }
}
