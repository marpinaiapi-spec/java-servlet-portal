package com.acme.portal.endpoints;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(value = "/sqli-01/PortalEndpoint00513")
public class PortalEndpoint00513 extends HttpServlet {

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

        java.util.Map<String, String[]> map = request.getParameterMap();
        String param = "";
        if (!map.isEmpty()) {
            String[] values = map.get("PortalEndpoint00513");
            if (values != null) param = values[0];
        }

        String bar = "safe!";
        java.util.HashMap<String, Object> map63945 = new java.util.HashMap<String, Object>();
        map63945.put("keyA-63945", "a_Value"); // put some stuff in the collection
        map63945.put("keyB-63945", param); // put it in a collection
        map63945.put("keyC", "another_Value"); // put some stuff in the collection
        bar = (String) map63945.get("keyB-63945"); // get it back out
        bar = (String) map63945.get("keyA-63945"); // get safe value back out

        String sql = "SELECT * from USERS where USERNAME='foo' and PASSWORD='" + bar + "'";

        try {
            java.sql.Statement statement =
                    com.acme.portal.common.DatabaseHelper.getSqlStatement();
            statement.execute(sql);
            com.acme.portal.common.DatabaseHelper.printResults(statement, sql, response);
        } catch (java.sql.SQLException e) {
            if (com.acme.portal.common.DatabaseHelper.hideSQLErrors) {
                response.getWriter().println("Error processing request.");
            } else throw new ServletException(e);
        }
    }
}
