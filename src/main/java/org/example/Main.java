package org.example;

import java.io.*;
import org.apache.commons.net.ftp.FTPClient;
import org.apache.commons.net.ftp.FTPReply;
import org.apache.commons.net.ftp.FTPFile;
import org.apache.commons.net.ftp.FTP;


import org.apache.commons.net.ftp.*;
import java.io.*;

public class Main {

    public static void main(String[] args) {

        String servidorFTP = "ftp.webcindario.com";
        String usuario = "geotorque";
        String password = "geotorque";

        FTPClient clienteFTP = new FTPClient();

        try {
            clienteFTP.connect(servidorFTP);
            int codResp = clienteFTP.getReplyCode();

            if (!FTPReply.isPositiveCompletion(codResp)) {
                System.out.println("ERROR: Conexión rechazada");
                return;
            }

            clienteFTP.enterLocalPassiveMode();
            clienteFTP.setFileType(FTP.BINARY_FILE_TYPE);

            if (!clienteFTP.login(usuario, password)) {
                System.out.println("ERROR: Login incorrecto");
                return;
            }

            System.out.println("Login correcto");

            String nuevaCarpeta = "desdeJava";
            boolean creada = clienteFTP.makeDirectory(nuevaCarpeta);
            System.out.println("Carpeta creada: " + creada);

            boolean cambiado = clienteFTP.changeWorkingDirectory(nuevaCarpeta);
            System.out.println("Entrando en carpeta: " + cambiado);

            String nombreArchivo = "desdeElPrograma.txt";
            InputStream datos = new ByteArrayInputStream("texto".getBytes());
            boolean subido = clienteFTP.storeFile(nombreArchivo, datos);
            datos.close();
            System.out.println("Archivo subido: " + subido);

            ByteArrayOutputStream salida = new ByteArrayOutputStream();
            boolean descargado = clienteFTP.retrieveFile(nombreArchivo, salida);
            System.out.println("Archivo descargado: " + descargado);

            System.out.println("Contenido del archivo:");
            System.out.println(salida.toString());

            System.out.println("\nContenido del directorio actual:");
            FTPFile[] archivos = clienteFTP.listFiles();
            for (FTPFile f : archivos) {
                System.out.println(" - " + f.getName());
            }

            clienteFTP.changeToParentDirectory();

            System.out.println("\nContenido del directorio padre:");
            FTPFile[] archivosPadre = clienteFTP.listFiles();
            for (FTPFile f : archivosPadre) {
                System.out.println(" - " + f.getName());
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                clienteFTP.disconnect();
            } catch (IOException ignored) {}
        }
    }
}

/*
public class Main {

    public static void main(String[] args) {

        // DATOS DIRECTOS
        String servidorFTP = "ftp.webcindario.com";
        String usuario = "geotorque";
        String password = "geotorque";

        FTPClient clienteFTP = new FTPClient();

        try {
            clienteFTP.connect(servidorFTP);
            int codResp = clienteFTP.getReplyCode();
            if (!FTPReply.isPositiveCompletion(codResp)) {
                System.out.printf("ERROR: Conexión rechazada con código de respuesta %d.\n", codResp);
                System.exit(2);
            }

            clienteFTP.enterLocalPassiveMode();
            clienteFTP.setFileType(FTP.BINARY_FILE_TYPE);

            boolean loginOK = clienteFTP.login(usuario, password);
            if (loginOK) {
                System.out.printf("INFO: Login con usuario %s realizado.\n", usuario);
            } else {
                System.out.printf("ERROR: Login con usuario %s rechazado.\n", usuario);
                return;
            }

            System.out.printf("INFO: Conexión establecida, mensaje de bienvenida del servidor:\n====\n%s\n====\n", clienteFTP.getReplyString());
            System.out.printf("INFO: Directorio actual en servidor: %s, contenidos:\n", clienteFTP.printWorkingDirectory());

            FTPFile[] fichServ = clienteFTP.listFiles();
            for(FTPFile f: fichServ) {
                String infoAdicFich = "";
                if(f.getType() == FTPFile.DIRECTORY_TYPE) {
                    infoAdicFich = "/";
                }
                else if(f.getType() == FTPFile.SYMBOLIC_LINK_TYPE) {
                    infoAdicFich = " -> " + f.getLink();
                }

                System.out.printf("%s%s\n", f.getName(), infoAdicFich);
            }

        } catch (IOException e) {
            System.out.println("ERROR: conectando al servidor");
            e.printStackTrace();
            return;
        } finally {
            if (clienteFTP != null) {
                try {
                    clienteFTP.disconnect();
                    System.out.println("INFO: conexión cerrada.");
                } catch (IOException e) {
                    System.out.println("AVISO: no se pudo cerrar la conexión.");
                }
            }
        }
    }
}


 */