//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

   Book b1 = new Book(" harry potter" , " rowling" , 25.5,2010);
   Book b2 = new Book(" HP", " Rowling");
   System.out.println(b1);
   System.out.println(b2);
   System.out.println("Equal? " + b1.equals(b2)); // true (title & author)


            }
        }


