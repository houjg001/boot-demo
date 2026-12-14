package org.example.demo.ac.repository;

import org.example.demo.ac.entity.Tweet;
import org.springframework.data.cassandra.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TweetRepository extends CrudRepository<Tweet,Integer> {

    long count();

    @Query("""
           SELECT * FROM tweets WHERE expr(tweets_index_ik, 
           '{query: 
              {type: "phrase", field: "body", value: :body, slop:1}
            }'); 
            """)
    List<Tweet> findByBody(String body);
}
