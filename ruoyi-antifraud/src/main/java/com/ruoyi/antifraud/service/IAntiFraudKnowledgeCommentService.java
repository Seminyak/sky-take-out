package com.ruoyi.antifraud.service;

import com.ruoyi.antifraud.domain.AntiFraudKnowledgeComment;

import java.util.List;

/**
 * 知识评论Service接口
 * 
 * @author ruoyi
 */
public interface IAntiFraudKnowledgeCommentService 
{
    /**
     * 查询知识评论
     * 
     * @param id 知识评论主键
     * @return 知识评论
     */
    public AntiFraudKnowledgeComment selectAntiFraudKnowledgeCommentById(Long id);

    /**
     * 查询知识评论列表
     * 
     * @param antiFraudKnowledgeComment 知识评论
     * @return 知识评论集合
     */
    public List<AntiFraudKnowledgeComment> selectAntiFraudKnowledgeCommentList(AntiFraudKnowledgeComment antiFraudKnowledgeComment);

    /**
     * 新增知识评论
     * 
     * @param antiFraudKnowledgeComment 知识评论
     * @return 结果
     */
    public int insertAntiFraudKnowledgeComment(AntiFraudKnowledgeComment antiFraudKnowledgeComment);

    /**
     * 修改知识评论
     * 
     * @param antiFraudKnowledgeComment 知识评论
     * @return 结果
     */
    public int updateAntiFraudKnowledgeComment(AntiFraudKnowledgeComment antiFraudKnowledgeComment);

    /**
     * 批量删除知识评论
     * 
     * @param ids 需要删除的知识评论主键集合
     * @return 结果
     */
    public int deleteAntiFraudKnowledgeCommentByIds(Long[] ids);

    /**
     * 删除知识评论信息
     * 
     * @param id 知识评论主键
     * @return 结果
     */
    public int deleteAntiFraudKnowledgeCommentById(Long id);

    /**
     * 查询某知识的评论树（包含子评论）
     * 
     * @param knowledgeId 知识ID
     * @return 评论树列表
     */
    public List<AntiFraudKnowledgeComment> selectCommentTreeByKnowledgeId(Long knowledgeId);

    /**
     * 发表评论
     * 
     * @param comment 评论对象
     * @return 结果
     */
    public int publishComment(AntiFraudKnowledgeComment comment);

    /**
     * 评论点赞
     * 
     * @param id 评论ID
     * @return 结果
     */
    public int likeComment(Long id);

    /**
     * 取消点赞
     * 
     * @param id 评论ID
     * @return 结果
     */
    public int unlikeComment(Long id);

    /**
     * 审核评论（管理员）
     * 
     * @param id 评论ID
     * @param status 状态（0正常 1隐藏）
     * @return 结果
     */
    public int auditComment(Long id, String status);

    /**
     * 统计某知识的评论数
     * 
     * @param knowledgeId 知识ID
     * @return 评论数
     */
    public int countByKnowledgeId(Long knowledgeId);
}

