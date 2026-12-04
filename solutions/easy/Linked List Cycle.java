// Title: Linked List Cycle
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/linked-list-cycle/

        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;

            if(slow==fast){

                return true;
            }
        }
        return false;
    }
}
