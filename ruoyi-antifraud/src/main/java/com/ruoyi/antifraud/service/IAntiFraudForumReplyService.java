package com.ruoyi.antifraud.service;

import java.util.List;
import com.ruoyi.antifraud.domain.AntiFraudForumReply;

/**
 * 论坛回复Service接口
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
public interface IAntiFraudForumReplyService 
{
    /**
     * 查询论坛回复
     * 
     * @param id 论坛回复主键
     * @return 论坛回复
     */
    public AntiFraudForumReply selectAntiFraudForumReplyById(Long id);

    /**
     * 查询论坛回复列表
     * 
     * @param antiFraudForumReply 论坛回复
     * @return 论坛回复集合
     */
    public List<AntiFraudForumReply> selectAntiFraudForumReplyList(AntiFraudForumReply antiFraudForumReply);

    /**
     * 根据帖子ID查询回复列表
     * 
     * @param postId 帖子ID
     * @return 论坛回复集合
     */
    public List<AntiFraudForumReply> selectReplyListByPostId(Long postId);

    /**
     * 新增论坛回复
     * 
     * @param antiFraudForumReply 论坛回复
     * @return 结果
     */
    public int insertAntiFraudForumReply(AntiFraudForumReply antiFraudForumReply);

    /**
     * 修改论坛回复
     * 
     * @param antiFraudForumReply 论坛回复
     * @return 结果
     */
    public int updateAntiFraudForumReply(AntiFraudForumReply antiFraudForumReply);

    /**
     * 批量删除论坛回复
     * 
     * @param ids 需要删除的论坛回复主键集合
     * @return 结果
     */
    public int deleteAntiFraudForumReplyByIds(Long[] ids);

    /**
     * 删除论坛回复信息
     * 
     * @param id 论坛回复主键
     * @return 结果
     */
    public int deleteAntiFraudForumReplyById(Long id);

    /**
     * 点赞回复
     * 
     * @param id 回复ID
     * @return 结果
     */
    public int likeReply(Long id);
}
