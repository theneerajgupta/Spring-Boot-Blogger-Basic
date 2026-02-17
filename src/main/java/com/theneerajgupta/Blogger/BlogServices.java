package com.theneerajgupta.Blogger;

import java.time.Instant;
import java.util.Date;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class BlogServices {

	private final BlogRepository blogRepository;

	public BlogServices(BlogRepository blogRepository) {
		this.blogRepository = blogRepository;
	}

	public Iterable<Article> getAllBlogs() {
		return blogRepository.findAll();
	}

	public Article getBlogById(int id) {
		return blogRepository.findById(id).orElseThrow(
				() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Article not found with id: " + id));
	}

	public Article createBlog(Article article) {

		if (article == null) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Please submit a proper article");
		}

		Date timestamp = Date.from(Instant.now());

		article.setPublicationDate(timestamp);
		article.setLastEditedDate(timestamp);

		return blogRepository.save(article);
	}

	public Article updateBlog(Article article) {

		Article existing = blogRepository.findById(article.getPostId()).orElseThrow(
				() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Article being updated does not exist."));

		if (article.getTitle() != null)
			existing.setTitle(article.getTitle());

		if (article.getContent() != null)
			existing.setContent(article.getContent());

		if (article.getAuthor() != null)
			existing.setAuthor(article.getAuthor());

		existing.setLastEditedDate(Date.from(Instant.now()));

		return blogRepository.save(existing);
	}

	public Article deleteArticleById(int id) {

		Article existing = blogRepository.findById(id).orElseThrow(
				() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Article not found with id: " + id));

		blogRepository.deleteById(id);
		return existing;
	}
}
