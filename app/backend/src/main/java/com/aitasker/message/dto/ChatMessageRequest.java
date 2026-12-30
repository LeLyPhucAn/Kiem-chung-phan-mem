package com.aitasker.message.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class ChatMessageRequest {
    @NotNull
    private Long projectId;

    @NotNull
    private Long receiverId;

    @NotBlank
    private String content;
}
