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

    public MapSchema shape(Map<String, BaseSchema<?>> schemas) {
        this.shapes = schemas;
        return this;
    }

    @Override
    protected boolean validate(Map<?, ?> value) {
        // Проверка размера
        if (size != null && value.size() != size) {
            return false;
        }

        // Проверка вложенных значений
        for (Map.Entry<String, BaseSchema<?>> entry : shapes.entrySet()) {
            String key = entry.getKey();
            BaseSchema<?> schema = entry.getValue();
            Object actualValue = value.get(key);

            // Приводим к BaseSchema<Object>, чтобы вызвать isValid с Object
            // Если ключа нет в мапе, actualValue будет null,
            // и схема сама решит, валидно ли это (в зависимости от required())
            if (!((BaseSchema<Object>) schema).isValid(actualValue)) {
                return false;
            }
        }

        return true;
    }
}