package net.nezerit6.industrialage.energy;

import java.math.BigDecimal;
import java.math.MathContext;

public final class EnergyFormat {
    private static final String PREFIXES = " kMGTPE";

    private EnergyFormat() {
    }

    public static String si(long value) {
        BigDecimal number = BigDecimal.valueOf(value).round(new MathContext(3));
        int prefix = 0;
        while (number.abs().compareTo(BigDecimal.valueOf(1000)) >= 0 && prefix < PREFIXES.length() - 1) {
            number = number.movePointLeft(3).round(new MathContext(3));
            prefix++;
        }
        String text = number.stripTrailingZeros().toPlainString();
        return prefix == 0 ? text : text + PREFIXES.charAt(prefix);
    }
}