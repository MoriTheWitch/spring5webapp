package guru.springframework.spring5webapp;

public  class Money implements Expression {
    protected int amount;
    protected String currency;

    public Money(int amount, String currency) {
        this.amount = amount;
        this.currency = currency;
    }
    protected String currency(){
        return currency;
    }

    public static Money dollar(int amount) {
        return new Money(amount, "USD");
    }

    public static Money franc(int amount) {
        return new Money(amount, "CHF");
    }

    @Override
    public Money reduce(String toCurrency) {
        return this;
    }

    public Money times(int mult) {
        return new Money(mult*amount, this.currency);
    }

    @Override
    public boolean equals(Object obj) {
        Money money = (Money)obj;
        return (amount == money.amount && this.currency == money.currency());
    }

    public Expression plus(Money toAdd){
        return new Sum(this, toAdd);
        }


}
