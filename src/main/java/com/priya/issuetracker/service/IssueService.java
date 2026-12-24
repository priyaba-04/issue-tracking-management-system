
package com.priya.issuetracker.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.priya.issuetracker.entity.Issue;
import com.priya.issuetracker.repository.IssueRepository;
import com.priya.issuetracker.exception.ResourceNotFoundException;

@Service
public class IssueService {

    private final IssueRepository issueRepository;

    public IssueService(IssueRepository issueRepository) {
        this.issueRepository = issueRepository;
    }

    public Issue saveIssue(Issue issue) {
        return issueRepository.save(issue);
    }

    public List<Issue> getAllIssues() {
        return issueRepository.findAll();
    }

    // Pagination and sorting
    public Page<Issue> getAllIssues(Pageable pageable) {
        return issueRepository.findAll(pageable);
    }

    public Issue getIssueById(Long id) {
        return issueRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Issue not found with ID: " + id));
    }

    public void deleteIssue(Long id) {
        Issue issue = getIssueById(id);
        issueRepository.delete(issue);
    }

    // Filter by status
    public List<Issue> getIssuesByStatus(String status) {
        return issueRepository.findByStatus(status);
    }

    // Filter by priority
    public List<Issue> getIssuesByPriority(String priority) {
        return issueRepository.findByPriority(priority);
    }

    // Filter by status and priority
    public List<Issue> getIssuesByStatusAndPriority(
            String status, String priority) {
        return issueRepository.findByStatusAndPriority(status, priority);
    }

    // Search issues by title
    public List<Issue> searchIssuesByTitle(String title) {
        return issueRepository.findByTitleContainingIgnoreCase(title);
    }
}
