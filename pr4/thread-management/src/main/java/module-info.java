module thread.management {
    requires order.processing;
    requires order.storage;
    requires javafaker;
    requires java.sql;

    exports com.pr3.threads;
}
