public class CurrencyConverter {

    private CurrencyManager currencyManager;

    public CurrencyConverter(CurrencyManager currencyManager) {
        this.currencyManager = currencyManager;
    }

    // แปลงเงินจาก fromCode ไปยัง toCode ตามจำนวน amount
    public double convert(String fromCode, String toCode, double amount) {
        Currency fromCurrency = currencyManager.getCurrency(fromCode);
        Currency toCurrency = currencyManager.getCurrency(toCode);

        if (fromCurrency == null || toCurrency == null) {
            throw new IllegalArgumentException("Invalid currency code");
        }

        double fromRate = fromCurrency.getRate();  // เช่น USD = 36.5
        double toRate = toCurrency.getRate();      // เช่น EUR = 39.8

        // แปลงจาก from → base (THB) → to
        double amountInBase = amount * fromRate;      // เป็น THB
        double convertedAmount = amountInBase / toRate;

        return convertedAmount;
    }
}
