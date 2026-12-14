package org.example.demo.ac.service.impl;

import com.datastax.oss.driver.api.core.CqlSession;
import com.stratio.cassandra.lucene.builder.search.Search;
import com.stratio.cassandra.lucene.builder.search.condition.Condition;
import com.stratio.cassandra.lucene.builder.search.condition.RangeCondition;
import org.example.demo.ac.entity.Tweet;
import org.example.demo.ac.service.TweetService;
import org.example.demo.api.dto.ac.TweetRequestParam;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.cassandra.core.cql.CqlOperations;
import org.springframework.data.cassandra.core.cql.CqlTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static com.stratio.cassandra.lucene.builder.Builder.*;

@Service
public class TweetServiceImpl implements TweetService {
    private static Logger logger = LoggerFactory.getLogger(TweetServiceImpl.class);

    @Autowired
    private CqlTemplate cqlTemplate;

    @Override
    public List<Tweet> queryTweets(TweetRequestParam param) {

        List<Condition> filter = new ArrayList<>();
        if (StringUtils.hasText(param.getUser())) {
            filter.add(fuzzy("user", param.getUser()));
        }
        if (param.getStartDate() != null || param.getEndDate() != null) {
            RangeCondition range = range("time");
            if (param.getStartDate() != null) {
                range.lower(param.getStartDate()).includeLower(Boolean.TRUE);
            }
            if (param.getEndDate() != null) {
                range.upper(param.getEndDate()).includeUpper(Boolean.TRUE);
            }
            filter.add(range);
        }
        if (param.getLatitude() != null && param.getLongitude() != null) {
            filter.add(geoDistance("place", param.getLatitude(), param.getLongitude(), "1km"));
        }
        List<Condition> query = new ArrayList<>();
        if (StringUtils.hasText(param.getBody())) {
            query.add(lucene("body:" + param.getBody()));
        }

        Search search = search();
        if (!filter.isEmpty()) {
            search = search.filter(filter.toArray(Condition[]::new));
        }
        if (!query.isEmpty()) {
            search = search.query(query.toArray(Condition[]::new));
        }
        if (filter.isEmpty() && query.isEmpty()) {
            search = search.filter(all());
        }
        String luceneJson = search.build();
        logger.info("luceneJson: {}", luceneJson);

        String cql = "SELECT * FROM tweets WHERE expr(tweets_index, ?);";
        return cqlTemplate.query(cql, (row, rowNum) -> {
            Tweet tweet = new Tweet();
            tweet.setId(row.getInt("id"));
            tweet.setUser(row.getString("user"));
            tweet.setBody(row.getString("body"));
            return tweet;
        }, luceneJson);
    }
}
