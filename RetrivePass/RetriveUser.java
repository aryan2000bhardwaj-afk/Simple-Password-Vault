package RetrivePass;

import java.io.*;
import java.util.*;

import Encyption.EncyptDecypt;


public class RetriveUser {

    public static String getPassword(String username) {
        try 
         {
            EncyptDecypt decryptor = new EncyptDecypt();
            BufferedReader br = new BufferedReader(new FileReader("Total_Users_Details.txt"));
            String line;
            while ((line = br.readLine()) != null) {
                if (line.startsWith(username + ":")) {
                     String encryptedPass = line.substring(line.indexOf(":") + 1);  // ":" ke baad
                    String originalPass = decryptor.decryptPassword(encryptedPass);  // Decrypt
                    br.close();
                    return originalPass;
                }
            }
            br.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
