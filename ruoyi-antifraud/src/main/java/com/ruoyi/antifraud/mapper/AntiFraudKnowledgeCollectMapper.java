package com.ruoyi.antifraud.mapper;

import com.ruoyi.antifraud.domain.AntiFraudKnowledgeCollect;

import java.util.List;

/**
 * 知识收藏Mapper接口
 * 
 * @author ruoyi
 */
public interface AntiFraudKnowledgeCollectMapper 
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
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAntiFraudKnowledgeCollectByIds(Long[] ids);

    /**
     * 检查用户是否已收藏该知识
     * 
     * @param userId 用户ID
     * @param knowledgeId 知识ID
     * @return 收藏记录
     */
    public AntiFraudKnowledgeCollect checkCollectExists(Long userId, Long knowledgeId);

    /**
     * 取消收藏（根据用户ID和知识ID）
     * 
     * @param userId 用户ID
     * @param knowledgeId 知识ID
     * @return 结果
     */
    public int deleteByUserIdAndKnowledgeId(Long userId, Long knowledgeId);

    /**
     * 统计某个知识的收藏数
     * 
     * @param knowledgeId 知识ID
     * @return 收藏数
     */
    public int countByKnowledgeId(Long knowledgeId);

    /**
     * 统计某个用户的收藏数
     * 
     * @param userId 用户ID
     * @return 收藏数
     */
    public int countByUserId(Long userId);
}

