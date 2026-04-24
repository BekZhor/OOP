package lab6.lab6_3;


import java.text.DecimalFormat;

public class DepositLength {
    public static final DepositLength THREE_MONTH = new DepositLength(90);
    public static final DepositLength SIX_MONTH = new DepositLength(180);
    private int days;

    private DepositLength(int days) {
        this.days = days;
    }

    public int getDays() {
        return days;
    }


}
