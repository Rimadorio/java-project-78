package hexlet.code;

import hexlet.code.schemas.BaseSchema;
import hexlet.code.schemas.NumberSchema;
import hexlet.code.schemas.StringSchema;
import hexlet.code.schemas.MapSchema;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class ValidatorTest {

    @Test
    void testStringSchema() {
        Validator v = new Validator();
        StringSchema schema = v.string();


        assertThat(schema.isValid("")).isTrue();
        assertThat(schema.isValid(null)).isTrue();

        schema.required();
        assertThat(schema.isValid(null)).isFalse();
        assertThat(schema.isValid("")).isFalse();
        assertThat(schema.isValid("what does the fox say")).isTrue();
        assertThat(schema.isValid("hexlet")).isTrue();


        assertThat(schema.contains("wh").isValid("what does the fox say")).isTrue();
        assertThat(schema.contains("what").isValid("what does the fox say")).isTrue();
        assertThat(schema.contains("whatthe").isValid("what does the fox say")).isFalse();


        assertThat(schema.isValid("what does the fox say")).isFalse();


        StringSchema schema1 = v.string();

        assertThat(schema1.minLength(10).minLength(4).isValid("Hexlet")).isTrue();


        assertThat(schema1.isValid("Hex")).isFalse();
    }

    @Test
    void testNumberSchema() {
        Validator v = new Validator();
        NumberSchema schema = v.number();

        assertThat(schema.isValid(5)).isTrue();

        // Пока не вызван required(), null валиден
        assertThat(schema.isValid(null)).isTrue();
        assertThat(schema.positive().isValid(null)).isTrue();

        // Включаем required
        schema.required();
        assertThat(schema.isValid(null)).isFalse();
        assertThat(schema.isValid(10)).isTrue();

        // Проверка positive (ноль не положительный)
        assertThat(schema.isValid(-10)).isFalse();
        assertThat(schema.isValid(0)).isFalse();

        // Проверка диапазона
        schema.range(5, 10);
        assertThat(schema.isValid(5)).isTrue();  // граница включена
        assertThat(schema.isValid(10)).isTrue(); // граница включена
        assertThat(schema.isValid(4)).isFalse();
        assertThat(schema.isValid(11)).isFalse();

        // Перезапись диапазона
        schema.range(6, 9);
        assertThat(schema.isValid(5)).isFalse();
        assertThat(schema.isValid(10)).isFalse();
        assertThat(schema.isValid(9)).isTrue();
        assertThat(schema.isValid(6)).isTrue();
    }

    @Test
    void testMapSchema() {
        Validator v = new Validator();
        MapSchema schema = v.map();

        // Пока не вызван required(), null валиден
        assertThat(schema.isValid(null)).isTrue();

        schema.required();

        assertThat(schema.isValid(null)).isFalse();
        // Пустая мапа валидна
        assertThat(schema.isValid(new HashMap<>())).isTrue();

        Map<String, String> data = new HashMap<>();
        data.put("key1", "value1");
        assertThat(schema.isValid(data)).isTrue();

        // Проверка размера
        schema.sizeof(2);
        assertThat(schema.isValid(data)).isFalse(); // размер 1, а ждем 2

        data.put("key2", "value2");
        assertThat(schema.isValid(data)).isTrue();  // размер 2

        // Повторный вызов sizeof заменяет ограничение
        schema.sizeof(1);
        assertThat(schema.isValid(data)).isFalse(); // размер 2, а ждем 1
    }

    @Test
    void testMapShapeValidation() {
        Validator v = new Validator();
        MapSchema schema = v.map();

        Map<String, BaseSchema<?>> schemas = new HashMap<>();
        schemas.put("firstName", v.string().required());
        schemas.put("lastName", v.string().required().minLength(2));

        schema.shape(schemas);

        Map<String, String> human1 = new HashMap<>();
        human1.put("firstName", "John");
        human1.put("lastName", "Smith");
        assertThat(schema.isValid(human1)).isTrue();

        Map<String, String> human2 = new HashMap<>();
        human2.put("firstName", "John");
        human2.put("lastName", null); // null не пройдет required()
        assertThat(schema.isValid(human2)).isFalse();

        Map<String, String> human3 = new HashMap<>();
        human3.put("firstName", "Anna");
        human3.put("lastName", "B"); // Длина 1, не пройдет minLength(2)
        assertThat(schema.isValid(human3)).isFalse();

        // Проверка отсутствующего ключа, который обязателен
        Map<String, String> human4 = new HashMap<>();
        human4.put("firstName", "John");
        // lastName отсутствует, вернется null -> required() выдаст false
        assertThat(schema.isValid(human4)).isFalse();

        // Проверка дополнительных ограничений (NumberSchema в Map)
        MapSchema schema2 = v.map();
        Map<String, BaseSchema<?>> numberSchemas = new HashMap<>();
        numberSchemas.put("age", v.number().required().positive());
        schema2.shape(numberSchemas);

        Map<String, Object> user1 = new HashMap<>();
        user1.put("age", 25);
        assertThat(schema2.isValid(user1)).isTrue();

        Map<String, Object> user2 = new HashMap<>();
        user2.put("age", -5); // Отрицательное число не пройдет positive()
        assertThat(schema2.isValid(user2)).isFalse();

        Map<String, Object> user3 = new HashMap<>();
        user3.put("name", "John"); // Нет ключа age, сработает required()
        assertThat(schema2.isValid(user3)).isFalse();
    }
}