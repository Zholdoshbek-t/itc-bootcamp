package hw.hw_sanjar4;

public class Dicsount {
    public static void main(String[] args) {
        int price = 150000;
        int discount = 0;
        if (2000 <= price && price <= 4999) { discount = 5; }
        // не пиши таким видом, что в первом условие цифра идет первой, а во втором условии второй
        // не читабельно
        // пиши if (price >= 2000 && price < 5000), это намного читабельней
        else if (5000 <= price && price <= 9999) { discount = 10; }
        // else if (price >= 5000 && price < 10000)
        else if ( 10000 <= price ) { discount = 15; }
        // else if (price >= 10000)

        int result = price - (price * discount / 100);
        System.out.printf("Цена без скидки: %d\n", price);
        System.out.printf("Процент скидки: %d\n", discount);
        System.out.printf("Итог: %d\n", result);
    }
}
