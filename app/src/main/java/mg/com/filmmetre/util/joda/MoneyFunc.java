package mg.com.filmmetre.util.joda;

import org.jetbrains.annotations.NotNull;
import org.joda.money.CurrencyUnit;
import org.joda.money.Money;

import java.math.BigDecimal;

public class MoneyFunc {

    public static String setUSD(@NotNull BigDecimal money)
    {
        CurrencyUnit usd = CurrencyUnit.of("USD");
        return String.valueOf(Money.of(usd,money));
    }
}
