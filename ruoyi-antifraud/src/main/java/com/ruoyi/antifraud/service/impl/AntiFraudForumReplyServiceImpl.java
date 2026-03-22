package com.ruoyi.antifraud.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.antifraud.mapper.AntiFraudForumReplyMapper;
import com.ruoyi.antifraud.mapper.AntiFraudForumPostMapper;
import com.ruoyi.antifraud.domain.AntiFraudForumReply;
import com.ruoyi.antifraud.service.IAntiFraudForumReplyService;

/**
 * 论坛回复Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
@Service
public class AntiFraudForumReplyServiceImpl implements IAntiFraudForumReplyService 
{
    @Autowired
    private AntiFraudForumReplyMapper antiFraudForumReplyMapper;

    @Autowired
    private AntiFraudForumPostMapper antiFraudForumPostMapper;

    @Override
    public AntiFraudForumReply selectAntiFraudForumReplyById(Long id)
    {
        return antiFraudForumReplyMapper.selectAntiFraudForumReplyById(id);
    }

    @Override
    public List<AntiFraudForumReply> selectAntiFraudForumReplyList(AntiFraudForumReply antiFraudForumReply)
    {
        return antiFraudForumReplyMapper.selectAntiFraudForumReplyList(antiFraudForumReply);
    }

    @Override
    public List<AntiFraudForumReply> selectReplyListByPostId(Long postId)
    {
        return antiFraudForumReplyMapper.selectReplyListByPostId(postId);
    }

    @Override
    @Transactional
    public int insertAntiFraudForumReply(AntiFraudForumReply antiFraudForumReply)
    {
        int result = antiFraudForumReplyMapper.insertAntiFraudForumReply(antiFraudForumReply);
        
        // 增加帖子回复数
        if (result > 0 && antiFraudForumReply.getPostId() != null)
        {
            antiFraudForumPostMapper.increaseReplyCount(antiFraudForumReply.getPostId());
        }
        
        return result;
    }

    @Override
    public int updateAntiFraudForumReply(AntiFraudForumReply antiFraudForumReply)
    {
        return antiFraudForumReplyMapper.updateAntiFraudForumReply(antiFraudForumReply);
    }

    @Override
    public int deleteAntiFraudForumReplyByIds(Long[] ids)
    {
        return antiFraudForumReplyMapper.deleteAntiFraudForumReplyByIds(ids);
    }

    @Override
    public int deleteAntiFraudForumReplyById(Long id)
    {
        return antiFraudForumReplyMapper.deleteAntiFraudForumReplyById(id);
    }

    @Override
    public int likeReply(Long id)
    {
        return antiFraudForumReplyMapper.likeReply(id);
    }
}
