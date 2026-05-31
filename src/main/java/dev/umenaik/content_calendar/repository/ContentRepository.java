package dev.umenaik.content_calendar.repository;

import dev.umenaik.content_calendar.model.Content;
import dev.umenaik.content_calendar.model.Status;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContentRepository extends ListCrudRepository<Content, Integer>{
    List<Content> findAllByTitleContains(String keyword);

    @Query("""
            SELECT c FROM Content c
            WHERE c.status = :status
            """)
    List<Content> listByStatus(@Param("status") Status status);
}
