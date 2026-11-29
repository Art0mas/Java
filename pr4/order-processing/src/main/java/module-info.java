module order.processing {
    requires static lombok;
    requires javafaker;
    requires java.sql;

    exports com.pr3.processing.model;
    exports com.pr3.processing.service;
    exports com.pr3.processing.exception;
}
