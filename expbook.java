import java.util.Scanner;
class book{

    String title,author;
    int price;
    static String libraryname="General Library";

    book(String t,String a,int p){
        title=t;
        author=a;
        price=p;
    }

    book(String t,String a){
        title=t;
        author=a;
        price=0;
    }

    void calcdiscount(int percentage){
        if(price==0){
            System.out.println("price not available");
        }else{
            int a=(price)*percentage/100;
            int p=price-a;
            if(p<0){
                p=0;
            }
            
            System.out.println("discounted price is "+p);
        }
    }

    void calcdiscount(int percentage,int coupen){
        if(price==0){
            System.out.println("price not available");
        }else{
            int a=((price)*percentage/100)+coupen;
            int p=price-a;
            if(p<0){
                p=0;
            }
            
            System.out.println("discounted price after applying coupen is "+p);
        } 
    }

    static book compare(book c1,book c2){
        if(c1.price<=c2.price){
            return c1;
        }else{
            return c2;
        }
    }

    static void updatelibrary(String name){
        libraryname=name;
    }

    void display(){
        System.out.println("\n title: "+title+"\n author: "+author+"\n price: "+price);
    }

}

public class expbook{
    public static void main(String []args){
        Scanner s = new Scanner(System.in);

        System.out.println("enter library name");
        String libraryname = s.nextLine();
        book.updatelibrary(libraryname);

        System.out.println("enter no. of book");
        int n;
        n = s.nextInt();
        s.nextLine();

        book[] bk=new book[n];
        for(int i=0;i<n;i++){
            System.out.println("enter detail of book "+(i+1));
            System.out.println("title: ");
            String t = s.nextLine();
            System.out.println("author: ");
            String a = s.nextLine();
            System.out.println("price(-1 if price not available): ");
            int p = s.nextInt();
            s.nextLine();
        
            if(p>=0){
                bk[i] =new book(t,a,p);
            }else{
                bk[i] =new book(t,a);
            }
        }
        System.out.println("enter discount percentage");
        int percentage = s.nextInt();
        System.out.println("eneter coupen amount ");
        int coupen = s.nextInt();
        book cheap = null;
        for(int i=0;i<n;i++){
            if(bk[i].price!=0){
                cheap = bk[i];
                break;
            }
        }
        for(int i=0;i<n;i++){
            if(bk[i].price==0){
                continue;
            }
            cheap = book.compare(cheap, bk[i]);
        }
        
        System.out.println("\n cheapest book details");
        if (cheap != null) {
            for(int i=0;i<n;i++){
                if(cheap.price==bk[i].price){
                    System.out.println("\n library: "+book.libraryname);                
                    bk[i].display();
                    bk[i].calcdiscount(percentage);
                    bk[i].calcdiscount(percentage,coupen);
                }
            }
        } else {
            System.out.println("No book with price available to compare.");
        }
    }
}