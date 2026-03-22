package com.ruoyi.antifraud.mapper;

import com.ruoyi.antifraud.domain.AntiFraudKnowledgeComment;

import java.util.List;

/**
 * 知识评论Mapper接口
 * 
 * @author ruoyi
 */
public interface AntiFraudKnowledgeCommentMapper 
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
     * 删除知识评论
     * 
     * @param id 知识评论主键
     * @return 结果
     */
    public int deleteAntiFraudKnowledgeCommentById(Long id);

    /**
     * 批量删除知识评论
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAntiFraudKnowledgeCommentByIds(Long[] ids);

    /**
     * 查询某知识的顶级评论列表
     * 
     * @param knowledgeId 知识ID
     * @return 顶级评论列表
     */
    public List<AntiFraudKnowledgeComment> selectTopCommentsByKnowledgeId(Long knowledgeId);

    /**
     * 查询某评论的子评论列表
     * 
     * @param parentId 父评论ID
     * @return 子评论列表
     */
    public List<AntiFraudKnowledgeComment> selectChildCommentsByParentId(Long parentId);

    /**
     * 增加评论点赞数
     * 
     * @param id 评论ID
     * @return 结果
     */
    public int increaseLikeCount(Long id);

    /**
     * 减少评论点赞数
     * 
     * @param id 评论ID
     * @return 结果
     */
    public int decreaseLikeCount(Long id);

    /**
     * 统计某知识的评论数
     * 
     * @param knowledgeId 知识ID
     * @return 评论数
     */
    public int countByKnowledgeId(Long knowledgeId);

    /**
     * 统计某用户的评论数
     * 
     * @param userId 用户ID
     * @return 评论数
     */
    public int countByUserId(Long userId);
}

