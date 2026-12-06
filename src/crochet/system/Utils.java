/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package crochet.system;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 *
 * @author lbh20b
 */
public class Utils {
    public boolean presenceCheck(String text){
        if(text.equals("")){
            return false;
        }
        return true;
    }
    
    public boolean rangeCheck(int num, int min, int max){
        if(num>=min && num<=max){
            return true;
        }
        return false;
    }
    
    public boolean lengthCheck(String text, boolean equalto, int num){
        if(equalto){
            if(text.length()==num){
                return true;
            }
            return false;
        }
        else{
            if(text.length()>num){
                return true;
            }
            return false;
        }
    }
    
    public boolean typeCheck(String num, String datatype){
        if(datatype.equals("Int")){
            int number = 0;
            try{
                number = Integer.parseInt(num);
                return true;
            }
            catch(NumberFormatException e){
                return false;
            }
        }
        else if(datatype.equals("Float")){
            float number = 0;
            try{
                number = Float.parseFloat(num);
                return true;
            }
            catch(NumberFormatException e){
                return false;
            }
        }
        return false;
    }
    
    public int getID(String filename) throws FileNotFoundException, IOException{
        try{
            FileReader fr = new FileReader(filename);
            BufferedReader br = new BufferedReader(fr);
            String id = br.readLine();
            int intid;
            try{
                intid = Integer.parseInt(id);
                FileWriter fw = new FileWriter(filename,false);
                BufferedWriter bw = new BufferedWriter(fw);
                bw.write(String.valueOf(intid+1));
                bw.close();
                return intid;
            }
            catch(NumberFormatException e){
                FileWriter fw = new FileWriter(filename,false);
                BufferedWriter bw = new BufferedWriter(fw);
                bw.write("1");
                bw.close();
                return 0;
            }
            
        }
        catch(FileNotFoundException e){
            FileWriter fw = new FileWriter(filename,false);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write("1");
            bw.close();
            return 0;
            
        }
    }
    
    public void writeToFile(String filename, String data) throws IOException{
        FileWriter fw = new FileWriter(filename,true);
        BufferedWriter br = new BufferedWriter(fw);
        br.write(data);
        br.newLine();
        br.close();
    }
    
    
    public int countReports(String adviceid) throws FileNotFoundException, IOException{
        FileReader fr = new FileReader("Advice.txt");
        BufferedReader br = new BufferedReader(fr);
        int count = 0;
        String line;
        while((line=br.readLine())!=null){
            String items[] = line.split(",");
            if(items[1].equals(adviceid)){
                count ++;
            }
        }
        return count;
    }
  
    public String getAllFileContent(String filename) throws FileNotFoundException, IOException{
        FileReader fr = new FileReader(filename);
        BufferedReader br = new BufferedReader(fr);
        String content = "";
        String line;
        while((line=br.readLine())!=null){
            String[] items = line.split(",");
            String[] details = new String[10];
                for(int i=0; i<10; i++){
                    details[i] = items[i];
                    
                }
                String StringDetails = String.join(",", details);
            content = content+"\n"+StringDetails;
        }
        return content;
    }
    
    //https://codingtechroom.com/question/java-replace-line-in-text-file - for string builder 
    
    public void editFileContent(String filename, int id, String changedRow) throws FileNotFoundException, IOException{
        FileReader fr = new FileReader(filename);
        BufferedReader br = new BufferedReader(fr);
        StringBuilder newContent = new StringBuilder();
        String line;
        while((line=br.readLine())!=null){
            String items[] = line.split(",");
            if(Integer.parseInt(items[0])==id){
                newContent.append(changedRow);
            }
            else{
                newContent.append(line);
            }
            newContent.append(System.lineSeparator());  //new line
        }
        
        FileWriter fw = new FileWriter(filename, false);
        BufferedWriter bw = new BufferedWriter(fw);
        bw.write(newContent.toString());
        bw.close();
    }
    
    public void deleteRecord(String filename, int id) throws FileNotFoundException, IOException{
        FileReader fr = new FileReader(filename);
        BufferedReader br = new BufferedReader(fr);
        StringBuilder newContent = new StringBuilder();
        String line;
        while((line=br.readLine())!=null){
            String items[] = line.split(",");
            if(Integer.parseInt(items[0])==id){
                
            }
            else{
                newContent.append(line);
                newContent.append(System.lineSeparator());  //new line
            }
        }
        
        FileWriter fw = new FileWriter(filename, false);
        BufferedWriter bw = new BufferedWriter(fw);
        bw.write(newContent.toString());
        bw.close();}
    
    public String[] getProductRecordbyId(String searchid){
        String[] result = new String[9];
        ProductsRecord retrieved = Data.productMap.get(searchid);
        if(retrieved!=null){
            result = new String[]{String.valueOf(retrieved.id()),String.valueOf(retrieved.itemname()),String.valueOf(retrieved.description()),String.valueOf(retrieved.price()),String.valueOf(retrieved.sizeunit()),String.valueOf(retrieved.size()),String.valueOf(retrieved.type()),String.valueOf(retrieved.quantity()),String.valueOf(retrieved.seller()),String.valueOf(retrieved.rating())};
        }
        return result;
        
    }
    
