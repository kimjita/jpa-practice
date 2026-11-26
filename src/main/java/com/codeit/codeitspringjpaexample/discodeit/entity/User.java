package com.codeit.codeitspringjpaexample.discodeit.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity(name = "users")
@Getter
@Setter
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    @Column(nullable = false, length = 50)
    private String username;

    @OneToMany(mappedBy = "user")
    private List<ReadStatus> readStatuses = new ArrayList<>();

    public void setReadStatuses(ReadStatus readStatus) {
        readStatuses.add(readStatus);
        if (readStatus.getUser() != this) {
            readStatus.setUser(this);
        }
    }
}
