package com.hiema.springaistudy.repository;

import java.util.List;

public interface ChatHistoryRepository {
    /**
     * 保存会话记录
     * @param type 业务类型chat,service,pdf
     * @param chatId 对话ID
     */
    void save(String type, String chatId);
    /**
     * 获取会话记录
     * @param type 业务类型chat,service,pdf
     * @return 对话ID列表
     */
    List<String> getChatIds(String type);

}
