package com.hiema.springaistudy.entity.vo;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.ai.chat.messages.Message;

import static org.springframework.ai.chat.messages.MessageType.ASSISTANT;
import static org.springframework.ai.chat.messages.MessageType.USER;

@NoArgsConstructor
@Data
public class MessageVO {
        private String role;
        private String content;
        public MessageVO(Message message) {
            switch (message.getMessageType()) {
                case USER:
                    role = "user";
                    break;
                case ASSISTANT:
                    role = "assistant";
                    break;
                default:
                    role = "unknown";
                    break;
            }
            this.content = message.getText();
        }
}
