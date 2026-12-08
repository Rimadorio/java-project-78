package hexlet.code.schemas;

public abstract class BaseSchema<T> {
    protected boolean isRequired = false;

    public BaseSchema<T> required() {
        this.isRequired = true;
        return this;
    }

    public boolean isValid(T value) {

        if (value == null || isEmpty(value)) {
            return !isRequired;
        }

        return validate(value);
    }


    protected boolean isEmpty(T value) {
        return false;
    }


    protected abstract boolean validate(T value);
}