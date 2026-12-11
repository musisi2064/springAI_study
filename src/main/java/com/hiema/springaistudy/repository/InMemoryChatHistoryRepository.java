package com.hiema.springaistudy.repository;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class InMemoryChatHistoryRepository implements ChatHistoryRepository {
    private final Map<String,List<String>>chatHistory = new HashMap<>();


    /**
     * 保存会话记录
     *
     * @param type   业务类型chat,service,pdf
     * @param chatId 对话ID
     */
    @Override
    public void save(String type, String chatId) {
        List<String> chatIds = chatHistory.computeIfAbsent(type, k -> new ArrayList<>());
        if(chatIds.contains(chatId)){
            return;
        }
        chatIds.add(chatId);
    }

    /**
     * 获取会话记录
     *
     * @param type 业务类型chat,service,pdf
     * @return 对话ID列表
     */
    @Override
    public List<String> getChatIds(String type) {
        return chatHistory.getOrDefault(type, List.of() ); // Return an immutable empty list if the type is not found
    }
}
