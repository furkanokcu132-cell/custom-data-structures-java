package ds;

/**
 * Part 1: Unmatched Brackets
    * Implement a bracket checker that detects and corrects bracket errors in a given string using your own stack implementation.
    * Supported brackets: () [] {}
    * Must run in O(n) time.
 */
public class BracketChecker {

    private static class Node {
       
    	char character;
        Node next;
        Node(char character) {
           
        	this.character = character;
       
        }
    }

    // Stack implementation
    private static class Stack {
       
    	private Node top;

        public void push(char c) {
            // TODO: Implement push
        	//Yeni noede oluştur,
        	//Mevcut top'u next'e bağla,
        	//Top'u güncelle.
        	Node node = new Node(c);
        	node.next = top;
        	top = node;
        	
        }

        public char pop() {
            // TODO: Implement pop
        	//Top'un değerini al, bir sonrakine geç.
        	char f = top.character;
        	top = top.next;
            return f;
        
        }

        public char peek() {
            // TODO: Implement peek
        	return top.character;
            
        }

        public boolean isEmpty() {
            // TODO: Implement isEmpty
            return top == null;
       
        }
    }

    // Function to check and fix brackets
    public static String fixBrackets(String input) {
        // TODO: Implement bracket fixing logic using your Stack
        Stack stack = new Stack();
        char[] chars = input.toCharArray();

        for (int i = 0; i < chars.length; i++) {
           
        	char c = chars[i];

            if (c == '(' || c == '[' || c == '{') {
                
            	//Parantezleri açıyorum.
            	stack.push(c);

            } 
            
            else if (c == ')' || c == ']' || c == '}') {
                
            	if (stack.isEmpty()) {
                   
            		//Eşleşecek parantez yoksa kapama parantezini sil.
            		chars[i] = 0; 
               
            	} 
            	
            	else {
                   
            		char topChar = stack.peek();
                    boolean matches = (c == ')' && topChar == '(') || (c == ']' && topChar == '[') || (c == '}' && topChar == '{');
                   
                    if (matches) {
                        
                    	//Doğru eşleşme
                    	stack.pop();
                    
                    } 
                    
                    else {
                  
                    	//Yanlış kapama
                        if (topChar == '(') chars[i] = ')';
                       
                        else if (topChar == '[') chars[i] = ']';
                        
                        else chars[i] = '}';
                        
                        stack.pop();
                   
                    }
                }
            }
        }

        //Silinen karakterleri çıkarıyorum
        StringBuilder result = new StringBuilder();
       
        for (char c : chars) {
          
        	if (c != 0) {
        		
        		result.append(c);
        	
        	}
       
        }

        //Kapama parantezlerini ekliyorum.
        int closePos = result.length();
        
        for (int i = result.length() - 1; i >= 0; i--) {
           
        	char c = result.charAt(i);
            
        	if (c == ')' || c == ']' || c == '}' || c == '(' || c == '[' || c == '{') {
               
        		closePos = i + 1;
                break;
           
        	}
        }

        //Açık lalan parantez varsa kapatıyorum.
        StringBuilder closingBrackets = new StringBuilder();
       
        while (!stack.isEmpty()) {
           
        	char open = stack.pop();
           
        	if (open == '(') closingBrackets.append(')');
           
        	else if (open == '[') closingBrackets.append(']');
           
        	else closingBrackets.append('}');
      
        }

        result.insert(closePos, closingBrackets);

        String corrected = result.toString();
        System.out.println(corrected);
        return corrected;
    }   
}
        
    


