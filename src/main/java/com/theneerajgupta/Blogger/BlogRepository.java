package com.theneerajgupta.Blogger;

import org.springframework.data.repository.CrudRepository;

/**
 * Sole purpose of this file is to interact with db
 */

public interface BlogRepository extends CrudRepository<Article, Integer> {

}
