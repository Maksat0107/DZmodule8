package Dzmodule8;
// Dzmodule8.java

// =====================
// DECORATOR PATTERN
// Report System
// =====================

interface IReport {
    String generate();
}

class SalesReport implements IReport {
    public String generate() {
        return "Sales Report: Order1 - $120, Order2 - $300, Order3 - $50";
    }
}

class UserReport implements IReport {
    public String generate() {
        return "User Report: User1, User2, User3";
    }
}

abstract class ReportDecorator implements IReport {

    protected IReport report;

    public ReportDecorator(IReport report) {
        this.report = report;
    }

    public String generate() {
        return report.generate();
    }
}

class DateFilterDecorator extends ReportDecorator {

    private String startDate;
    private String endDate;

    public DateFilterDecorator(IReport report, String startDate, String endDate) {
        super(report);
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public String generate() {
        return report.generate() +
                "\nFiltered by date: " + startDate + " - " + endDate;
    }
}

class SortingDecorator extends ReportDecorator {

    private String criteria;

    public SortingDecorator(IReport report, String criteria) {
        super(report);
        this.criteria = criteria;
    }

    public String generate() {
        return report.generate() +
                "\nSorted by: " + criteria;
    }
}

class CsvExportDecorator extends ReportDecorator {

    public CsvExportDecorator(IReport report) {
        super(report);
    }

    public String generate() {
        return report.generate() +
                "\nExported to CSV format";
    }
}

class PdfExportDecorator extends ReportDecorator {

    public PdfExportDecorator(IReport report) {
        super(report);
    }

    public String generate() {
        return report.generate() +
                "\nExported to PDF format";
    }
}



// =====================
// ADAPTER PATTERN
// Logistics System
// =====================

interface IInternalDeliveryService {

    void deliverOrder(String orderId);

    String getDeliveryStatus(String orderId);
}

class InternalDeliveryService implements IInternalDeliveryService {

    public void deliverOrder(String orderId) {
        System.out.println("Internal delivery started for order: " + orderId);
    }

    public String getDeliveryStatus(String orderId) {
        return "Internal delivery status for order " + orderId + ": Delivered";
    }
}



class ExternalLogisticsServiceA {

    public void shipItem(int itemId) {
        System.out.println("ServiceA shipping item: " + itemId);
    }

    public String trackShipment(int shipmentId) {
        return "ServiceA shipment status: In transit";
    }
}

class ExternalLogisticsServiceB {

    public void sendPackage(String packageInfo) {
        System.out.println("ServiceB sending package: " + packageInfo);
    }

    public String checkPackageStatus(String trackingCode) {
        return "ServiceB package status: Delivered";
    }
}



class LogisticsAdapterA implements IInternalDeliveryService {

    private ExternalLogisticsServiceA serviceA = new ExternalLogisticsServiceA();

    public void deliverOrder(String orderId) {
        serviceA.shipItem(Integer.parseInt(orderId));
    }

    public String getDeliveryStatus(String orderId) {
        return serviceA.trackShipment(Integer.parseInt(orderId));
    }
}

class LogisticsAdapterB implements IInternalDeliveryService {

    private ExternalLogisticsServiceB serviceB = new ExternalLogisticsServiceB();

    public void deliverOrder(String orderId) {
        serviceB.sendPackage("Package for order " + orderId);
    }

    public String getDeliveryStatus(String orderId) {
        return serviceB.checkPackageStatus(orderId);
    }
}



class DeliveryServiceFactory {

    public static IInternalDeliveryService getService(String type) {

        switch (type) {

            case "internal":
                return new InternalDeliveryService();

            case "serviceA":
                return new LogisticsAdapterA();

            case "serviceB":
                return new LogisticsAdapterB();

            default:
                throw new IllegalArgumentException("Unknown service");
        }
    }
}



// =====================
// MAIN CLASS
// =====================

public class Dzmodule8 {

    public static void main(String[] args) {

        System.out.println("=== REPORT SYSTEM ===");

        IReport report = new SalesReport();

        report = new DateFilterDecorator(report,"2024-01-01","2024-12-31");
        report = new SortingDecorator(report,"Amount");
        report = new CsvExportDecorator(report);

        System.out.println(report.generate());


        System.out.println("\n=== DELIVERY SYSTEM ===");

        IInternalDeliveryService service;

        service = DeliveryServiceFactory.getService("internal");
        service.deliverOrder("101");
        System.out.println(service.getDeliveryStatus("101"));

        service = DeliveryServiceFactory.getService("serviceA");
        service.deliverOrder("202");
        System.out.println(service.getDeliveryStatus("202"));

        service = DeliveryServiceFactory.getService("serviceB");
        service.deliverOrder("303");
        System.out.println(service.getDeliveryStatus("303"));
    }
}
