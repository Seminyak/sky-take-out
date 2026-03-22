package com.ruoyi.antifraud.mapper;

import java.util.List;
import com.ruoyi.antifraud.domain.AntiFraudForumPost;
import org.apache.ibatis.annotations.Param;

/**
 * 论坛帖子Mapper接口
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
public interface AntiFraudForumPostMapper 
{
    /**
     * 查询论坛帖子
     * 
     * @param id 论坛帖子主键
     * @return 论坛帖子
     */
    public AntiFraudForumPost selectAntiFraudForumPostById(Long id);

    /**
     * 查询论坛帖子列表
     * 
     * @param antiFraudForumPost 论坛帖子
     * @return 论坛帖子集合
     */
    public List<AntiFraudForumPost> selectAntiFraudForumPostList(AntiFraudForumPost antiFraudForumPost);

    /**
     * 查询热门帖子列表
     * 
     * @param limit 数量限制
     * @return 论坛帖子集合
     */
    public List<AntiFraudForumPost> selectHotPostList(@Param("limit") int limit);

    /**
     * 新增论坛帖子
     * 
     * @param antiFraudForumPost 论坛帖子
     * @return 结果
     */
    public int insertAntiFraudForumPost(AntiFraudForumPost antiFraudForumPost);

    /**
     * 修改论坛帖子
     * 
     * @param antiFraudForumPost 论坛帖子
     * @return 结果
     */
    public int updateAntiFraudForumPost(AntiFraudForumPost antiFraudForumPost);

    /**
     * 删除论坛帖子
     * 
     * @param id 论坛帖子主键
     * @return 结果
     */
    public int deleteAntiFraudForumPostById(Long id);

    /**
     * 批量删除论坛帖子
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAntiFraudForumPostByIds(Long[] ids);

    /**
     * 增加浏览数
     * 
     * @param id 帖子ID
     * @return 结果
     */
    public int increaseViewCount(Long id);

    /**
     * 点赞帖子
     * 
     * @param id 帖子ID
     * @return 结果
     */
    public int likePost(Long id);

    /**
     * 增加回复数
     * 
     * @param postId 帖子ID
     * @return 结果
     */
    public int increaseReplyCount(Long postId);

    /**
     * 置顶帖子
     * 
     * @param id 帖子ID
     * @param isTop 是否置顶
     * @return 结果
     */
    public int topPost(@Param("id") Long id, @Param("isTop") String isTop);

    /**
     * 设置精华
     * 
     * @param id 帖子ID
     * @param isEssence 是否精华
     * @return 结果
     */
    public int essencePost(@Param("id") Long id, @Param("isEssence") String isEssence);

    /**
     * 审核帖子
     * 
     * @param id 帖子ID
     * @param status 状态
     * @return 结果
     */
    public int auditPost(@Param("id") Long id, @Param("status") String status);
}
