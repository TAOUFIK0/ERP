package com.erp.simple;

import java.io.*;
import java.net.*;
import java.util.concurrent.*;

/**
 * Serveur HTTP simple pour démarrer rapidement l'ERP
 */
public class SimpleERPServer {
    private static final int PORT = 8080;
    private static final ExecutorService executor = Executors.newFixedThreadPool(10);
    
    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("=====================================");
            System.out.println("    SERVEUR ERP DEMARRE");
            System.out.println("    Port: " + PORT);
            System.out.println("    URL: http://localhost:" + PORT);
            System.out.println("=====================================");
            
            while (true) {
                Socket clientSocket = serverSocket.accept();
                executor.submit(new RequestHandler(clientSocket));
            }
        } catch (IOException e) {
            System.err.println("Erreur serveur: " + e.getMessage());
        }
    }
    
    static class RequestHandler implements Runnable {
        private Socket socket;
        
        public RequestHandler(Socket socket) {
            this.socket = socket;
        }
        
        @Override
        public void run() {
            try (BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                 PrintWriter out = new PrintWriter(socket.getOutputStream())) {
                
                String requestLine = in.readLine();
                if (requestLine != null) {
                    System.out.println("Requete: " + requestLine);
                    
                    // Lire les headers
                    while (in.readLine() != null && !in.readLine().isEmpty()) {
                        // Ignorer les headers pour l'instant
                    }
                    
                    // Réponse simple
                    String response = generateResponse(requestLine);
                    
                    out.println("HTTP/1.1 200 OK");
                    out.println("Content-Type: application/json");
                    out.println("Access-Control-Allow-Origin: *");
                    out.println("Access-Control-Allow-Methods: GET, POST, PUT, DELETE");
                    out.println("Access-Control-Allow-Headers: Content-Type, Authorization");
                    out.println("Content-Length: " + response.length());
                    out.println();
                    out.println(response);
                    out.flush();
                }
            } catch (IOException e) {
                System.err.println("Erreur requete: " + e.getMessage());
            } finally {
                try {
                    socket.close();
                } catch (IOException e) {
                    // Ignorer
                }
            }
        }
        
        private String generateResponse(String requestLine) {
            String[] parts = requestLine.split(" ");
            String method = parts[0];
            String path = parts[1];
            
            if (path.equals("/") || path.equals("/index.html")) {
                return generateIndexPage();
            } else if (path.startsWith("/api/products")) {
                return generateProductsAPI(method);
            } else if (path.startsWith("/api/customers")) {
                return generateCustomersAPI(method);
            } else if (path.startsWith("/api/auth")) {
                return generateAuthAPI(method);
            } else {
                return "{\"error\": \"Page non trouvee\", \"path\": \"" + path + "\"}";
            }
        }
        
        private String generateIndexPage() {
            return "<!DOCTYPE html><html><head><title>ERP System</title></head>"
                 + "<body><h1>Systeme ERP</h1>"
                 + "<p>Le serveur ERP est actif!</p>"
                 + "<h2>API Disponibles:</h2>"
                 + "<ul>"
                 + "<li><a href='/api/products'>/api/products</a> - Gestion des produits</li>"
                 + "<li><a href='/api/customers'>/api/customers</a> - Gestion des clients</li>"
                 + "<li><a href='/api/auth'>/api/auth</a> - Authentification</li>"
                 + "</ul></body></html>";
        }
        
        private String generateProductsAPI(String method) {
            return "["
                 + "{\"id\":1,\"name\":\"Ordinateur Portable\",\"price\":899.99,\"quantity\":50},"
                 + "{\"id\":2,\"name\":\"Souris\",\"price\":29.99,\"quantity\":200},"
                 + "{\"id\":3,\"name\":\"Clavier\",\"price\":79.99,\"quantity\":150}"
                 + "]";
        }
        
        private String generateCustomersAPI(String method) {
            return "["
                 + "{\"id\":1,\"name\":\"Client A\",\"email\":\"clienta@example.com\",\"phone\":\"123456789\"},"
                 + "{\"id\":2,\"name\":\"Client B\",\"email\":\"clientb@example.com\",\"phone\":\"987654321\"}"
                 + "]";
        }
        
        private String generateAuthAPI(String method) {
            return "{\"token\":\"demo-jwt-token\",\"user\":{\"id\":1,\"username\":\"admin\",\"role\":\"ADMIN\"}}";
        }
    }
}
