package online_store;

import online_store.store.StatementFormatter;

public class Main {
    public static void main(String[] args) {

        StatementFormatter formatter = new StatementFormatter();
        formatter.generateTextStatement();
    }

}