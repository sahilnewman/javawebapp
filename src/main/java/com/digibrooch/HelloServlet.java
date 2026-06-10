<html>
<head>
<title>DigiBroch DevOps Project</title>
</head>

<body>

<h1>Welcome to DigiBroch DevOps CI/CD Project</h1>

<h2>Application deployed successfully through Jenkins Pipeline</h2>

</body>
</html>package com.digibroch;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class HelloServlet extends HttpServlet {

    public void doGet(HttpServletRequest req,
                      HttpServletResponse res)
            throws IOException {

        PrintWriter out = res.getWriter();

        out.println("Hello DevOps World");
    }
}