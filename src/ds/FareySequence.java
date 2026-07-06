package ds;

/**
 * Part 2:
 */

public class FareySequence {

    private static class FractionNode {
        
    	int numerator;
        int denominator;
        FractionNode next;

        FractionNode(int numerator, int denominator) {
            
        	this.numerator = numerator;
            this.denominator = denominator;
        
        }
    }

    private FractionNode head;
    private int currentLevel = 1;

    public FareySequence() {
        // Initialize level 1 sequence: 0/1, 1/1
        head = new FractionNode(0, 1);
        head.next = new FractionNode(1, 1);
    
    }

    // Extend list to next level
    public void extend() {
        // TODO: Implement extend
    	currentLevel++;
        FractionNode curr = head;
       
        while (curr != null && curr.next != null) {
           
        	FractionNode next = curr.next;

        	//Komşu paydalarının toplamını mevcut seviyeyle kıyaslıyorum, 
        	//Eşit veya küçükse araya yeni kesir girer.
           
        	if (curr.denominator + next.denominator <= currentLevel) {
               
            	FractionNode node = new FractionNode (
                    
            	curr.numerator + next.numerator,
                curr.denominator + next.denominator
               
            	);
                
            	curr.next = node;
                node.next = next;

                //Burası eklenen node'u atlayıp sıradaki komşu çiftine geçmek için gerekli.
                curr = next;
           
            } 
            
            else {
                
            	curr = curr.next;
           
            }
        }
    }
    

    // Extend list to a specific level
    public void level(int n) {
        // TODO: Implement level extension
        if (n <= currentLevel) {
           
            return;
       
        }
        
        while (currentLevel < n) {
           
        	extend();
        
        }
    }

    // Shrink list by one level
    public void shrink() {
        // TODO: Implement shrink
    	 if (currentLevel <= 1) {
            
             return;
        
    	 }
         
         FractionNode curr = head;
         while (curr != null && curr.next != null) {
        	 
        	 //İşte burada da paydası mevcut seviyeye eşit olan node'u lğsteden çıkarıyorum.         
             if (curr.next.denominator == currentLevel) {
                 
                 curr.next = curr.next.next;
             } 
             
             else {
                 
            	 curr = curr.next;
             }
         }
        
         currentLevel--;
    }

    // print
    public void printSequence() {
        //TODO: Print the farey sequence
    	 FractionNode curr = head;
        
    	 while (curr != null) {
           
    		 System.out.print(curr.numerator + "/" + curr.denominator);
             
    		 if (curr.next != null) System.out.print(", ");
             curr = curr.next;
        
    	 }
         
    	 System.out.println();
   
    }  
}
    

