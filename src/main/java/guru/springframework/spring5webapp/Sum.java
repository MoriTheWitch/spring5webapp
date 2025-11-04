package guru.springframework.spring5webapp;

public class Sum implements Expression {
    Money augmend;
    Money addend;

    public Sum(Money augmend, Money addend) {
        this.augmend = augmend;
        this.addend = addend;
    }

    public Money reduce(String toCurrency) {
        int amount = augmend.amount + addend.amount;
        return new Money(amount, toCurrency);
    }
}
