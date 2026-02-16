@RestController
@RequestMapping("products")
public class ProductController{

    List<Product> li=new List<>();

    li.add(new Product(101,"iphone11",58000,10));
    li.add(new Product(102,"phone123",111,10));
    li.add(new Product(103,"bOOK",7823,14));
    li.add(new Product(104,"IPAD",7823,13));
    li.add(new Product(105,"wTCH",09123,41));
    li.add(new Product(106,"book",89123,21));

    public List<Product> getAllProduct() {
        return li;
    }

    @PostMapping
    public String createProduct(@RequestBody Product p)
    {
        li.add(p);
        return "Product created...";
    }

    @PutMapping
    public ResponseEntity<String>updateProduct(@RequestBody Product update)
    {
        ResponseEntity<String> reponse=null;
        for(Product existing:li)
        {
            if(update.getPid()==existing.getPid()){
                existing.setName(update.getName());
                existing.setName(update.getPrice());
                existing.setQty(update.);
            }
        }
    }



    @GetMapping("/{productId}")
    public ResponseEntity<Product> getPRoductById(@PathVariable int productId)
    {
        for()
        {
            if(p.getid()==productId)return new ResponseEntity<Product>(p,HttpStatus.OK);
        }
    }


}
