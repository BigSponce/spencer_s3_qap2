package Task1;

public class Money {
    private long dollars;
    private long cents;

    public Money(double amount) {
        this.dollars = (long) amount;
        this.cents = Math.round((amount - this.dollars) * 100);
    }

    public Money(Money otherMoney) {          
            this.dollars = otherMoney.dollars;
            this.cents = otherMoney.cents;
        }

    public Money add(Money otherMoney) {            
            long totalCents = (this.dollars + otherMoney.dollars) * 100 + (this.cents + otherMoney.cents);
            long newDollars = totalCents / 100;
            long newCents = totalCents % 100;
            return new Money(newDollars + newCents / 100.0);
    }

    public Money subtract(Money otherMoney) {           
            long thisTotalCents = this.dollars * 100 + this.cents;
            long otherTotalCents = otherMoney.dollars * 100 + otherMoney.cents;
            long resultCents = thisTotalCents - otherTotalCents;
            long newDollars = resultCents / 100;
            long newCents = resultCents % 100;
            return new Money(newDollars + newCents / 100.0);
    }

    public int compareTo(Money otherMoney) {
            long thisTotalCents = this.dollars * 100 + this.cents;
            long otherTotalCents = otherMoney.dollars * 100 + otherMoney.cents;
            return Long.compare(thisTotalCents, otherTotalCents);
    }

    public boolean equals(Money otherMoney) {
        if (this == otherMoney) return true;
        if (otherMoney == null) return false;
        return this.dollars == otherMoney.dollars && this.cents == otherMoney.cents;
    }

    public String toString() { // toString method to make it readable. For some reason the output looked like: "Balance: Task1.Money@764c12b6"
        return String.format("$%d.%02d", dollars, cents);
    }
    
}
