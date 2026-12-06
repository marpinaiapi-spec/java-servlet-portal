package com.acme.portal.endpoints;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(value = "/hash-02/PortalEndpoint02393")
public class PortalEndpoint02393 extends HttpServlet {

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
        String param = scr.getTheParameter("PortalEndpoint02393");
        if (param == null) param = "";

        String bar = doSomething(request, param);

        try {
            java.util.Properties portalprops = new java.util.Properties();
            portalprops.load(
                    this.getClass().getClassLoader().getResourceAsStream("portal.properties"));
            String algorithm = portalprops.getProperty("hashAlg1", "SHA512");
            java.security.MessageDigest md = java.security.MessageDigest.getInstance(algorithm);
            byte[] input = {(byte) '?'};
            Object inputParam = bar;
            if (inputParam instanceof String) input = ((String) inputParam).getBytes();
            if (inputParam instanceof java.io.InputStream) {
                byte[] strInput = new byte[1000];
                int i = ((java.io.InputStream) inputParam).read(strInput);
                if (i == -1) {
                    response.getWriter()
                            .println(
                                    "This input source requires a POST, not a GET. Incompatible UI for the InputStream source.");
                    return;
                }
                input = java.util.Arrays.copyOf(strInput, i);
            }
            md.update(input);

            byte[] result = md.digest();
            java.io.File fileTarget =
                    new java.io.File(
                            new java.io.File(com.acme.portal.common.Utils.TESTFILES_DIR),
                            "passwordFile.txt");
            java.io.FileWriter fw =
                    new java.io.FileWriter(fileTarget, true); // the true will append the new data
            fw.write(
                    "hash_value="
                            + org.owasp.esapi.ESAPI.encoder().encodeForBase64(result, true)
                            + "\n");
            fw.close();
            response.getWriter()
                    .println(
                            "Sensitive value '"
                                    + org.owasp
                                            .esapi
                                            .ESAPI
                                            .encoder()
                                            .encodeForHTML(new String(input))
                                    + "' hashed and stored<br/>");

        } catch (java.security.NoSuchAlgorithmException e) {
            System.out.println("Problem executing hash - TestCase");
            throw new ServletException(e);
        }

        response.getWriter()
                .println(
                        "Hash Test java.security.MessageDigest.getInstance(java.lang.String) executed");
    } // end doPost

    private static String doSomething(HttpServletRequest request, String param)
            throws ServletException, IOException {

        // Chain a bunch of propagators in sequence
        String a24492 = param; // assign
        StringBuilder b24492 = new StringBuilder(a24492); // stick in stringbuilder
        b24492.append(" SafeStuff"); // append some safe content
        b24492.replace(
                b24492.length() - "Chars".length(),
                b24492.length(),
                "Chars"); // replace some of the end content
        java.util.HashMap<String, Object> map24492 = new java.util.HashMap<String, Object>();
        map24492.put("key24492", b24492.toString()); // put in a collection
        String c24492 = (String) map24492.get("key24492"); // get it back out
        String d24492 = c24492.substring(0, c24492.length() - 1); // extract most of it
        String e24492 =
                new String(
                        org.apache.commons.codec.binary.Base64.decodeBase64(
                                org.apache.commons.codec.binary.Base64.encodeBase64(
                                        d24492.getBytes()))); // B64 encode and decode it
        String f24492 = e24492.split(" ")[0]; // split it on a space
        com.acme.portal.common.ThingInterface thing =
                com.acme.portal.common.ThingFactory.createThing();
        String g24492 = "barbarians_at_the_gate"; // This is static so this whole flow is 'safe'
        String bar = thing.doSomething(g24492); // reflection

        return bar;
    }
}
