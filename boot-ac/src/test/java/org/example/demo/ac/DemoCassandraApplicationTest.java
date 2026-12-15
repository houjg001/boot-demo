package org.example.demo.ac;

import jakarta.annotation.Resource;
import org.example.demo.ac.entity.Tweet;
import org.example.demo.ac.repository.TweetRepository;
import org.example.demo.ac.service.TweetService;
import org.example.demo.api.dto.ac.TweetRequestParam;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest(classes = DemoCassandraApplication.class)
public class DemoCassandraApplicationTest {
    private static final Logger logger = LoggerFactory.getLogger(DemoCassandraApplicationTest.class);
    @Resource
    transient TweetRepository tweetRepository;
    @Resource
    TweetService tweetService;

    @Test
    public void test(){
        System.out.println(tweetRepository.count());
    }

    @Test
    public void queryByBody(){
        TweetRequestParam param = TweetRequestParam.builder()
                .user("小周")
                .body("居然")
                .startDate("2026-11-27")
                .endDate("2026-11-30").latitude(30.5728).longitude(104.0668).build();
        List<Tweet> tweetList = tweetService.queryTweets(param);

        logger.info(tweetList.toString());
    }

    @Test
    public void queryTweetsAll() {
        List<Tweet> tweetList = tweetService.queryTweets(new TweetRequestParam());
        logger.info(tweetList.toString());
    }
}
