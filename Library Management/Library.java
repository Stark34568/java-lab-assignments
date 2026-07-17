import java.util.Scanner;
public class Library{
    public static void main(String[]args){
        int x,choice;
        Scanner sc = new Scanner(System.in);
        long[] id = new long[100];
        long input;
        String[] bookname = new String[100];
        String[] author = new String[100];
        int[] quantity = new int[100];
        boolean found=false;
        do{
            choice=0;
            System.out.println("Enter your choice:\n1.Add Books\n2.Delete Books\n3.Update Books\n4.Search Books\n5.Return Books\n6.Display Books\n7.Exit");
            x=sc.nextInt();
            switch(x){
                case 1:
                    System.out.println("Enter the number of books to add");
                input=sc.nextInt();
                for(int i=0;i<input;i++){
                    System.out.println("Enter book details for book " + (i+1));
                    System.out.println("Enter book id:");
                    id[i]=sc.nextLong();
                    sc.nextLine();
                    System.out.println("Enter book name:");
                    bookname[i]=sc.next();
                    System.out.println("Enter author name:");
                    author[i]=sc.next();
                    System.out.println("Enter quantity:");
                    quantity[i]=sc.nextInt();
                }
                System.out.println("Books added successfully");
                System.out.println("Do you want to perform more operations?\n1.Yes\n2.No");
                choice=sc.nextInt();
                input=0;
                break;
            case 2:
                System.out.println("Enter the book id to delete:");
                input=sc.nextLong();
                for(int i=0;i<id.length;i++){
                    if(id[i]==input){
                        found=true;
                        id[i]=0;
                        bookname[i]=null;
                        author[i]=null;
                        quantity[i]=0;
                        System.out.println("Book deleted successfully");
                        break;
                    }
                }
                if(!found){
                    System.out.println("Book not found");
                }
                System.out.println("Do you want to perform more operations?\n1.Yes\n2.No");
                choice=sc.nextInt();
                input=0;
                break;
            case 3: 
                System.out.println("Enter the book id to update:");
                input=sc.nextLong();
                sc.nextLine();
                for(int i=0;i<id.length;i++){
                    if(id[i]==input){
                        found=true;
                        System.out.println("Enter new book name:");
                        bookname[i]=sc.nextLine();
                        System.out.println("Enter new author name:");
                        author[i]=sc.nextLine();
                        System.out.println("Enter new quantity:");
                        quantity[i]=sc.nextInt();
                        System.out.println("Book updated successfully");
                        break;
                    }
                }
                if(!found){
                    System.out.println("Book not found");
                }
                System.out.println("Do you want to perform more operations?\n1.Yes\n2.No");
                choice=sc.nextInt();
                input=0;
                break;
            case 4:
                System.out.println("Enter the book id to search:");
                input=sc.nextLong();
                for(int i=0;i<id.length;i++){
                    if(id[i]==input){
                        found=true;
                        System.out.println("Book found:");
                        System.out.println("Book ID: " + id[i]);
                        System.out.println("Book Name: " + bookname[i]);
                        System.out.println("Author: " + author[i]);
                        System.out.println("Quantity: " + quantity[i]);
                        break;
                    }
                }
                if(!found){
                    System.out.println("Book not found");
                }
                System.out.println("Do you want to perform more operations?\n1.Yes\n2.No");
                choice=sc.nextInt();
                input=0;
                break;
            case 5:
                System.out.println("Enter the book id to return:");
                input=sc.nextLong();
                for(int i=0;i<id.length;i++){
                    if(id[i]==input){
                        quantity[i]++;
                        System.out.println("Book returned successfully");
                        found=true;
                        break;
                    }
                }
                if(!found){
                    System.out.println("Book not found");
                }
                System.out.println("Do you want to perform more operations?\n1.Yes\n2.No");
                choice=sc.nextInt();
                input=0;
                break;
            case 6:
                System.out.println("Books in the library:");
                for(int i=0;i<id.length;i++){
                    if(id[i]!=0){
                        System.out.println("Book ID: " + id[i]);
                        System.out.println("Book Name: " + bookname[i]);
                        System.out.println("Author: " + author[i]);
                        System.out.println("Quantity: " + quantity[i]);
                        System.out.println();
                    }
                }
                System.out.println("Do you want to perform more operations?\n1.Yes\n2.No");
                choice=sc.nextInt();
                break;
            case 7:
                System.out.println("Exiting the program");
                System.exit(0);
                break;
            default:
                System.out.println("Invalid choice");
                System.out.println("Do you want to perform more operations?\n1.Yes\n2.No");
                choice=sc.nextInt();
                break;
        }
    }while(choice==1);
    }
}