     public String[] getAdviceRecordbyId(String searchid){
        String[] result = new String[6];
        AdviceRecord retrieved = Data.adviceMap.get(searchid);
        if(retrieved!=null){
            result = new String[]{String.valueOf(retrieved.id()), String.valueOf(retrieved.title()), String.valueOf(retrieved.content()),String.valueOf(retrieved.type()), String.valueOf(retrieved.adviser()), String.valueOf(retrieved.noReports())};
        }
        return result;
        
    }
    
    public String getBasketItemQuantity(String basketid){
        String quantity = "1";
        BasketRecord retrieved = Data.basketMap.get(basketid);
        if(retrieved!=null){
            quantity = String.valueOf(retrieved.quantity());
        }
        return quantity;
    }
    
    public boolean dateFormat(String date){ // mm/yy for expiry date
        if(date.contains("/")){
           String[] items = date.split("/");
           if(items.length==2){
               int month = 0;
               int year =0;
               try{
                   month = Integer.parseInt(items[0]);
                   
                   year = Integer.parseInt(items[1]);
                   
                   
                   if(month>0 && month<13 && String.valueOf(items[1]).length()==2){
                       return true;
                   }
               }
               catch(NumberFormatException e){}
           }
        }
        return false;
        
    }
    
    public boolean sortCodeFormat(String code){
        //00-00-00
        if(code.contains("-")){
           String[] items = code.split("-");
           if(items.length==3){
               int num1 = 0;
               int num2 = 0;
               int num3 = 0;
               try{
                   num1 = Integer.parseInt(items[0]);
                   num2 = Integer.parseInt(items[1]);
                   num3 = Integer.parseInt(items[2]);
                   if(items[0].length()==2 && items[1].length()==2 && items[2].length()==2){
                       return true;
                   }
               }
               catch(NumberFormatException e){}
           }
        }
        return false;
    }
    
    public boolean EmailFormat(String email){
        if(email.contains("@") && email.split("@").length==2){
            if(email.endsWith(".com") || email.endsWith(".co.uk") || email.endsWith(".net")){
                if(!email.startsWith("@") && !email.startsWith(".")){
                    return true;
                }
            }
        }
        return false;
    }
    
    public boolean PasswordFormat(String password){
        if(password.length()>=10){
            boolean upper = false;
            boolean lower = false;
            boolean number =false;
            boolean special = false;
            //https://www.tutorialspoint.com/java/lang/character_isuppercase.htm - using the character methods
            for(int i=0; i<password.length();i++){
                char current = password.charAt(i);
                if(Character.isUpperCase(current)){
                    upper = true;
                }
                else if(Character.isLowerCase(current)){
                    lower = true;
                }
                else if(Character.isDigit(current)){
                    number = true;
                }
                else if(!Character.isLetterOrDigit(current) && !Character.isWhitespace(current) ){  //check if its a special character (by checking its not anything else)
                    special = true;
                }
            }
            
            if(upper && lower && number && special){
                return true;
            }
        }
        return false;
    }
    
    public boolean PostCodeFormat(String postcode){ //LL00 0AA
        if(postcode.length()==8 && postcode.split(" ").length==2){
            if(Character.isLetter(postcode.charAt(0)) && Character.isLetter(postcode.charAt(1)) && Character.isLetter(postcode.charAt(6)) && Character.isLetter(postcode.charAt(7))){
                if(Character.isDigit(postcode.charAt(2)) && Character.isDigit(postcode.charAt(3)) && Character.isDigit(postcode.charAt(5))){
                    return true;
                }
            }
        }
        return false;
    }
    
    public boolean PhoneNoFormat(String phone){
        if(phone.length()==11){
            boolean allNumbers = true;
            for(int i=0; i<phone.length(); i++){
                if(!Character.isDigit(phone.charAt(i))){
                    allNumbers = false;
                }
            }
            if(allNumbers){
                return true;
            }
        }
        return false;
    }
    
    public String returnUserRecord(String username) throws FileNotFoundException, IOException{ 
        FileReader fr = new FileReader("User.txt"); //will need to change file name to Users when there is an authentication
        BufferedReader br = new BufferedReader(fr);
        String line;
        while((line=br.readLine())!=null){
            String items[] = line.split(",");
            if(items[0].equals(username)){
                return line;
            }
        }
        return "";
    }
    
    public void editUserFileContent(String filename, String username, String changedRow) throws FileNotFoundException, IOException{
        FileReader fr = new FileReader(filename);
        BufferedReader br = new BufferedReader(fr);
        StringBuilder newContent = new StringBuilder();
        String line;
        while((line=br.readLine())!=null){
            String items[] = line.split(",");
            if(items[0].equals(username)){
                newContent.append(changedRow);
            }
            else{
                newContent.append(line);
            }
            newContent.append(System.lineSeparator());  //new line
        }
        
        FileWriter fw = new FileWriter(filename, false);
        BufferedWriter bw = new BufferedWriter(fw);
        bw.write(newContent.toString());
        bw.close();
    }
    
}
