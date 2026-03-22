package com.ruoyi.antifraud.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.antifraud.mapper.AntiFraudForumPostMapper;
import com.ruoyi.antifraud.domain.AntiFraudForumPost;
import com.ruoyi.antifraud.service.IAntiFraudForumPostService;

/**
 * 论坛帖子Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
@Service
public class AntiFraudForumPostServiceImpl implements IAntiFraudForumPostService 
{
    @Autowired
    private AntiFraudForumPostMapper antiFraudForumPostMapper;

    @Override
    public AntiFraudForumPost selectAntiFraudForumPostById(Long id)
    {
        return antiFraudForumPostMapper.selectAntiFraudForumPostById(id);
    }

    @Override
    public List<AntiFraudForumPost> selectAntiFraudForumPostList(AntiFraudForumPost antiFraudForumPost)
    {
        return antiFraudForumPostMapper.selectAntiFraudForumPostList(antiFraudForumPost);
    }

    @Override
    public List<AntiFraudForumPost> selectHotPostList(int limit)
    {
        return antiFraudForumPostMapper.selectHotPostList(limit);
    }

    @Override
    public int insertAntiFraudForumPost(AntiFraudForumPost antiFraudForumPost)
    {
        return antiFraudForumPostMapper.insertAntiFraudForumPost(antiFraudForumPost);
    }

    @Override
    public int updateAntiFraudForumPost(AntiFraudForumPost antiFraudForumPost)
    {
        return antiFraudForumPostMapper.updateAntiFraudForumPost(antiFraudForumPost);
    }

    @Override
    public int deleteAntiFraudForumPostByIds(Long[] ids)
    {
        return antiFraudForumPostMapper.deleteAntiFraudForumPostByIds(ids);
    }

    @Override
    public int deleteAntiFraudForumPostById(Long id)
    {
        return antiFraudForumPostMapper.deleteAntiFraudForumPostById(id);
    }

    @Override
    public int likePost(Long id)
    {
        return antiFraudForumPostMapper.likePost(id);
    }

    @Override
    public int increaseViewCount(Long id)
    {
        return antiFraudForumPostMapper.increaseViewCount(id);
    }

    @Override
    public int increaseReplyCount(Long id)
    {
        return antiFraudForumPostMapper.increaseReplyCount(id);
    }

    @Override
    public int topPost(Long id, String isTop)
    {
        return antiFraudForumPostMapper.topPost(id, isTop);
    }

    @Override
    public int essencePost(Long id, String isEssence)
    {
        return antiFraudForumPostMapper.essencePost(id, isEssence);
    }

    @Override
    public int auditPost(Long id, String status)
    {
        return antiFraudForumPostMapper.auditPost(id, status);
    }
}
