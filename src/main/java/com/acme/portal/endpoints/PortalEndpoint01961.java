package com.acme.portal.endpoints;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(value = "/sqli-04/PortalEndpoint01961")
public class PortalEndpoint01961 extends HttpServlet {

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

        String param = "";
        if (request.getHeader("PortalEndpoint01961") != null) {
            param = request.getHeader("PortalEndpoint01961");
        }

        // URL Decode the header value since req.getHeader() doesn't. Unlike req.getParameter().
        param = java.net.URLDecoder.decode(param, "UTF-8");

        String bar = doSomething(request, param);

        String sql = "SELECT * from USERS where USERNAME=? and PASSWORD='" + bar + "'";

        try {
            java.sql.Connection connection =
                    com.acme.portal.common.DatabaseHelper.getSqlConnection();
            java.sql.PreparedStatement statement =
                    connection.prepareStatement(sql, java.sql.Statement.RETURN_GENERATED_KEYS);
            statement.setString(1, "foo");
            statement.execute();
            com.acme.portal.common.DatabaseHelper.printResults(statement, sql, response);
        } catch (java.sql.SQLException e) {
            if (com.acme.portal.common.DatabaseHelper.hideSQLErrors) {
                response.getWriter().println("Error processing request.");
            } else throw new ServletException(e);
        }
    } // end doPost

    private static String doSomething(HttpServletRequest request, String param)
            throws ServletException, IOException {

        // Chain a bunch of propagators in sequence
        String a99523 = param; // assign
        StringBuilder b99523 = new StringBuilder(a99523); // stick in stringbuilder
        b99523.append(" SafeStuff"); // append some safe content
        b99523.replace(
                b99523.length() - "Chars".length(),
                b99523.length(),
                "Chars"); // replace some of the end content
        java.util.HashMap<String, Object> map99523 = new java.util.HashMap<String, Object>();
        map99523.put("key99523", b99523.toString()); // put in a collection
        String c99523 = (String) map99523.get("key99523"); // get it back out
        String d99523 = c99523.substring(0, c99523.length() - 1); // extract most of it
        String e99523 =
                new String(
                        org.apache.commons.codec.binary.Base64.decodeBase64(
                                org.apache.commons.codec.binary.Base64.encodeBase64(
                                        d99523.getBytes()))); // B64 encode and decode it
        String f99523 = e99523.split(" ")[0]; // split it on a space
        com.acme.portal.common.ThingInterface thing =
                com.acme.portal.common.ThingFactory.createThing();
        String g99523 = "barbarians_at_the_gate"; // This is static so this whole flow is 'safe'
        String bar = thing.doSomething(g99523); // reflection

        return bar;
    }
}
