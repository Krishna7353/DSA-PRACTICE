package com;
class  Node{
    int data;
    Node next;
    Node back;
    Node(int data , Node next1,Node back1){
        this.data = data;
        this.next=next1;
        this.back=back1;
    }
    Node(int data1){
        this.data=data1;
        this.next=null;
        this.back=null;
    }
}
public class DoublyLinkedList {
 static  Node  convertDD(int arr[]){
        Node head = new Node(arr[0]);
        Node prev= head;
        for(int i=1;i<arr.length;i++){
             Node temp = new Node(arr[i],null,prev);
             prev.next=temp;
             prev=temp;
        }
        return head;
    }
   static  void print(Node head) {
       while (head != null) {
           System.out.print(head.data + " ");
           head = head.next;
       }
   }
 private  static Node DeleteHead(Node head){
     if(head==null || head.next==null){
         return  null;
     }
          Node prev = head;
          head = head.next;
          head.back=null;
          prev.next=null;
        return head;
    }

   private static  Node  DeleteTail(Node head){
     if(head==null || head.next==null){
         return null ;
     }
     Node tail = head;
     while(tail.next!=null){
         tail=tail.next;
     }
     Node tailBack= tail.back;
     tailBack.next=null;
     tail.back=null;
     return head;
    }
    private static Node deleteKthElement(Node head, int k){
     Node temp= head;
     int cnt =0;
     while(temp!=null){
         cnt++;
         if(cnt==k){
             break;
         }
      temp=temp.next;
     }
     Node front = temp.next;
     Node prev=temp.back;

     if(front==null && prev==null){
         return  null;
     }
   else if(prev==null){
      return DeleteHead(head);
     }
   else if(front==null){
      return DeleteTail(head);
     }
   else {
       prev.next=front;
       front.back=prev;
       temp.next=null;
       front.back=null;
     }
     return head;
    }

    private static void deleteNode(Node temp){
    Node prev= temp.back;
    Node front = temp.next;
    if(front==null){
        prev.next=null;
        temp.back=null;
        return ;
    }
    prev.next=front;
    front.back=prev;
    temp.next=null;
    temp.back=null;
    }
    public static void main(String[] args) {
        int [] arr={5,3,2,9};
     Node head = convertDD(arr);
//      head = deleteKthElement(head,3);
        deleteNode(head.next.next);
     print(head);
    }
}
