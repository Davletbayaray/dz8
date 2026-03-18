interface Beverage {
    String getDescription();
    double getCost();
}


class Espresso implements Beverage {
    public String getDescription() { return "Эспрессо"; }
    public double getCost() { return 500.0; }
}

class Tea implements Beverage {
    public String getDescription() { return "Шай"; }
    public double getCost() { return 300.0; }
}

class Latte implements Beverage {
    public String getDescription() { return "Латте"; }
    public double getCost() { return 700.0; }
}

class Mocha implements Beverage {
    public String getDescription() { return "Мокко"; }
    public double getCost() { return 800.0; }
}


abstract class BeverageDecorator implements Beverage {
    protected Beverage beverage;

    public BeverageDecorator(Beverage beverage) {
        this.beverage = beverage;
    }

    public String getDescription() {
        return beverage.getDescription();
    }

    public double getCost() {
        return beverage.getCost();
    }
}


class Milk extends BeverageDecorator {
    public Milk(Beverage beverage) { super(beverage); }

    @Override
    public String getDescription() { return beverage.getDescription() + ", Сүт"; }

    @Override
    public double getCost() { return beverage.getCost() + 150.0; }
}

class Sugar extends BeverageDecorator {
    public Sugar(Beverage beverage) { super(beverage); }

    @Override
    public String getDescription() { return beverage.getDescription() + ", Қант"; }

    @Override
    public double getCost() { return beverage.getCost() + 50.0; }
}

class WhippedCream extends BeverageDecorator {
    public WhippedCream(Beverage beverage) { super(beverage); }

    @Override
    public String getDescription() { return beverage.getDescription() + ", Көпіршітілген кілегей"; }

    @Override
    public double getCost() { return beverage.getCost() + 200.0; }
}

class Syrup extends BeverageDecorator {
    public Syrup(Beverage beverage) { super(beverage); }

    @Override
    public String getDescription() { return beverage.getDescription() + ", Сироп"; }

    @Override
    public double getCost() { return beverage.getCost() + 100.0; }
}



interface IPaymentProcessor {
    void processPayment(double amount);
}


class PayPalPaymentProcessor implements IPaymentProcessor {
    public void processPayment(double amount) {
        System.out.println("PayPal арқылы төлем өңделуде: " + amount + " тг.");
    }
}


class StripePaymentService {
    public void makeTransaction(double totalAmount) {
        System.out.println("Stripe сервисі арқылы транзакция жасалды: " + totalAmount + " тг.");
    }
}


class StripePaymentAdapter implements IPaymentProcessor {
    private StripePaymentService stripeService;

    public StripePaymentAdapter(StripePaymentService service) {
        this.stripeService = service;
    }

    @Override
    public void processPayment(double amount) {
        // Методты адаптациялау
        stripeService.makeTransaction(amount);
    }
}


class KaspiBankApi {
    public void sendMoney(double sum) {
        System.out.println("Kaspi.kz арқылы аударым жіберілді: " + sum + " тг.");
    }
}

class KaspiPaymentAdapter implements IPaymentProcessor {
    private KaspiBankApi kaspiApi;

    public KaspiPaymentAdapter(KaspiBankApi api) {
        this.kaspiApi = api;
    }

    @Override
    public void processPayment(double amount) {
        kaspiApi.sendMoney(amount);
    }
}




public class BeverageAndPaymentSystem {
    public static void main(String[] args) {

        System.out.println("=== 1-БӨЛІМ: ДЕКОРАТОР (Кафе жүйесі) ===");


        Beverage myDrink = new Latte();
        myDrink = new Milk(myDrink);
        myDrink = new Sugar(myDrink);
        myDrink = new Syrup(myDrink);

        System.out.println("Тапсырыс: " + myDrink.getDescription());
        System.out.println("Жалпы құны: " + myDrink.getCost() + " тг.");


        Beverage mochaWithCream = new WhippedCream(new Mocha());
        System.out.println("\nТапсырыс: " + mochaWithCream.getDescription());
        System.out.println("Жалпы құны: " + mochaWithCream.getCost() + " тг.");


        System.out.println("\n=== 2-БӨЛІМ: АДАПТЕР (Төлемдерді интеграциялау) ===");

        double orderTotal = myDrink.getCost();


        IPaymentProcessor paypal = new PayPalPaymentProcessor();
        paypal.processPayment(orderTotal);


        StripePaymentService stripeService = new StripePaymentService();
        IPaymentProcessor stripeAdapter = new StripePaymentAdapter(stripeService);
        stripeAdapter.processPayment(orderTotal);


        KaspiBankApi kaspiApi = new KaspiBankApi();
        IPaymentProcessor kaspiAdapter = new KaspiPaymentAdapter(kaspiApi);
        kaspiAdapter.processPayment(orderTotal);
    }
}