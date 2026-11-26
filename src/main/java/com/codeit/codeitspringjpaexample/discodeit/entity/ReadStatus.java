package com.codeit.codeitspringjpaexample.discodeit.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@Getter
@Setter
public class ReadStatus {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long readStatusId;

    @ManyToOne
    @JoinColumn(name = "channel_id")
    private Channel channel;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public void setUser(User user) {
        this.user = user;
        if (!user.getReadStatuses().contains(this)) {
            user.setReadStatuses(this);
        }
    }

    public void setChannel(Channel channel) {
        this.channel = channel;
        if (!channel.getReadStatuses().contains(this)) {
            channel.setReadStatuses(this);
        }
    }
}
