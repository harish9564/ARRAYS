class books {
    String Name;
    String Author;
    int Price;
    int Quantity;

    void showDetails(){
        System.out.println("Book Name: " + Name);
        System.out.println("Author: " + Author);
        System.out.println("Price: " + Price);
        System.out.println("Quantity: " + Quantity);
    }
}
public class book {
    
    
    public static void main(String[] args) {
        books book1 = new books();
        book1.Name = "Java";
        book1.Author = "Salman";
        book1.Price = 500;
        book1.Quantity = 10;

        books book2 = new books();
        book2.Name = "Python";
        book2.Author = "Aswin";
        book2.Price = 600;
        book2.Quantity = 20;

        books book3 = new books();
        book3.Name  = "HTML";
        book3.Author = "Malli";
        book3.Price = 700;
        book3.Quantity = 30;

        books book4 = new books();
        book4.Name = "C++";
        book4.Author = "Sreejith";
        book4.Price = 800;
        book4.Quantity = 40;

        books book5 = new books();
        book5.Name = "C";
        book5.Author = "Moideen";
        book5.Price = 950;
        book5.Quantity = 65;

        book1.showDetails();
        book2.showDetails();
        book3.showDetails();
        book4.showDetails();
        book5.showDetails();
    }
}
