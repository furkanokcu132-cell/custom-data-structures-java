package ds;

/**
 * Part 3:
 */

public class TaskManager {

    // Task node
    private static class Task {
       
    	int taskID;
        String taskName;
        Task next;

        Task(int taskID, String taskName) {
         
        	this.taskID = taskID;
            this.taskName = taskName;
       
        }

        @Override
        public String toString() {
            
        	return "Task " + taskID + " : " + taskName;
        
        }
    }

    // Queue implementation
    private static class Queue {
       
    	private Task front;
        private Task rear;

        public void enqueue(Task task) {
            // TODO
        	if ( rear == null) {
        		//Boş olduğu için hem ilk hem son eleman aynı olur!
        		front = rear = task;
        	
        	}
        	
        	else {
        	  	//Böyle olursa da atama yaparım.
        		rear.next = task;
        		rear = task;
        		
        	}
        }

        public Task dequeue() {
            // TODO
            if (isEmpty()) {
            	
            	return null;
           
            }
           
            //Front'u geçici olarak atıyorum, 
            //Ardından diğer frontu next ile alıyorum, 
            //Eğerki front boş çıkarsa rear da boş demektir!
            //Geçici olarak atadığıma return ediyorum.
            Task temporary = front;
           
            front = front.next;
           
            if (front == null) {
            	
            	rear = null;
           
            }
           
            return temporary;
        
        }

        public boolean isEmpty() {
            // TODO
            return front == null;
       
        }
    }

    // BST node for completed tasks
    private static class BSTNode {
        
    	Task task;
        BSTNode left;
        BSTNode right;

        BSTNode(Task task) {
            
        	this.task = task;
       
        }
    }

    private Queue taskQueue = new Queue();
    private BSTNode tree;

    // Insert completed task into BST
    public void insert(Task task) {
        // TODO
    	//Kısacası küçükse sola götürüyorum,
    	//Büyükse sağa götürüyorum,
    	//Boş ise de direkt oraya yerleştiriyorum.
    	
    	BSTNode nodeToInsert = new BSTNode(task);
       
    	if (tree == null) {
           
    		tree = nodeToInsert;
            return;
       
    	}
       
    	BSTNode current = tree;
       
    	while (true) {
           
    		if (task.taskID < current.task.taskID) {
                
    			if (current.left == null) { 
    				
    				current.left = nodeToInsert; 
    				return; 
    				
    			}               
    			
    			current = current.left;
           
    		} 
    		
    		else {
                
    			if (current.right == null) {
    				
    				current.right = nodeToInsert;
    				return;
    				
    			}
               
    			current = current.right;
           
    		}
        }   	
    }

    // Remove task from BST (for undo)
    public void remove(int taskID) {
        // TODO
    	  BSTNode parentNode = null;
          BSTNode nodeToRemove = tree;
          
          while (nodeToRemove != null && nodeToRemove.task.taskID != taskID) {
             
        	  parentNode = nodeToRemove;
              
        	  if (taskID < nodeToRemove.task.taskID) {
        		  
        		  nodeToRemove = nodeToRemove.left;
        	
        	  }
            
        	  else {
        		  
        		  nodeToRemove = nodeToRemove.right;
        	
        	  }
         
          }

          if (nodeToRemove == null) {
        	  
        	  return; 
          
          }

          if (nodeToRemove.left != null && nodeToRemove.right != null) {
             
        	  BSTNode successorParent = nodeToRemove;
              BSTNode replacerNode = nodeToRemove.right;
              
              while (replacerNode.left != null) {
                 
            	  successorParent = replacerNode;
            	  replacerNode = replacerNode.left;
              
              }
             
              nodeToRemove.task = replacerNode.task;
              nodeToRemove = replacerNode;
              parentNode = successorParent;
         
          }

          BSTNode replacementNode = (nodeToRemove.left != null) ? nodeToRemove.left : nodeToRemove.right;

          if (parentNode == null) {
             
        	  tree = replacementNode;
          
          } 
          
          else if (parentNode.left == nodeToRemove) {
              
        	  parentNode.left = replacementNode;
         
          }
          
          else {
              
        	  parentNode.right = replacementNode;
         
          }
    }

    // Traverse BST
    public void traverse() {
        
    	inorder(tree);
    
    }

    private void inorder(BSTNode current){
        // TODO: Apply inorder traversal
    	  if (current == null) {
    		  
    		  return;
    	 
    	  }
         
    	  inorder(current.left);
          System.out.println(current.task);
          inorder(current.right);
   
    }

    public void addTask(int taskID, String taskName) {
        // TODO: Create a task with the given name and ID and pass it to the queue
    	 Task task = new Task(taskID, taskName);
         taskQueue.enqueue(task);
   
    }

    public void processNext() {
        // TODO: Take the next task from the queue, and pass it to processTask()
    	if (taskQueue.isEmpty()) {
           
            return;
       
    	}
        
    	Task task = taskQueue.dequeue();
        processTask(task);
        insert(task);
    
    }

    public void undoTask(int taskId) {
        // TODO: Undo a completed task
    	 Task task = searchBST(tree, taskId);
         
    	 if (task == null) {
             
             return;
        
    	 }
        
    	 remove(taskId);
         task.next = null;
         taskQueue.enqueue(task);
   
    }

    private Task searchBST(BSTNode current, int taskID) {
        // TODO: Search for a specific task
    	 if (current == null) {
    		 
    		 return null;
    	
    	 }
       
    	 if (taskID == current.task.taskID) {
    		 
    		 return current.task;
    	
    	 }
        
    	 if (taskID < current.task.taskID) {
    		 
    		 return searchBST(current.left, taskID);
    	 
    	 }
         
         return searchBST(current.right, taskID);
    
    }

    public static void processTask(Task task) {
       
    	System.out.println("Processing: " + task);
       
    	try {
          
    		Thread.sleep(1000);
        
    	}
    	
    	catch (InterruptedException e) {
            
    		Thread.currentThread().interrupt();
        
    	}
    	
        System.out.println("Completed:  " + task);
    
    }
}
