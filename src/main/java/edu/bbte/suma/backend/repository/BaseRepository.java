package edu.bbte.suma.backend.repository;

import edu.bbte.suma.backend.model.BaseEntity;

import java.util.Optional;

public interface BaseRepository<T extends BaseEntity> {
    void save(T entity);

    Optional<T> findByUid(String uid);
}
