package com.ruoyi.antifraud.service;

import com.ruoyi.antifraud.domain.AntiFraudKnowledgeCollect;

import java.util.List;

/**
 * 知识收藏Service接口
 * 
 * @author ruoyi
 */
public interface IAntiFraudKnowledgeCollectService 
{
    /**
     * 查询知识收藏
     * 
     * @param id 知识收藏主键
     * @return 知识收藏
     */
    public AntiFraudKnowledgeCollect selectAntiFraudKnowledgeCollectById(Long id);

    /**
     * 查询知识收藏列表
     * 
     * @param antiFraudKnowledgeCollect 知识收藏
     * @return 知识收藏集合
     */
    public List<AntiFraudKnowledgeCollect> selectAntiFraudKnowledgeCollectList(AntiFraudKnowledgeCollect antiFraudKnowledgeCollect);

    /**
     * 新增知识收藏
     * 
     * @param antiFraudKnowledgeCollect 知识收藏
     * @return 结果
     */
    public int insertAntiFraudKnowledgeCollect(AntiFraudKnowledgeCollect antiFraudKnowledgeCollect);

    /**
     * 删除知识收藏
     * 
     * @param id 知识收藏主键
     * @return 结果
     */
    public int deleteAntiFraudKnowledgeCollectById(Long id);

    /**
     * 批量删除知识收藏
     * 
     * @param ids 需要删除的知识收藏主键集合
     * @return 结果
     */
    public int deleteAntiFraudKnowledgeCollectByIds(Long[] ids);

    /**
     * 收藏知识
     * 
     * @param knowledgeId 知识ID
     * @return 结果
     */
    public int collectKnowledge(Long knowledgeId);

    /**
     * 取消收藏
     * 
     * @param knowledgeId 知识ID
     * @return 结果
     */
    public int uncollectKnowledge(Long knowledgeId);

    /**
     * 根据知识ID和用户ID删除收藏
     * 
     * @param knowledgeId 知识ID
     * @param userId 用户ID
     * @return 结果
     */
    public int deleteByKnowledgeIdAndUserId(Long knowledgeId, Long userId);

    /**
     * 检查是否已收藏
     * 
     * @param knowledgeId 知识ID
     * @return true已收藏 false未收藏
     */
    public boolean isCollected(Long knowledgeId);

    /**
     * 查询我的收藏列表
     * 
     * @param antiFraudKnowledgeCollect 查询条件
     * @return 收藏列表
     */
    public List<AntiFraudKnowledgeCollect> selectMyCollectList(AntiFraudKnowledgeCollect antiFraudKnowledgeCollect);

    /**
     * 统计某知识的收藏数
     * 
     * @param knowledgeId 知识ID
     * @return 收藏数
     */
    public int countByKnowledgeId(Long knowledgeId);
}

