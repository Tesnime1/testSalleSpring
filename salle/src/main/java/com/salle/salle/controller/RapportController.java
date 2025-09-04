package com.salle.salle.controller;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.util.JRLoader;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletResponse;

import java.io.InputStream;
import java.sql.Connection;
import java.util.HashMap;

import javax.sql.DataSource;


@RestController

public class RapportController {
    @Autowired
private DataSource dataSource;
     @GetMapping("/rapport")
    public void generateReport(HttpServletResponse response) {
        try ( Connection conn = dataSource.getConnection())
               {

            // Charger le rapport .jasper déjà compilé
       InputStream jasperStream = getClass()
        .getResourceAsStream("/reports/rapport2.jasper");

if (jasperStream == null) {
    throw new RuntimeException("Fichier rapport introuvable !");
}

JasperReport jasperReport = (JasperReport) JRLoader.loadObject(jasperStream);

            // Paramètres (si besoin)
            HashMap<String, Object> params = new HashMap<>();

            // Remplir le rapport
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, conn);

            // Configurer la réponse HTTP
            response.setContentType("application/pdf");
            response.setHeader("Content-Disposition", "inline; filename=reservations.pdf");

            // Envoyer le PDF au navigateur
            JasperExportManager.exportReportToPdfStream(jasperPrint, response.getOutputStream());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
