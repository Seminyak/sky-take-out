package com.ruoyi.antifraud.mapper;

import java.util.List;
import com.ruoyi.antifraud.domain.AntiFraudKnowledge;

/**
 * 反诈知识Mapper接口
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
public interface AntiFraudKnowledgeMapper 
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
     * 删除反诈知识
     * 
     * @param id 反诈知识主键
     * @return 结果
     */
    public int deleteAntiFraudKnowledgeById(Long id);

    /**
     * 批量删除反诈知识
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAntiFraudKnowledgeByIds(Long[] ids);

    /**
     * 增加浏览次数
     * 
     * @param id 知识ID
     * @return 结果
     */
    public int increaseViewCount(Long id);

    /**
     * 增加点赞次数
     * 
     * @param id 知识ID
     * @return 结果
     */
    public int increaseLikeCount(Long id);

    /**
     * 增加收藏次数
     * 
     * @param id 知识ID
     * @return 结果
     */
    public int increaseCollectCount(Long id);

    /**
     * 增加分享次数
     * 
     * @param id 知识ID
     * @return 结果
     */
    public int increaseShareCount(Long id);

    /**
     * 查询推荐知识列表
     * 
     * @param limit 限制数量
     * @return 反诈知识集合
     */
    public List<AntiFraudKnowledge> selectRecommendKnowledgeList(int limit);
}

