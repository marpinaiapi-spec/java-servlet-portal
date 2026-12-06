package com.acme.portal.endpoints;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(value = "/xss-05/PortalEndpoint02686")
public class PortalEndpoint02686 extends HttpServlet {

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
        String param = scr.getTheValue("PortalEndpoint02686");

        String bar = doSomething(request, param);

        response.setHeader("X-XSS-Protection", "0");
        Object[] obj = {"a", "b"};
        response.getWriter().printf(java.util.Locale.US, bar, obj);
    } // end doPost

    private static String doSomething(HttpServletRequest request, String param)
            throws ServletException, IOException {

        String bar = "safe!";
        java.util.HashMap<String, Object> map36618 = new java.util.HashMap<String, Object>();
        map36618.put("keyA-36618", "a_Value"); // put some stuff in the collection
        map36618.put("keyB-36618", param); // put it in a collection
        map36618.put("keyC", "another_Value"); // put some stuff in the collection
        bar = (String) map36618.get("keyB-36618"); // get it back out
        bar = (String) map36618.get("keyA-36618"); // get safe value back out

        return bar;
    }
}
