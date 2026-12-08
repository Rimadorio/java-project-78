package hexlet.code.schemas;

public class StringSchema extends BaseSchema<String> {
    private int minLength = 0;
    private String containsSubstring = null;


    @Override
    public StringSchema required() {
        super.required();
        return this;
    }

    public StringSchema minLength(int length) {
        this.minLength = length;
        return this;
    }

    public StringSchema contains(String substring) {
        this.containsSubstring = substring;
        return this;
    }


    @Override
    protected boolean isEmpty(String value) {
        return value.isEmpty();
    }

    @Override
    protected boolean validate(String value) {
        if (value.length() < minLength) {
            return false;
        }
        if (containsSubstring != null && !value.contains(containsSubstring)) {
            return false;
        }
        return true;
    }
}