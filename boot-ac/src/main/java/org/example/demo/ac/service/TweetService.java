package org.example.demo.ac.service;

import org.example.demo.ac.entity.Tweet;
import org.example.demo.api.dto.ac.TweetRequestParam;

import java.time.LocalDate;
import java.util.List;

public interface TweetService {

    List<Tweet> queryTweets(TweetRequestParam param);
}
