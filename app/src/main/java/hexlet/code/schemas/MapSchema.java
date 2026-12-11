package hexlet.code.schemas;

import java.util.Map;

public class MapSchema extends BaseSchema<Map<?, ?>> {

  @Override
  public MapSchema required() {
    super.required();
    return this;
  }

  public MapSchema sizeof(int size) {
    addCheck("sizeof", map -> map.size() == size);
    return this;
  }

  @SuppressWarnings("unchecked")
  public MapSchema shape(Map<String, ? extends BaseSchema<?>> schemas) {
    addCheck(
        "shape",
        map ->
            schemas.entrySet().stream()
                .allMatch(
                    entry ->
                        ((BaseSchema<Object>) entry.getValue()).isValid(map.get(entry.getKey()))));
    return this;
  }
}
