package tp3DAR.ACTIVITE_B;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {

    // Adresse IP ou nom de domaine du serveur
    private static final String SERVER_IP = "192.168.1.15"; // ou l’adresse IP du serveur distant
    private static final int SERVER_PORT = 1234;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            // 🔹 Créer un objet InetAddress pour représenter l’adresse IP du serveur
            InetAddress serverAddress = InetAddress.getByName(SERVER_IP);

            // 🔹 Combiner l’adresse IP et le port dans un InetSocketAddress
            InetSocketAddress serverSocketAddress = new InetSocketAddress(serverAddress, SERVER_PORT);

            // 🔹 Créer la socket et se connecter à cette adresse
            Socket socket = new Socket();
            socket.connect(serverSocketAddress);

            System.out.println("Connecté au serveur " + serverSocketAddress);

            // 🔹 Préparer les flux d’entrée/sortie
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            // Lire le message de bienvenue du serveur
            String serverResponse = in.readLine();
            System.out.println(serverResponse);

            System.out.println("Tapez vos messages (tapez 'quit' pour quitter):");

            // 🔹 Thread pour lire les messages venant du serveur
            Thread readerThread = new Thread(() -> {
                try {
                    String response;
                    while ((response = in.readLine()) != null) {
                        System.out.println(response);
                    }
                } catch (IOException e) {
                    System.out.println("Connexion au serveur perdue.");
                }
            });
            readerThread.start();

            // 🔹 Boucle d’envoi des messages
            String userInput;
            while (true) {
                userInput = scanner.nextLine();
                out.println(userInput);

                if (userInput.equalsIgnoreCase("quit")) {
                    break;
                }
            }

            // 🔹 Fermeture
            scanner.close();
            socket.close();
            System.out.println("Déconnexion...");

        } catch (UnknownHostException e) {
            System.err.println("Hôte inconnu: " + SERVER_IP);

        } catch (IOException e) {
            System.err.println("Erreur de connexion: " + e.getMessage());
        }
    }
}
