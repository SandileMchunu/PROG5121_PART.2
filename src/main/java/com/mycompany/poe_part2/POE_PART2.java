/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.poe_part2;
import javax.swing.JOptionPane;
import java.util.*; 
import java.io.*;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject; 


/**

 * @author RC_Student_Lab
 */
public class POE_PART2 {
   private static boolean exit;
   private static int Total_messages = 0; 
   private static int Message_count; 
   private static int messageCounter = 0;
   static final JSONArray messageStorage = new JSONArray();
   

public static void main (String []args){   
    // Login loop 
    boolean loggedIn = false; 
    while (!loggedIn) { 
        loggedIn = login ("","");
    }
   
    while (!exit){ 
        String [] Options = {"Deliver message","Show Recently Delivered Message","Chancel"}; 
        int Choice = JOptionPane.showOptionDialog(null, "Chose an option:","QuickChat Menu",
                JOptionPane. DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, Options, Options [0]); 
        switch (Choice) { 
            case 0: sendMessage (); 
            break; 
            case 1: showRecentlySentMessages(); 
            break; 
            case 2: //Chancel 
                exit = true; 
                break; 
            default: JOptionPane.showMessageDialog(null,"Wrong Option"); 
            break;
        } 
    }
}
     
    static boolean login(String administrator, String password){ 
    String User_name = JOptionPane.showInputDialog("Write Username:"); 
    String pass_word = JOptionPane.showInputDialog("Write password:"); 
     
    if ("administrator".equals(User_name) && "5678".equals(pass_word)){ 
        return true; 
    } else { 
        JOptionPane.showConfirmDialog(null,"Login Unsuccessful");
        return false;
    }
    
    }
    static void sendMessage(){ 
     long messageId = 10000000000L + new Random().nextInt(900000000); 
     messageCounter++; 
      
     String recipient = JOptionPane.showInputDialog("Write recipient number (+CCXXXXXXXXXX):");
     
     String message = JOptionPane.showInputDialog("Write your message (max 250 chars) :"); 
     if (message == null || message.length()> 250){ 
         JOptionPane.showMessageDialog(null,"Please write a message of less than 250 characters."); 
         return;
     }
     
      
    String [] words = message.trim().split("\\s+");
    String hash = String.format("%02d:%s%s",Long.valueOf(Long.toString(messageId).substring(0,2)), 
            messageCounter, 
            words[0].toUpperCase(), 
            words.length> 1? words[words.length-1].toUpperCase():""); 
    
    String [] actions = {"Deliver","Ignore","Score"}; 
    int action = JOptionPane.showOptionDialog(null, 
            "Choice what to do with this message:", 
            "Message Options", 
            Total_messages, Message_count,null, actions, actions[0]); 
    
    if (action == 1)  { 
     JOptionPane.showMessageDialog(null,"Message Disregarded");
     return;
} 
    JSONObject jsonMessage= new JSONObject(); 
    jsonMessage.put("MessageID", messageId); 
    jsonMessage.put("MessageHash", hash); 
    jsonMessage.put("Recipient", recipient); 
    jsonMessage.put("Message", message); 
    
    if (action == 2) { 
     messageStorage.add(jsonMessage); 
       JOptionPane.showMessageDialog(null,"Message stored"); 
       return;
}
   
   Total_messages++;
    
    JOptionPane.showMessageDialog(null, 
            """ 
            Message Delivered! 
            "Message ID: """ + message + "\n" +  
            "Recipient:" + recipient +"\n"+ 
            "Message: " + message);
     
            
}  
    
    static void  saveMessageToJSON(){ 
        try (FileWriter file = new FileWriter ("storedMessage.json")){ 
            file.write(messageStorage.toJSONString()); 
            file.flush(); 
            System.out.println("Stored messages saved to storedMessages.json");
        } 
      catch (IOException e) { 
          e.printStackTrace(); 
                     
      } 
    } 
 private static String CheckReciient (String recipient){
     if (recipient == null || !recipient.matches("\\+\\d{9,12}")) { 
         JOptionPane.showMessageDialog(null,"Wrong number. Must include international code and be <= 12 digits."); 
         return null;
     } 
     return recipient;
 } 
 static void showRecentlySentMessages() { 
     if (messageStorage.isEmpty()) { 
        JOptionPane.showMessageDialog(null,"No message has been delivered"); 
        return;
     }
 }  

    {
 StringBuilder output = new StringBuilder("Stored Messages:\n\n"); 
 for (Object obj : messageStorage) { 
    JSONObject msg = (JSONObject) obj; 
    output.append("ID:").append(msg.get("MessageID")).append("\n")
            .append("Recipient:").append(msg.get("Recipient")).append("\n")
            .append("Message: ").append(msg.get("Message")).append("\n")
            .append("---\n");
}  
 JOptionPane.showMessageDialog(null, output.toString());
}
}

    

