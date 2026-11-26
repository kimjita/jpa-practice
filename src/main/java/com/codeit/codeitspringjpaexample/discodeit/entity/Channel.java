package com.codeit.codeitspringjpaexample.discodeit.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity(name = "channels")
@Getter
@Setter
@NoArgsConstructor
public class Channel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long channelId;

    @Column(nullable = false, length = 50, unique = true)
    private String channelName;

    @OneToMany(mappedBy = "channel")
    private List<ReadStatus> readStatuses = new ArrayList<>();

    public void setReadStatuses(ReadStatus readStatus) {
        readStatuses.add(readStatus);
        if (readStatus.getChannel() != this) {
            readStatus.setChannel(this);
        }
    }
}
