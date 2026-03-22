package com.ruoyi.antifraud.domain;

import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 论坛帖子对象 anti_fraud_forum_post
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
public class AntiFraudForumPost
{
    private static final long serialVersionUID = 1L;

    /** 帖子ID */
    private Long id;

    /** 板块ID */
    @Excel(name = "板块ID")
    private Long boardId;

    /** 用户ID */
    @Excel(name = "用户ID")
    private Long userId;

    /** 帖子标题 */
    @Excel(name = "帖子标题")
    private String title;

    /** 帖子内容 */
    @Excel(name = "帖子内容")
    private String content;

    /** 图片（多个用逗号分隔） */
    @Excel(name = "图片")
    private String images;

    /** 是否置顶（0否 1是） */
    @Excel(name = "是否置顶", readConverterExp = "0=否,1=是")
    private String isTop;

    /** 是否精华（0否 1是） */
    @Excel(name = "是否精华", readConverterExp = "0=否,1=是")
    private String isEssence;

    /** 浏览数 */
    @Excel(name = "浏览数")
    private Integer viewCount;

    /** 点赞数 */
    @Excel(name = "点赞数")
    private Integer likeCount;

    /** 回复数 */
    @Excel(name = "回复数")
    private Integer replyCount;

    /** 最后回复时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "最后回复时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date lastReplyTime;

    /** 状态（0待审核 1已发布 2已隐藏） */
    @Excel(name = "状态", readConverterExp = "0=待审核,1=已发布,2=已隐藏")
    private String status;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    /** 非数据库字段 */
    private String boardName;
    private String nickName;
    private String avatar;
    private List<AntiFraudForumReply> replies;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setBoardId(Long boardId) 
    {
        this.boardId = boardId;
    }

    public Long getBoardId() 
    {
        return boardId;
    }

    public void setUserId(Long userId) 
    {
        this.userId = userId;
    }

    public Long getUserId() 
    {
        return userId;
    }

    public void setTitle(String title) 
    {
        this.title = title;
    }

    public String getTitle() 
    {
        return title;
    }

    public void setContent(String content) 
    {
        this.content = content;
    }

    public String getContent() 
    {
        return content;
    }

    public void setImages(String images) 
    {
        this.images = images;
    }

    public String getImages() 
    {
        return images;
    }

    public void setIsTop(String isTop) 
    {
        this.isTop = isTop;
    }

    public String getIsTop() 
    {
        return isTop;
    }

    public void setIsEssence(String isEssence) 
    {
        this.isEssence = isEssence;
    }

    public String getIsEssence() 
    {
        return isEssence;
    }

    public void setViewCount(Integer viewCount) 
    {
        this.viewCount = viewCount;
    }

    public Integer getViewCount() 
    {
        return viewCount;
    }

    public void setLikeCount(Integer likeCount) 
    {
        this.likeCount = likeCount;
    }

    public Integer getLikeCount() 
    {
        return likeCount;
    }

    public void setReplyCount(Integer replyCount) 
    {
        this.replyCount = replyCount;
    }

    public Integer getReplyCount() 
    {
        return replyCount;
    }

    public void setLastReplyTime(Date lastReplyTime) 
    {
        this.lastReplyTime = lastReplyTime;
    }

    public Date getLastReplyTime() 
    {
        return lastReplyTime;
    }

    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }

    public void setCreateTime(Date createTime) 
    {
        this.createTime = createTime;
    }

    public Date getCreateTime() 
    {
        return createTime;
    }

    public void setUpdateTime(Date updateTime) 
    {
        this.updateTime = updateTime;
    }

    public Date getUpdateTime() 
    {
        return updateTime;
    }

    public String getBoardName()
    {
        return boardName;
    }

    public void setBoardName(String boardName)
    {
        this.boardName = boardName;
    }

    public String getNickName()
    {
        return nickName;
    }

    public void setNickName(String nickName)
    {
        this.nickName = nickName;
    }

    public String getAvatar()
    {
        return avatar;
    }

    public void setAvatar(String avatar)
    {
        this.avatar = avatar;
    }

    public List<AntiFraudForumReply> getReplies()
    {
        return replies;
    }

    public void setReplies(List<AntiFraudForumReply> replies)
    {
        this.replies = replies;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("boardId", getBoardId())
            .append("userId", getUserId())
            .append("title", getTitle())
            .append("content", getContent())
            .append("images", getImages())
            .append("isTop", getIsTop())
            .append("isEssence", getIsEssence())
            .append("viewCount", getViewCount())
            .append("likeCount", getLikeCount())
            .append("replyCount", getReplyCount())
            .append("lastReplyTime", getLastReplyTime())
            .append("status", getStatus())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
