package edu.course.lab06;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public class Repository<ID, T>{
    private final Map<ID, T> storage = new LinkedHashMap<>();

    // Сохранить или обновить элемент по его идентификатору
    public void save(ID id, T entity) {
        Objects.requireNonNull(id, "ID не может быть пустым");
        Objects.requireNonNull(entity, "Объект не может быть пустым");
        storage.put(id, entity);
    }

    public Optional<T> findById(ID id) {
        Objects.requireNonNull(id, "ID не может быть пустым");
        return Optional.ofNullable(storage.get(id));
    }

    public List<T> findAll() {
        return new ArrayList<>(storage.values());
    }

    public boolean deleteById(ID id) {
        Objects.requireNonNull(id, "ID не может быть пустым");
        return storage.remove(id) != null;
    }

    public int size() {
        return storage.size();
    }
}


