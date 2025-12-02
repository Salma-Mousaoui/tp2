import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class processDemo {
    public static void main(String[] args) {
               ProcessBuilder pb = new ProcessBuilder("ping", "-n", "3", "google.com");
               
        System.out.println("Commande : " + pb.command());
        try {
            Process process = pb.start();


            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(process.getInputStream()));
            BufferedReader stdErr = new BufferedReader(
                    new InputStreamReader(process.getErrorStream()));
                    

            String line;

            System.out.println("----- Sortie standard -----");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);

            }
              System.out.println("----- Sortie d'erreur -----");
            while ((line = stdErr.readLine())!=null) {
                System.out.println(line);
                
            }
            int exitCode = process.waitFor();

        } catch (IOException e) {
            System.err.println("Erreur lors du lancement du processus : " + e.getMessage());

        } catch (InterruptedException e) {
            System.err.println("Le thread courant a été interrompu : " + e.getMessage());
        }

    }
}
