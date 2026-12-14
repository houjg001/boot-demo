package org.example.demo.api.dto.ac;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TweetRequestParam implements Serializable {

    private String user;
    private String body;
    private String startDate;
    private String endDate;
    private Double latitude;
    private Double longitude;

}
