package com.acme.portal.endpoints;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(value = "/cmdi-00/PortalEndpoint00657")
public class PortalEndpoint00657 extends HttpServlet {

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
        String param = scr.getTheParameter("PortalEndpoint00657");
        if (param == null) param = "";

        String bar = "safe!";
        java.util.HashMap<String, Object> map27260 = new java.util.HashMap<String, Object>();
        map27260.put("keyA-27260", "a_Value"); // put some stuff in the collection
        map27260.put("keyB-27260", param); // put it in a collection
        map27260.put("keyC", "another_Value"); // put some stuff in the collection
        bar = (String) map27260.get("keyB-27260"); // get it back out
        bar = (String) map27260.get("keyA-27260"); // get safe value back out

        String cmd = "";
        String osName = System.getProperty("os.name");
        if (osName.indexOf("Windows") != -1) {
            cmd = com.acme.portal.common.Utils.getOSCommandString("echo");
        }

        Runtime r = Runtime.getRuntime();

        try {
            Process p = r.exec(cmd + bar);
            com.acme.portal.common.Utils.printOSCommandResults(p, response);
        } catch (IOException e) {
            System.out.println("Problem executing cmdi - TestCase");
            response.getWriter()
                    .println(org.owasp.esapi.ESAPI.encoder().encodeForHTML(e.getMessage()));
            return;
        }
    }
}
