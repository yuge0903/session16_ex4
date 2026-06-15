import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Product> products =
                new ArrayList<>();


        products.add(
                new Product(
                        "Bàn phím",150
                )
        );

        products.add(
                new Product(
                        "Chuột",80
                )
        );

        products.add(
                new Product(
                        "Tai nghe",200
                )
        );


        ProductProcessor processor =
                new ProductProcessorImpl();



        if (processor.hasExpensiveProduct(products)) {

            System.out.println(
                    "Có sản phẩm đắt tiền (>100)"
            );

        } else {

            System.out.println(
                    "Không có sản phẩm đắt tiền"
            );
        }



        double total =
                processor.calculateTotalValue(
                        products
                );

        System.out.println(
                "Tổng giá trị: "
                        + total
        );


        ProductProcessor.printProductList(
                products
        );
    }
}