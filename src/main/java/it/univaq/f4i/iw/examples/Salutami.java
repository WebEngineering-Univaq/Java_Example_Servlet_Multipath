package it.univaq.f4i.iw.examples;

import it.univaq.f4i.iw.framework.utils.ServletHelpers;
import it.univaq.f4i.iw.framework.result.HTMLResult;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Map;
import java.util.regex.Pattern;

/**
 *
 * @author Giuseppe Della Penna
 */
public class Salutami extends HttpServlet {

    public static final Map<String, String> GREETINGS = Map.of(
            "italiano", "Ciao",
            "inglese", "Hello",
            "francese", "Bonjour",
            "spagnolo", "Hola",
            "tedesco", "Hallo",
            "svedese", "Hej",
            "greco", "Γειά σου",
            "giapponese", "こんにちは",
            "coreano", "안녕하세요"
    );

    private void action_saluta(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HTMLResult result = new HTMLResult(getServletContext());
        result.setTitle("Salutami!");
        result.setBody("<p>Hello!</p>");
        result.activate(request, response);
    }

    private void action_saluta_ancora(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HTMLResult result = new HTMLResult(getServletContext());
        result.setTitle("Salutami!");
        result.setBody("<p>Hello again!</p>");
        result.activate(request, response);
    }

    private void action_saluta_lingua(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String hello = "I don't speak this language!";
        if (request.getAttribute("lingua") != null && GREETINGS.containsKey(request.getAttribute("lingua").toString().toLowerCase().strip())) {
            hello = GREETINGS.get(request.getAttribute("lingua").toString().toLowerCase().strip());
        }
        hello = Pattern.compile("^.").matcher(hello.toLowerCase()).replaceFirst(m -> m.group().toUpperCase());
        HTMLResult result = new HTMLResult(getServletContext());
        result.setTitle("Salutami!");
        result.setBody("<p>" + hello + "!</p>");
        result.activate(request, response);
    }

    protected void processRequest(HttpServletRequest request, HttpServletResponse response) {
        try {
            //segmento di path che segue il contesto (come da url-pattern)
            //path segment following context (as from url-pattern)
            String path = request.getServletPath();
            //per le url che finiscono con "*", il segmento di path che fa match con l'asterisco, oppure null
            //for urls ending with "*", the path segment matching the asterisk, otherise null
            String info = request.getPathInfo();

            switch (path) {
                case "/salutami":
                    action_saluta(request, response);
                    break;
                case "/salutami/ancora":
                    action_saluta_ancora(request, response);
                    break;
                case "/salutami/in":
                    if (info != null && !info.equals("/")) {
                        request.setAttribute("lingua", info.substring(1));
                    }
                    action_saluta_lingua(request, response);
                    break;
                default:
                    response.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (Exception ex) {
            request.setAttribute("exception", ex);
            ServletHelpers.handleError(request, response, getServletContext());
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);

    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);

    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "A kind servlet";

    }// </editor-fold>
}
