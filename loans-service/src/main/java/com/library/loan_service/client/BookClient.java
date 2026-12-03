package com.library.loan_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * Contract that Book Service must implement (resolved by Eureka name "book-service"):
 *   GET  /api/books/copies/{id}          -> 200 copy | 404
 *   POST /api/books/copies/{id}/borrow   -> atomically AVAILABLE -> BORROWED; 200 | 409 if not available
 *   POST /api/books/copies/{id}/return   -> BORROWED -> AVAILABLE; 200
 */
@FeignClient(name = "book-service")
public interface BookClient {

    @GetMapping("/api/books/copies/{copyId}")
    BookCopyResponse getCopy(@PathVariable("copyId") Long copyId);

    @PostMapping("/api/books/copies/{copyId}/borrow")
    BookCopyResponse markBorrowed(@PathVariable("copyId") Long copyId);

    @PostMapping("/api/books/copies/{copyId}/return")
    BookCopyResponse markAvailable(@PathVariable("copyId") Long copyId);
}
