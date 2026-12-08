package hexlet.code.schemas;

public class NumberSchema extends BaseSchema<Integer> {
    private boolean isPositive = false;
    private Integer minRange = null;
    private Integer maxRange = null;

    @Override
    public NumberSchema required() {
        super.required();
        return this;
    }

    public NumberSchema positive() {
        this.isPositive = true;
        return this;
    }

    public NumberSchema range(int min, int max) {
        this.minRange = min;
        this.maxRange = max;
        return this;
    }

    @Override
    protected boolean validate(Integer value) {

        if (isPositive && value <= 0) {
            return false;
        }

        if (minRange != null && value < minRange) {
            return false;
        }
        if (maxRange != null && value > maxRange) {
            return false;
        }
        return true;
    }
}