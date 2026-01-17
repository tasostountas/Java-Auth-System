import java.io.*;

public class SessionManager {
    private static final String SESSION_FILE = "session.txt";

    public static void saveSession(String username, String role){
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(SESSION_FILE))){
            writer.write(username + "," + role);
        }catch (IOException e){
            System.out.println("Could not save session: " + e.getMessage());
        }

    }

    public static String[] loadSession(){
        File file = new File(SESSION_FILE);
        if(!file.exists()) return null;

        try(BufferedReader reader = new BufferedReader (new FileReader(file))){
            String line = reader.readLine();
            if(line !=null && line.contains(",")){
                return  line.split(",");
            }
        }catch (IOException e){
            System.out.println("Could not load session: " + e.getMessage());
        }
        return null;
    }

    public static void clearSession(){
        File file = new File(SESSION_FILE);
        if (file.exists()) file.delete();
    }
}
