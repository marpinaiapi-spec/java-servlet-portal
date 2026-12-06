package com.acme.portal.endpoints;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(value = "/trustbound-00/PortalEndpoint00670")
public class PortalEndpoint00670 extends HttpServlet {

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
        String param = scr.getTheParameter("PortalEndpoint00670");
        if (param == null) param = "";

        String bar = param;
        if (param != null && param.length() > 1) {
            StringBuilder sbxyz42704 = new StringBuilder(param);
            bar = sbxyz42704.replace(param.length() - "Z".length(), param.length(), "Z").toString();
        }

        // javax.servlet.http.HttpSession.putValue(java.lang.String^,java.lang.Object)
        request.getSession().putValue(bar, "10340");

        response.getWriter()
                .println(
                        "Item: '"
                                + com.acme.portal.common.Utils.encodeForHTML(bar)
                                + "' with value: 10340 saved in session.");
    }
}
