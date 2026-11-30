package br.com.suportHub.SuportHub.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class HomeTest {

    @GetMapping 
    public String homTes(){
        return "<!DOCTYPE html>\n" + //
                        "<html lang=\"pt-BR\">\n" + //
                        "<head>\n" + //
                        "    <meta charset=\"UTF-8\">\n" + //
                        "    <title>Teste Home</title>\n" + //
                        "    <style>\n" + //
                        "        body {\n" + //
                        "            font-family: sans-serif;\n" + //
                        "            display: flex;\n" + //
                        "            justify-content: center;\n" + //
                        "            align-items: center;\n" + //
                        "            height: 100vh;\n" + //
                        "            margin: 0;\n" + //
                        "            background: #f4f4f9;\n" + //
                        "        }\n" + //
                        "        .box {\n" + //
                        "            background: white;\n" + //
                        "            padding: 2rem;\n" + //
                        "            border-radius: 8px;\n" + //
                        "            box-shadow: 0 2px 6px rgba(0,0,0,0.1);\n" + //
                        "            text-align: center;\n" + //
                        "        }\n" + //
                        "        button {\n" + //
                        "            padding: 8px 16px;\n" + //
                        "            background: #2563eb;\n" + //
                        "            color: white;\n" + //
                        "            border: none;\n" + //
                        "            border-radius: 4px;\n" + //
                        "            cursor: pointer;\n" + //
                        "        }\n" + //
                        "    </style>\n" + //
                        "</head>\n" + //
                        "<body>\n" + //
                        "    <div class=\"box\">\n" + //
                        "        <h1>Home de Teste</h1>\n" + //
                        "        <p>Endpoint funcionando corretamente.</p>\n" + //
                        "        <button onclick=\"alert('Funcionando!')\">Testar</button>\n" + //
                        "    </div>\n" + //
                        "</body>\n" + //
                        "</html>";
    }
}
