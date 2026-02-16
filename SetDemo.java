import java.util.HashSet;
import java.util.Set;

class Product
{
    String name;

    public Product(String name) {
        this.name = name;
    }

    @Override
    public int hashCode() {
        // TODO Auto-generated method stub
        return super.hashCode();
    }
}

class SetDemo
{
    public static void main(String[] args) {
        
        Set<Product> set=new HashSet<>();
        set.add(new Product("Book"));
        set.add(new Product("Hook"));
        set.add(new Product("Book"));
        System.out.println(set);
    }
}