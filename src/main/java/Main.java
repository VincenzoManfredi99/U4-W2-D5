import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.OptionalDouble;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        Customer c1 = new Customer(1L, "Mario", 1);
        Customer c2 = new Customer(2L, "Luigi", 2);
        Customer c3 = new Customer(3L, "Anna", 2);


        Product p1 = new Product(1, "Ubik", "Books", 120.0);
        Product p2 = new Product(2, "Lotr", "Books", 90.0);
        Product p3 = new Product(3, "Bibbia", "Books", 0.50);
        Product p4 = new Product(4, "PlayStation", "Boys", 950);
        Product p5 = new Product(5, "Processore", "Boys", 340);
        Product p6 = new Product(6, "Pupazzo", "Baby", 4);
        Product p7 = new Product(7, "Ciuccio", "Baby", 3);

        List<Product> prodotti = List.of(p1, p2, p3, p4, p5, p6);

        Order o1 = new Order(
                1,
                "Consegnato",
                LocalDate.of(2021, 2, 10),
                LocalDate.of(2021, 2, 12),
                List.of(p6, p1),
                c1
        );

        Order o2 = new Order(
                2,
                "Spedito",
                LocalDate.of(2021, 2, 25),
                LocalDate.of(2021, 3, 1),
                List.of(p7, p2),
                c2
        );

        Order o3 = new Order(
                3,
                "Consegnato",
                LocalDate.of(2021, 3, 15),
                LocalDate.of(2021, 3, 18),
                List.of(p3, p1),
                c3
        );

        Order o4 = new Order(
                4,
                "Spedito",
                LocalDate.of(2021, 4, 5),
                LocalDate.of(2021, 4, 10),
                List.of(p5, p3),
                c2
        );

        Order o5 = new Order(
                5,
                "Spedito",
                LocalDate.of(2021, 4, 20),
                LocalDate.of(2021, 4, 25),
                List.of(p2, p5),
                c1
        );

        List<Order> orders = List.of(o1, o2, o3, o4, o5);

        // Esercizio 1
        System.out.println(" ");
        System.out.println("++++++++++++++++Esercizio n1+++++++++++");
        System.out.println(" ");

        Map<String, List<Order>> ordersByCustomer = orders.stream().collect(Collectors.groupingBy(o -> o.getCustomer().getName()));

        System.out.println(ordersByCustomer);

        System.out.println(" ");

        System.out.println("++++++++++++++++Esercizio n2+++++++++++");

        System.out.println(" ");

        // Esercizio 2

        Map<Customer, Double> sommaAcquistiPerCliente = orders.stream().collect(Collectors.groupingBy(Order::getCustomer, Collectors.summingDouble(o -> o.getProducts().stream().mapToDouble(Product::getPrice).sum())));

        System.out.println("La somma degli acquisti per ogni cliente è questa: " + sommaAcquistiPerCliente);


        //Esercizio 3

        System.out.println(" ");
        System.out.println("++++++++++++++++Esercizio n3+++++++++++");
        System.out.println(" ");

        List<Product> prodottiCostosi = prodotti.stream().sorted(Comparator.comparing(Product::getPrice).reversed()).limit(3).toList();
        System.out.println("I 3 prodotti più costosi sono: " + prodottiCostosi);

        OptionalDouble prodottoPiuCostoso = prodotti.stream().mapToDouble(Product::getPrice).max();

        if (prodottoPiuCostoso.isPresent()) {
            System.out.println("Il prodotto più costoso è: " + prodottoPiuCostoso.getAsDouble());
        } else System.out.println("Non è stato possibile risalire ai prodotti");

        Product prodottoPiuCaro = prodotti.stream().max(Comparator.comparing(Product::getPrice)).get();

        System.out.println("Il prodotto più caro è: " + prodottoPiuCaro);


        // Esercizio 4

        System.out.println(" ");
        System.out.println("++++++++++++++++Esercizio n4+++++++++++");
        System.out.println(" ");

        OptionalDouble averageOrder = orders.stream().mapToDouble(o -> o.getProducts().stream().mapToDouble(Product::getPrice).sum()).average();

        if (averageOrder.isPresent()) {
            System.out.println("Il prezzo medio è: " + averageOrder.getAsDouble());
        } else System.out.println("Non è stato possibile risalire ai prodotti");

        // Esercizio 5

        System.out.println(" ");
        System.out.println("++++++++++++++++Esercizio n5+++++++++++");
        System.out.println(" ");

        Map<String, List<Product>> prodottiPerCategoria = prodotti.stream().collect(Collectors.groupingBy(Product::getCategory));
        System.out.println(prodottiPerCategoria);

        Map<String, Double> sommaPerCategoria = prodotti.stream().collect(Collectors.groupingBy(Product::getCategory, Collectors.summingDouble(Product::getPrice)));
        System.out.println(sommaPerCategoria);
    }
}

