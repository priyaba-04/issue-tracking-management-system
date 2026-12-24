
package com.priya.issuetracker.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.priya.issuetracker.entity.Issue;

public interface IssueRepository extends JpaRepository<Issue, Long> {

    // Filter by status
    List<Issue> findByStatus(String status);

    // Filter by priority
    List<Issue> findByPriority(String priority);

    // Filter by status and priority
    List<Issue> findByStatusAndPriority(String status, String priority);

    // Pagination
    Page<Issue> findAll(Pageable pageable);

    // Search issues by title (case-insensitive)
    List<Issue> findByTitleContainingIgnoreCase(String title);
}
