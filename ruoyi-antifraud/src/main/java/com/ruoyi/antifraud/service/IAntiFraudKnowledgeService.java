package com.ruoyi.antifraud.service;

import java.util.List;
import com.ruoyi.antifraud.domain.AntiFraudKnowledge;

/**
 * 反诈知识Service接口
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
public interface IAntiFraudKnowledgeService 
{
    /**
     * 查询反诈知识
     * 
     * @param id 反诈知识主键
     * @return 反诈知识
     */
    public AntiFraudKnowledge selectAntiFraudKnowledgeById(Long id);

    /**
     * 查询反诈知识列表
     * 
     * @param antiFraudKnowledge 反诈知识
     * @return 反诈知识集合
     */
    public List<AntiFraudKnowledge> selectAntiFraudKnowledgeList(AntiFraudKnowledge antiFraudKnowledge);

    /**
     * 查询前台展示的反诈知识列表（已发布）
     * 
     * @param antiFraudKnowledge 反诈知识
     * @return 反诈知识集合
     */
    public List<AntiFraudKnowledge> selectPublishedKnowledgeList(AntiFraudKnowledge antiFraudKnowledge);

    /**
     * 新增反诈知识
     * 
     * @param antiFraudKnowledge 反诈知识
     * @return 结果
     */
    public int insertAntiFraudKnowledge(AntiFraudKnowledge antiFraudKnowledge);

    /**
     * 修改反诈知识
     * 
     * @param antiFraudKnowledge 反诈知识
     * @return 结果
     */
    public int updateAntiFraudKnowledge(AntiFraudKnowledge antiFraudKnowledge);

    /**
     * 批量删除反诈知识
     * 
     * @param ids 需要删除的反诈知识主键集合
     * @return 结果
     */
    public int deleteAntiFraudKnowledgeByIds(Long[] ids);

    /**
     * 删除反诈知识信息
     * 
     * @param id 反诈知识主键
     * @return 结果
     */
    public int deleteAntiFraudKnowledgeById(Long id);

    /**
     * 审核知识（通过）
     * 
     * @param id 知识ID
     * @param auditBy 审核人
     * @param auditRemark 审核意见
     * @return 结果
     */
    public int auditKnowledgePass(Long id, String auditBy, String auditRemark);

    /**
     * 审核知识（拒绝）
     * 
     * @param id 知识ID
     * @param auditBy 审核人
     * @param auditRemark 审核意见
     * @return 结果
     */
    public int auditKnowledgeReject(Long id, String auditBy, String auditRemark);

    /**
     * 发布知识
     * 
     * @param id 知识ID
     * @return 结果
     */
    public int publishKnowledge(Long id);

    /**
     * 下架知识
     * 
     * @param id 知识ID
     * @return 结果
     */
    public int offlineKnowledge(Long id);

    /**
     * 置顶/取消置顶
     * 
     * @param id 知识ID
     * @param isTop 是否置顶
     * @return 结果
     */
    public int toggleTop(Long id, String isTop);

    /**
     * 推荐/取消推荐
     * 
     * @param id 知识ID
     * @param isRecommend 是否推荐
     * @return 结果
     */
    public int toggleRecommend(Long id, String isRecommend);

    /**
     * 增加浏览次数
     * 
     * @param id 知识ID
     * @return 结果
     */
    public int increaseViewCount(Long id);

    /**
     * 查询推荐知识列表
     * 
     * @param limit 限制数量
     * @return 反诈知识集合
     */
    public List<AntiFraudKnowledge> selectRecommendKnowledgeList(int limit);
}

