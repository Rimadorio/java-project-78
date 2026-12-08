package hexlet.code.schemas;

public class StringSchema {
    private boolean isRequired = false;
    private int minLength = 0;
    private String containsSubstring = null;

    public StringSchema required() {
        this.isRequired = true;
        return this; // Возвращаем this для цепочки вызовов
    }

    public StringSchema minLength(int length) {
        this.minLength = length;
        return this;
    }

    public StringSchema contains(String substring) {
        this.containsSubstring = substring;
        return this;
    }

    public boolean isValid(String value) {
        // Правило: Пока не вызван required(), null и пустая строка валидны
        if (value == null || value.isEmpty()) {
            return !isRequired; // Если required true -> вернет false, иначе true
        }

        // Проверка минимальной длины
        if (value.length() < minLength) {
            return false;
        }

        // Проверка на содержание подстроки
        if (containsSubstring != null && !value.contains(containsSubstring)) {
            return false;
        }

        return true;
    }
}