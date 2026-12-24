
package com.priya.issuetracker.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.priya.issuetracker.entity.Issue;
import com.priya.issuetracker.service.IssueService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/issues")
public class IssueController {

    private final IssueService issueService;

    public IssueController(IssueService issueService) {
        this.issueService = issueService;
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @ResponseStatus(HttpStatus.CREATED)
    public Issue createIssue(@Valid @RequestBody Issue issue) {
        return issueService.saveIssue(issue);
    }

    @GetMapping
    public List<Issue> getAllIssues() {
        return issueService.getAllIssues();
    }

    // Pagination and sorting
    @GetMapping("/page")
    public Page<Issue> getIssuesWithPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);
        return issueService.getAllIssues(pageable);
    }

    // Search issues by title
    @GetMapping("/search")
    public List<Issue> searchIssues(@RequestParam String title) {
        return issueService.searchIssuesByTitle(title);
    }

    // Filter by status
    @GetMapping("/filter/status")
    public List<Issue> getIssuesByStatus(@RequestParam String status) {
        return issueService.getIssuesByStatus(status);
    }

    // Filter by priority
    @GetMapping("/filter/priority")
    public List<Issue> getIssuesByPriority(@RequestParam String priority) {
        return issueService.getIssuesByPriority(priority);
    }

    // Filter by status and priority
    @GetMapping("/filter")
    public List<Issue> getIssuesByStatusAndPriority(
            @RequestParam String status,
            @RequestParam String priority) {
        return issueService.getIssuesByStatusAndPriority(status, priority);
    }

    @GetMapping("/{id}")
    public Issue getIssueById(@PathVariable Long id) {
        return issueService.getIssueById(id);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'DEVELOPER')")
    public Issue updateIssue(@PathVariable Long id,
            @Valid @RequestBody Issue issue) {

        Issue existingIssue = issueService.getIssueById(id);
        existingIssue.setTitle(issue.getTitle());
        existingIssue.setDescription(issue.getDescription());
        existingIssue.setStatus(issue.getStatus());
        existingIssue.setPriority(issue.getPriority());
        existingIssue.setAssignedTo(issue.getAssignedTo());

        return issueService.saveIssue(existingIssue);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteIssue(@PathVariable Long id) {
        issueService.deleteIssue(id);
    }
}
