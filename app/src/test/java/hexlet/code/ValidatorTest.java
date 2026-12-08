package hexlet.code;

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
}