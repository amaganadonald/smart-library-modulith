package com.amagana.smartLibrary.books.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface BookEntityRepository extends JpaRepository<BookEntity, UUID> {
}
