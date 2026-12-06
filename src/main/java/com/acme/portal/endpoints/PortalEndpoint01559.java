package com.acme.portal.endpoints;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(value = "/sqli-03/PortalEndpoint01559")
public class PortalEndpoint01559 extends HttpServlet {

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
        String param = scr.getTheParameter("PortalEndpoint01559");
        if (param == null) param = "";

        String bar = new Test().doSomething(request, param);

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
    } // end doPost

    private class Test {

        public String doSomething(HttpServletRequest request, String param)
                throws ServletException, IOException {

            String bar = "safe!";
            java.util.HashMap<String, Object> map31651 = new java.util.HashMap<String, Object>();
            map31651.put("keyA-31651", "a-Value"); // put some stuff in the collection
            map31651.put("keyB-31651", param); // put it in a collection
            map31651.put("keyC", "another-Value"); // put some stuff in the collection
            bar = (String) map31651.get("keyB-31651"); // get it back out

            return bar;
        }
    } // end innerclass Test
} // end DataflowThruInnerClass
