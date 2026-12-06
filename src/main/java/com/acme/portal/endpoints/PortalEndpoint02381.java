package com.acme.portal.endpoints;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(value = "/pathtraver-02/PortalEndpoint02381")
public class PortalEndpoint02381 extends HttpServlet {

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
        String param = scr.getTheParameter("PortalEndpoint02381");
        if (param == null) param = "";

        String bar = doSomething(request, param);

        String fileName = com.acme.portal.common.Utils.TESTFILES_DIR + bar;

        try (
        // Create the file first so the test won't throw an exception if it doesn't exist.
        // Note: Don't actually do this because this method signature could cause a tool to find
        // THIS file constructor
        // as a vuln, rather than the File signature we are trying to actually test.
        // If necessary, just run the portal twice. The 1st run should create all the necessary
        // files.
        // new java.io.File(com.acme.portal.common.Utils.TESTFILES_DIR + bar).createNewFile();

        java.io.FileOutputStream fos =
                new java.io.FileOutputStream(new java.io.FileInputStream(fileName).getFD()); ) {
            response.getWriter()
                    .println(
                            "Now ready to write to file: "
                                    + org.owasp.esapi.ESAPI.encoder().encodeForHTML(fileName));

        } catch (Exception e) {
            System.out.println("Couldn't open FileOutputStream on file: '" + fileName + "'");
        }
    } // end doPost

    private static String doSomething(HttpServletRequest request, String param)
            throws ServletException, IOException {

        String bar = "safe!";
        java.util.HashMap<String, Object> map75774 = new java.util.HashMap<String, Object>();
        map75774.put("keyA-75774", "a_Value"); // put some stuff in the collection
        map75774.put("keyB-75774", param); // put it in a collection
        map75774.put("keyC", "another_Value"); // put some stuff in the collection
        bar = (String) map75774.get("keyB-75774"); // get it back out
        bar = (String) map75774.get("keyA-75774"); // get safe value back out

        return bar;
    }
}
