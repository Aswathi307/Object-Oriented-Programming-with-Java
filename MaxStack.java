import java.util.Scanner;
class Stack {
    private int arr[] = new int[10];
    private int top=-1;
    public boolean isFull(){
        return top==9;
    }
    public boolean isEmpty(){
        return top==-1;
    }
    public void push(int value){
        if(isFull()){
            System.out.println("Stack is overflow");
        }
        else{
            arr[++top]=value;
            System.out.println("pushed value: "+value);
        }
    }
    public void pop(){
        if(isEmpty()){
            System.out.println("stack is under flow");
        }
        else{
            System.out.println("popped"+arr[top--]);
        }
    }
    public void peek(){
        if(isEmpty()){
            System.out.println("stack underflow");
        }
        else{
            System.out.println("Top element"+arr[top]);
        }
    }
    public void display(){
        if(isEmpty()){
            System.out.println("Stack is underflow");
        }
        else{
            System.out.println("Stack element");
            for(int i=top;i>=0;i--){
                System.out.println(arr[i]);
            }
            System.out.println();
        }
    }
}
public class MaxStack{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Stack st=new Stack();
        int choice;
        do{
            System.out.println("--------Stack operation--------");
            System.out.println("1.push\n2.pop\n3.peek\n4.display\n5.exit");
            System.out.println("Enter your choice:");
            choice=sc.nextInt();
            switch(choice){
                case 1:
                    System.out.println("enter the value");
                    int value=sc.nextInt();
                    st.push(value);
                    break;
                case 2:
                    st.pop();
                    break;
                case 3:
                    st.peek();
                    break;
                case 4:
                    st.display();
                    break;
                case 5:
                    System.out.println("Program exit");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }
        while (choice !=5);
    }
}

    
    
    

