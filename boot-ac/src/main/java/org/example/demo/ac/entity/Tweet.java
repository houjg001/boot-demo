package org.example.demo.ac.entity;

import lombok.Data;
import org.springframework.data.cassandra.core.mapping.PrimaryKey;
import org.springframework.data.cassandra.core.mapping.Table;

@Data
@Table(value = "tweets")
public class Tweet {

    @PrimaryKey
    private Integer id;
    private String user;
    private String body;
}


