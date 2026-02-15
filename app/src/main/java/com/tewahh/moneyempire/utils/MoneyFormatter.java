package com.tewahh.moneyempire.utils;

import java.text.DecimalFormat;

public class MoneyFormatter {

    /**
     * Format a double value to currency style (e.g., 1,234,567,890.12)
     */
    public static String format(double value) {
        DecimalFormat formatter = new DecimalFormat("#,###.##");
        return formatter.format(value);
    }

    /**
     * Format with a $ sign
     */
    public static String formatWithDollar(double value) {
        return "$" + format(value);
    }
}
