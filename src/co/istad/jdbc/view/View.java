package co.istad.jdbc.view;

import co.istad.jdbc.model.Product;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.Table;


import java.util.List;

public class View {
    public static void main(String[] args) {
        System.out.println("WELL COME TO JDBC SYSTEM");
        System.out.println(" 1: Read");
        System.out.println(" 2: Creat");
        System.out.println(" 3: Update");
        System.out.println(" 4: Delete");
    }
    public static void printAppMenu() {
        Table table = new Table(1, BorderStyle.UNICODE_ROUND_BOX_WIDE);
        table.addCell("               Application Menu                ");
        table.addCell("   1)List All  2)Search  3)Add new  4)Update   ");
        table.addCell("               5)Delete  0)Exit                ");
        print(table.render(), true);
    }

    public static void table(List<Product> item) {
        Table table = new Table(6, BorderStyle.UNICODE_ROUND_BOX_WIDE);

        table.addCell("ID");
        table.addCell("CODE");
        table.addCell("NAME");
        table.addCell("PRICE");
        table.addCell("QTY");
        table.addCell("IS_DELETED");

        for (Product items : item) {
            table.addCell(String.valueOf(items.getId()));
            table.addCell(items.getCode());
            table.addCell(items.getName());
            table.addCell(items.getPrice().toString());
            table.addCell(String.valueOf(items.getQty()));
            table.addCell(String.valueOf(items.getDeleted()));
        }

        print(table.render(), true);
    }

    public static void print(String text, boolean isNewLine) {
        if (isNewLine)
            System.out.println(text);
        else
            System.out.print(text);
    }


}
