package com.fiabilidev.dto.notifications;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class NotificationDTO {

    private Long id;
    private String content;
    private Long userId;
    private boolean read;

    public NotificationDTO(Long id, String content, Long userId, boolean read) {
        this.id = id;
        this.content = content;
        this.userId = userId;
        this.read = read;
    }
}
