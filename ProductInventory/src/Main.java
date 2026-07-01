//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner sc = new Scanner(System.in);
    int n = Integer.parseInt(IO.readln());

    while(n-- > 0) {
        int id = sc.nextInt(); sc.nextLine();
        String name = IO.readln();
        double price = sc.nextDouble();
        int quantity = sc.nextInt();
        Product product = new Product(id, name, price, quantity);

        System.out.println(product.getId()+" "+product.getName()+" "+product.getPrice()+" "+product.getQuantity());
        int discount = sc.nextInt();
        product.applyDiscount(discount);
        System.out.println(product.getPrice());
    }
}
