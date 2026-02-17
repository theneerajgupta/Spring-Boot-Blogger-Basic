package com.theneerajgupta.Blogger;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/blog")
public class BlogController {

	private final BlogServices blogServices;

	public BlogController(BlogServices blogServices) {
		this.blogServices = blogServices;
	}

	@GetMapping
	public Iterable<Article> getAll() {
		System.out.println("[ server ] == GET ALL BLOGS ==");
		return blogServices.getAllBlogs();
	}

	@GetMapping("/{id}")
	public ResponseEntity<Article> getById(@PathVariable int id) {
		Article article = blogServices.getBlogById(id);
		return ResponseEntity.ok(article);
	}

	@PostMapping
	public ResponseEntity<Article> create(@Valid @RequestBody Article article) {
		Article created = blogServices.createBlog(article);
		System.out.println("[ server ] == CREATED BLOG " + created.getPostId() + " ==");
		return ResponseEntity.status(HttpStatus.CREATED).body(created);
	}

	@PutMapping
	public ResponseEntity<Article> update(@Valid @RequestBody Article article) {
		Article updated = blogServices.updateBlog(article);
		System.out.println("[ server ] == UPDATE BLOG " + updated.getPostId() + " ==");
		return ResponseEntity.ok(updated);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Article> delete(@PathVariable int id) {
		Article deleted = blogServices.deleteArticleById(id);
		System.out.println("[ server ] == DELETE BLOG " + id + " ==");
		return ResponseEntity.ok(deleted);
	}
}
