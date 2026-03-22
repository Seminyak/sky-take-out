package com.ruoyi.antifraud.service.impl;

import com.ruoyi.antifraud.domain.AntiFraudKnowledgeComment;
import com.ruoyi.antifraud.mapper.AntiFraudKnowledgeCommentMapper;
import com.ruoyi.antifraud.service.IAntiFraudKnowledgeCommentService;
import com.ruoyi.common.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 知识评论Service业务层处理
 * 
 * @author ruoyi
 */
@Service
public class AntiFraudKnowledgeCommentServiceImpl implements IAntiFraudKnowledgeCommentService 
{
    @Autowired
    private AntiFraudKnowledgeCommentMapper antiFraudKnowledgeCommentMapper;

    /**
     * 查询知识评论
     * 
     * @param id 知识评论主键
     * @return 知识评论
     */
    @Override
    public AntiFraudKnowledgeComment selectAntiFraudKnowledgeCommentById(Long id)
    {
        return antiFraudKnowledgeCommentMapper.selectAntiFraudKnowledgeCommentById(id);
    }

    /**
     * 查询知识评论列表
     * 
     * @param antiFraudKnowledgeComment 知识评论
     * @return 知识评论
     */
    @Override
    public List<AntiFraudKnowledgeComment> selectAntiFraudKnowledgeCommentList(AntiFraudKnowledgeComment antiFraudKnowledgeComment)
    {
        return antiFraudKnowledgeCommentMapper.selectAntiFraudKnowledgeCommentList(antiFraudKnowledgeComment);
    }

    /**
     * 新增知识评论
     * 
     * @param antiFraudKnowledgeComment 知识评论
     * @return 结果
     */
    @Override
    public int insertAntiFraudKnowledgeComment(AntiFraudKnowledgeComment antiFraudKnowledgeComment)
    {
        antiFraudKnowledgeComment.setCreateTime(new Date());
        return antiFraudKnowledgeCommentMapper.insertAntiFraudKnowledgeComment(antiFraudKnowledgeComment);
    }

    /**
     * 修改知识评论
     * 
     * @param antiFraudKnowledgeComment 知识评论
     * @return 结果
     */
    @Override
    public int updateAntiFraudKnowledgeComment(AntiFraudKnowledgeComment antiFraudKnowledgeComment)
    {
        return antiFraudKnowledgeCommentMapper.updateAntiFraudKnowledgeComment(antiFraudKnowledgeComment);
    }

    /**
     * 批量删除知识评论
     * 
     * @param ids 需要删除的知识评论主键
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteAntiFraudKnowledgeCommentByIds(Long[] ids)
    {
        // 删除评论及其所有子评论
        for (Long id : ids)
        {
            deleteCommentAndChildren(id);
        }
        return ids.length;
    }

    /**
     * 删除知识评论信息
     * 
     * @param id 知识评论主键
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteAntiFraudKnowledgeCommentById(Long id)
    {
        return deleteCommentAndChildren(id);
    }

    /**
     * 递归删除评论及其所有子评论
     * 
     * @param id 评论ID
     * @return 删除数量
     */
    private int deleteCommentAndChildren(Long id)
    {
        // 查询所有子评论
        List<AntiFraudKnowledgeComment> children = antiFraudKnowledgeCommentMapper.selectChildCommentsByParentId(id);
        
        // 递归删除子评论
        for (AntiFraudKnowledgeComment child : children)
        {
            deleteCommentAndChildren(child.getId());
        }
        
        // 删除当前评论
        return antiFraudKnowledgeCommentMapper.deleteAntiFraudKnowledgeCommentById(id);
    }

    /**
     * 查询某知识的评论树（包含子评论）
     * 
     * @param knowledgeId 知识ID
     * @return 评论树列表
     */
    @Override
    public List<AntiFraudKnowledgeComment> selectCommentTreeByKnowledgeId(Long knowledgeId)
    {
        // 查询所有顶级评论
        List<AntiFraudKnowledgeComment> topComments = antiFraudKnowledgeCommentMapper.selectTopCommentsByKnowledgeId(knowledgeId);
        
        // 为每个顶级评论加载子评论
        for (AntiFraudKnowledgeComment comment : topComments)
        {
            loadChildComments(comment);
        }
        
        return topComments;
    }

    /**
     * 递归加载子评论
     * 
     * @param comment 父评论
     */
    private void loadChildComments(AntiFraudKnowledgeComment comment)
    {
        List<AntiFraudKnowledgeComment> children = antiFraudKnowledgeCommentMapper.selectChildCommentsByParentId(comment.getId());
        
        if (children != null && !children.isEmpty())
        {
            for (AntiFraudKnowledgeComment child : children)
            {
                loadChildComments(child); // 递归加载
            }
            comment.setChildren(children);
        }
        else
        {
            comment.setChildren(new ArrayList<>());
        }
    }

    /**
     * 发表评论
     * 
     * @param comment 评论对象
     * @return 结果
     */
    @Override
    @Transactional
    public int publishComment(AntiFraudKnowledgeComment comment)
    {
        Long userId = SecurityUtils.getUserId();
        comment.setUserId(userId);
        comment.setCreateTime(new Date());
        comment.setLikeCount(0);
        comment.setStatus("0"); // 默认正常状态
        
        if (comment.getParentId() == null)
        {
            comment.setParentId(0L); // 顶级评论
        }
        
        return antiFraudKnowledgeCommentMapper.insertAntiFraudKnowledgeComment(comment);
    }

    /**
     * 评论点赞
     * 
     * @param id 评论ID
     * @return 结果
     */
    @Override
    public int likeComment(Long id)
    {
        // TODO: 可以添加点赞记录表，防止重复点赞
        return antiFraudKnowledgeCommentMapper.increaseLikeCount(id);
    }

    /**
     * 取消点赞
     * 
     * @param id 评论ID
     * @return 结果
     */
    @Override
    public int unlikeComment(Long id)
    {
        return antiFraudKnowledgeCommentMapper.decreaseLikeCount(id);
    }

    /**
     * 审核评论（管理员）
     * 
     * @param id 评论ID
     * @param status 状态（0正常 1隐藏）
     * @return 结果
     */
    @Override
    public int auditComment(Long id, String status)
    {
        AntiFraudKnowledgeComment comment = new AntiFraudKnowledgeComment();
        comment.setId(id);
        comment.setStatus(status);
        return antiFraudKnowledgeCommentMapper.updateAntiFraudKnowledgeComment(comment);
    }

    /**
     * 统计某知识的评论数
     * 
     * @param knowledgeId 知识ID
     * @return 评论数
     */
    @Override
    public int countByKnowledgeId(Long knowledgeId)
    {
        return antiFraudKnowledgeCommentMapper.countByKnowledgeId(knowledgeId);
    }
}

