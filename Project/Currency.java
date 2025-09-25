public class Currency {
    private String code;   // รหัสสกุลเงิน เช่น "USD"
    private String name;   // ชื่อเต็ม เช่น "United States Dollar"
    private double rate;   // อัตราแลกเปลี่ยน เทียบกับฐาน เช่น 36.5 (THB)

    public Currency(String code, String name, String string, double rate) {
        this.code = code;
        this.name = name;
        this.rate = rate;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    @Override
    public String toString() {
        return code + " - " + name + " : Rate = " + rate;
    }
}