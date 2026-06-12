import java.util.*;
class Document{
    private StringBuilder text;
    Document(){
        text=new StringBuilder();
    }
    void addText(String str){
        text.append(str);
    }
    void displayText(){
        System.out.println("Text: " +text);
    }
    void reverseText(){
        text.reverse();
        System.out.println("Text after reverse: " +text);
    }
    void deleteText(int start,int end){
        if (start>=0&&end<=text.length()&&start<end){
            text.delete(start, end);
            System.out.println("Text after delete: " +text);
        } else{
            System.out.println("Invalid Index");
        }
    }
    void clearText(){
        text.setLength(0);
        System.out.println("Text Cleared");
    }
}
public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        Document doc=new Document();
        while(true){
            System.out.println("\n1. Add Text");
            System.out.println("2. Display Text");
            System.out.println("3. Reverse Text");
            System.out.println("4. Delete Text");
            System.out.println("5. Clear Text");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();
            if (choice==1){
                System.out.print("Enter Text: ");
                String str = sc.nextLine();
                doc.addText(str);
            }
            else if(choice==2){
                doc.displayText();
            }
            else if(choice==3){
                doc.reverseText();
            }
            else if(choice==4){
                System.out.print("Enter Start Index: ");
                int start=sc.nextInt();
                System.out.print("Enter End Index: ");
                int end=sc.nextInt();
                doc.deleteText(start,end);
            }
            else if(choice==5){
                doc.clearText();
            }
            else if(choice==6){
                System.out.println("Exiting...");
                break;
            }
            else{
                System.out.println("Invalid Choice");
            }
        }
    }
}