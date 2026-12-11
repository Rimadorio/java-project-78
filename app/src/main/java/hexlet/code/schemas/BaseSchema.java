package hexlet.code.schemas;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;

public abstract class BaseSchema<T> {
    protected Map<String, Predicate<T>> checks = new HashMap<>();
    protected boolean required = false;

    protected final void addCheck(String name, Predicate<T> check) {
        checks.put(name, check);
    }

    public BaseSchema<T> required() {
        this.required = true;
        return this;
    }

    public final boolean isValid(T value) {
        if (value == null || isEmpty(value)) {
            return !required;
        }
        return checks.values().stream().allMatch(check -> check.test(value));
    }

    protected boolean isEmpty(T value) {
        return false;
    }
}