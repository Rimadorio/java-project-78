package hexlet.code.schemas;

import java.util.HashMap;
import java.util.Map;

public class MapSchema extends BaseSchema<Map<?, ?>> {
    private Integer size = null;
    private Map<String, BaseSchema<?>> shapes = new HashMap<>();

    @Override
    public MapSchema required() {
        super.required();
        return this;
    }

    public MapSchema sizeof(int size) {
        this.size = size;
        return this;
    }

    public MapSchema shape(Map<String, ? extends BaseSchema<?>> schemas) {
        this.shapes = new HashMap<>(schemas);
        return this;
    }

    @Override
    @SuppressWarnings("unchecked")
    protected boolean validate(Map<?, ?> value) {
        if (size != null && value.size() != size) {
            return false;
        }

        for (Map.Entry<String, BaseSchema<?>> entry : shapes.entrySet()) {
            String key = entry.getKey();
            BaseSchema<?> schema = entry.getValue();
            Object actualValue = value.get(key);

            if (!((BaseSchema<Object>) schema).isValid(actualValue)) {
                return false;
            }
        }

        return true;
    }
}