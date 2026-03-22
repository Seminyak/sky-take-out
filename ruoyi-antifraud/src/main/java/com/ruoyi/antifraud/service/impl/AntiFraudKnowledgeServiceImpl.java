package com.ruoyi.antifraud.service.impl;

import java.util.Date;
import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.antifraud.mapper.AntiFraudKnowledgeMapper;
import com.ruoyi.antifraud.domain.AntiFraudKnowledge;
import com.ruoyi.antifraud.service.IAntiFraudKnowledgeService;

/**
 * 反诈知识Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
@Service
public class AntiFraudKnowledgeServiceImpl implements IAntiFraudKnowledgeService 
{
    @Autowired
    private AntiFraudKnowledgeMapper antiFraudKnowledgeMapper;

    /**
     * 查询反诈知识
     * 
     * @param id 反诈知识主键
     * @return 反诈知识
     */
    @Override
    public AntiFraudKnowledge selectAntiFraudKnowledgeById(Long id)
    {
        return antiFraudKnowledgeMapper.selectAntiFraudKnowledgeById(id);
    }

    /**
     * 查询反诈知识列表
     * 
     * @param antiFraudKnowledge 反诈知识
     * @return 反诈知识
     */
    @Override
    public List<AntiFraudKnowledge> selectAntiFraudKnowledgeList(AntiFraudKnowledge antiFraudKnowledge)
    {
        return antiFraudKnowledgeMapper.selectAntiFraudKnowledgeList(antiFraudKnowledge);
    }

    /**
     * 查询前台展示的反诈知识列表（已发布）
     * 
     * @param antiFraudKnowledge 反诈知识
     * @return 反诈知识集合
     */
    @Override
    public List<AntiFraudKnowledge> selectPublishedKnowledgeList(AntiFraudKnowledge antiFraudKnowledge)
    {
        return antiFraudKnowledgeMapper.selectPublishedKnowledgeList(antiFraudKnowledge);
    }

    /**
     * 新增反诈知识
     * 
     * @param antiFraudKnowledge 反诈知识
     * @return 结果
     */
    @Override
    public int insertAntiFraudKnowledge(AntiFraudKnowledge antiFraudKnowledge)
    {
        antiFraudKnowledge.setCreateTime(DateUtils.getNowDate());
        // 默认为草稿状态
        if (antiFraudKnowledge.getPublishStatus() == null) {
            antiFraudKnowledge.setPublishStatus("0");
        }
        // 初始化统计字段
        antiFraudKnowledge.setViewCount(0);
        antiFraudKnowledge.setLikeCount(0);
        antiFraudKnowledge.setCollectCount(0);
        antiFraudKnowledge.setShareCount(0);
        return antiFraudKnowledgeMapper.insertAntiFraudKnowledge(antiFraudKnowledge);
    }

    /**
     * 修改反诈知识
     * 
     * @param antiFraudKnowledge 反诈知识
     * @return 结果
     */
    @Override
    public int updateAntiFraudKnowledge(AntiFraudKnowledge antiFraudKnowledge)
    {
        antiFraudKnowledge.setUpdateTime(DateUtils.getNowDate());
        return antiFraudKnowledgeMapper.updateAntiFraudKnowledge(antiFraudKnowledge);
    }

    /**
     * 批量删除反诈知识
     * 
     * @param ids 需要删除的反诈知识主键
     * @return 结果
     */
    @Override
    public int deleteAntiFraudKnowledgeByIds(Long[] ids)
    {
        return antiFraudKnowledgeMapper.deleteAntiFraudKnowledgeByIds(ids);
    }

    /**
     * 删除反诈知识信息
     * 
     * @param id 反诈知识主键
     * @return 结果
     */
    @Override
    public int deleteAntiFraudKnowledgeById(Long id)
    {
        return antiFraudKnowledgeMapper.deleteAntiFraudKnowledgeById(id);
    }

    /**
     * 审核知识（通过）
     * 
     * @param id 知识ID
     * @param auditBy 审核人
     * @param auditRemark 审核意见
     * @return 结果
     */
    @Override
    public int auditKnowledgePass(Long id, String auditBy, String auditRemark)
    {
        AntiFraudKnowledge knowledge = new AntiFraudKnowledge();
        knowledge.setId(id);
        knowledge.setPublishStatus("2"); // 已发布
        knowledge.setAuditBy(auditBy);
        knowledge.setAuditTime(DateUtils.getNowDate());
        knowledge.setAuditRemark(auditRemark);
        knowledge.setPublishTime(DateUtils.getNowDate());
        return antiFraudKnowledgeMapper.updateAntiFraudKnowledge(knowledge);
    }

    /**
     * 审核知识（拒绝）
     * 
     * @param id 知识ID
     * @param auditBy 审核人
     * @param auditRemark 审核意见
     * @return 结果
     */
    @Override
    public int auditKnowledgeReject(Long id, String auditBy, String auditRemark)
    {
        AntiFraudKnowledge knowledge = new AntiFraudKnowledge();
        knowledge.setId(id);
        knowledge.setPublishStatus("0"); // 草稿
        knowledge.setAuditBy(auditBy);
        knowledge.setAuditTime(DateUtils.getNowDate());
        knowledge.setAuditRemark(auditRemark);
        return antiFraudKnowledgeMapper.updateAntiFraudKnowledge(knowledge);
    }

    /**
     * 发布知识（提交审核）
     * 
     * @param id 知识ID
     * @return 结果
     */
    @Override
    public int publishKnowledge(Long id)
    {
        AntiFraudKnowledge knowledge = new AntiFraudKnowledge();
        knowledge.setId(id);
        knowledge.setPublishStatus("1"); // 待审核
        return antiFraudKnowledgeMapper.updateAntiFraudKnowledge(knowledge);
    }

    /**
     * 下架知识
     * 
     * @param id 知识ID
     * @return 结果
     */
    @Override
    public int offlineKnowledge(Long id)
    {
        AntiFraudKnowledge knowledge = new AntiFraudKnowledge();
        knowledge.setId(id);
        knowledge.setPublishStatus("3"); // 已下架
        return antiFraudKnowledgeMapper.updateAntiFraudKnowledge(knowledge);
    }

    /**
     * 置顶/取消置顶
     * 
     * @param id 知识ID
     * @param isTop 是否置顶
     * @return 结果
     */
    @Override
    public int toggleTop(Long id, String isTop)
    {
        AntiFraudKnowledge knowledge = new AntiFraudKnowledge();
        knowledge.setId(id);
        knowledge.setIsTop(isTop);
        return antiFraudKnowledgeMapper.updateAntiFraudKnowledge(knowledge);
    }

    /**
     * 推荐/取消推荐
     * 
     * @param id 知识ID
     * @param isRecommend 是否推荐
     * @return 结果
     */
    @Override
    public int toggleRecommend(Long id, String isRecommend)
    {
        AntiFraudKnowledge knowledge = new AntiFraudKnowledge();
        knowledge.setId(id);
        knowledge.setIsRecommend(isRecommend);
        return antiFraudKnowledgeMapper.updateAntiFraudKnowledge(knowledge);
    }

    /**
     * 增加浏览次数
     * 
     * @param id 知识ID
     * @return 结果
     */
    @Override
    public int increaseViewCount(Long id)
    {
        return antiFraudKnowledgeMapper.increaseViewCount(id);
    }

    /**
     * 查询推荐知识列表
     * 
     * @param limit 限制数量
     * @return 反诈知识集合
     */
    @Override
    public List<AntiFraudKnowledge> selectRecommendKnowledgeList(int limit)
    {
        return antiFraudKnowledgeMapper.selectRecommendKnowledgeList(limit);
    }
}

