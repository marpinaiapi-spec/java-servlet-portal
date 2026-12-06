package com.acme.portal.endpoints;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(value = "/sqli-01/PortalEndpoint00680")
public class PortalEndpoint00680 extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        com.acme.portal.common.SeparateClassRequest scr =
                new com.acme.portal.common.SeparateClassRequest(request);
        String param = scr.getTheParameter("PortalEndpoint00680");
        if (param == null) param = "";

        String bar = "safe!";
        java.util.HashMap<String, Object> map33558 = new java.util.HashMap<String, Object>();
        map33558.put("keyA-33558", "a_Value"); // put some stuff in the collection
        map33558.put("keyB-33558", param); // put it in a collection
        map33558.put("keyC", "another_Value"); // put some stuff in the collection
        bar = (String) map33558.get("keyB-33558"); // get it back out
        bar = (String) map33558.get("keyA-33558"); // get safe value back out

        String sql = "SELECT * from USERS where USERNAME='foo' and PASSWORD='" + bar + "'";

        try {
            java.sql.Statement statement =
                    com.acme.portal.common.DatabaseHelper.getSqlStatement();
            statement.execute(sql, new int[] {1, 2});
            com.acme.portal.common.DatabaseHelper.printResults(statement, sql, response);
        } catch (java.sql.SQLException e) {
            if (com.acme.portal.common.DatabaseHelper.hideSQLErrors) {
                response.getWriter().println("Error processing request.");
            } else throw new ServletException(e);
        }
    }
}
