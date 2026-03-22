package com.ruoyi.antifraud.service.impl;

import com.ruoyi.antifraud.domain.AntiFraudKnowledgeCollect;
import com.ruoyi.antifraud.mapper.AntiFraudKnowledgeCollectMapper;
import com.ruoyi.antifraud.mapper.AntiFraudKnowledgeMapper;
import com.ruoyi.antifraud.service.IAntiFraudKnowledgeCollectService;
import com.ruoyi.common.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

/**
 * 知识收藏Service业务层处理
 * 
 * @author ruoyi
 */
@Service
public class AntiFraudKnowledgeCollectServiceImpl implements IAntiFraudKnowledgeCollectService 
{
    @Autowired
    private AntiFraudKnowledgeCollectMapper antiFraudKnowledgeCollectMapper;

    @Autowired
    private AntiFraudKnowledgeMapper antiFraudKnowledgeMapper;

    /**
     * 查询知识收藏
     * 
     * @param id 知识收藏主键
     * @return 知识收藏
     */
    @Override
    public AntiFraudKnowledgeCollect selectAntiFraudKnowledgeCollectById(Long id)
    {
        return antiFraudKnowledgeCollectMapper.selectAntiFraudKnowledgeCollectById(id);
    }

    /**
     * 查询知识收藏列表
     * 
     * @param antiFraudKnowledgeCollect 知识收藏
     * @return 知识收藏
     */
    @Override
    public List<AntiFraudKnowledgeCollect> selectAntiFraudKnowledgeCollectList(AntiFraudKnowledgeCollect antiFraudKnowledgeCollect)
    {
        return antiFraudKnowledgeCollectMapper.selectAntiFraudKnowledgeCollectList(antiFraudKnowledgeCollect);
    }

    /**
     * 新增知识收藏
     * 
     * @param antiFraudKnowledgeCollect 知识收藏
     * @return 结果
     */
    @Override
    public int insertAntiFraudKnowledgeCollect(AntiFraudKnowledgeCollect antiFraudKnowledgeCollect)
    {
        antiFraudKnowledgeCollect.setCreateTime(new Date());
        return antiFraudKnowledgeCollectMapper.insertAntiFraudKnowledgeCollect(antiFraudKnowledgeCollect);
    }

    /**
     * 删除知识收藏
     * 
     * @param id 知识收藏主键
     * @return 结果
     */
    @Override
    public int deleteAntiFraudKnowledgeCollectById(Long id)
    {
        return antiFraudKnowledgeCollectMapper.deleteAntiFraudKnowledgeCollectById(id);
    }

    /**
     * 批量删除知识收藏
     * 
     * @param ids 需要删除的知识收藏主键
     * @return 结果
     */
    @Override
    public int deleteAntiFraudKnowledgeCollectByIds(Long[] ids)
    {
        return antiFraudKnowledgeCollectMapper.deleteAntiFraudKnowledgeCollectByIds(ids);
    }

    /**
     * 收藏知识
     * 
     * @param knowledgeId 知识ID
     * @return 结果
     */
    @Override
    @Transactional
    public int collectKnowledge(Long knowledgeId)
    {
        Long userId = SecurityUtils.getUserId();
        
        // 检查是否已收藏
        AntiFraudKnowledgeCollect exists = antiFraudKnowledgeCollectMapper.checkCollectExists(userId, knowledgeId);
        if (exists != null)
        {
            return 0; // 已收藏，不重复添加
        }
        
        // 新增收藏
        AntiFraudKnowledgeCollect collect = new AntiFraudKnowledgeCollect();
        collect.setUserId(userId);
        collect.setKnowledgeId(knowledgeId);
        collect.setCreateTime(new Date());
        int result = antiFraudKnowledgeCollectMapper.insertAntiFraudKnowledgeCollect(collect);
        
        // 增加知识的收藏数
        if (result > 0)
        {
            antiFraudKnowledgeMapper.increaseCollectCount(knowledgeId);
        }
        
        return result;
    }

    /**
     * 取消收藏
     * 
     * @param knowledgeId 知识ID
     * @return 结果
     */
    @Override
    @Transactional
    public int uncollectKnowledge(Long knowledgeId)
    {
        Long userId = SecurityUtils.getUserId();
        
        // 删除收藏记录
        int result = antiFraudKnowledgeCollectMapper.deleteByUserIdAndKnowledgeId(userId, knowledgeId);
        
        // 减少知识的收藏数
        if (result > 0)
        {
            // TODO: 在知识表添加collect_count字段后，这里减少收藏数
            // antiFraudKnowledgeMapper.decreaseCollectCount(knowledgeId);
        }
        
        return result;
    }

    /**
     * 根据知识ID和用户ID删除收藏
     * 
     * @param knowledgeId 知识ID
     * @param userId 用户ID
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteByKnowledgeIdAndUserId(Long knowledgeId, Long userId)
    {
        // 删除收藏记录
        int result = antiFraudKnowledgeCollectMapper.deleteByUserIdAndKnowledgeId(userId, knowledgeId);
        
        // 减少知识的收藏数
        if (result > 0)
        {
            // TODO: 在知识表添加collect_count字段后，这里减少收藏数
            // antiFraudKnowledgeMapper.decreaseCollectCount(knowledgeId);
        }
        
        return result;
    }

    /**
     * 检查是否已收藏
     * 
     * @param knowledgeId 知识ID
     * @return true已收藏 false未收藏
     */
    @Override
    public boolean isCollected(Long knowledgeId)
    {
        Long userId = SecurityUtils.getUserId();
        AntiFraudKnowledgeCollect exists = antiFraudKnowledgeCollectMapper.checkCollectExists(userId, knowledgeId);
        return exists != null;
    }

    /**
     * 查询我的收藏列表
     * 
     * @param antiFraudKnowledgeCollect 查询条件
     * @return 收藏列表
     */
    @Override
    public List<AntiFraudKnowledgeCollect> selectMyCollectList(AntiFraudKnowledgeCollect antiFraudKnowledgeCollect)
    {
        Long userId = SecurityUtils.getUserId();
        antiFraudKnowledgeCollect.setUserId(userId);
        return antiFraudKnowledgeCollectMapper.selectAntiFraudKnowledgeCollectList(antiFraudKnowledgeCollect);
    }

    /**
     * 统计某知识的收藏数
     * 
     * @param knowledgeId 知识ID
     * @return 收藏数
     */
    @Override
    public int countByKnowledgeId(Long knowledgeId)
    {
        return antiFraudKnowledgeCollectMapper.countByKnowledgeId(knowledgeId);
    }
}

