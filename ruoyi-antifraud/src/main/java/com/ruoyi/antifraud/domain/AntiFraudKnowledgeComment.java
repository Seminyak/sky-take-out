package com.ruoyi.antifraud.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;
import java.util.List;

/**
 * 知识评论对象 anti_fraud_knowledge_comment
 * 
 * @author ruoyi
 */
public class AntiFraudKnowledgeComment
{
    private static final long serialVersionUID = 1L;

    /** 评论ID */
    private Long id;

    /** 知识ID */
    @Excel(name = "知识ID")
    private Long knowledgeId;

    /** 用户ID */
    @Excel(name = "用户ID")
    private Long userId;

    /** 父评论ID（0为顶级评论） */
    @Excel(name = "父评论ID")
    private Long parentId;

    /** 评论内容 */
    @Excel(name = "评论内容")
    private String content;

    /** 点赞数 */
    @Excel(name = "点赞数")
    private Integer likeCount;

    /** 状态（0正常 1隐藏） */
    @Excel(name = "状态", readConverterExp = "0=正常,1=隐藏")
    private String status;

    /** 评论时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "评论时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    /** 知识标题 - 关联查询字段 */
    private String knowledgeTitle;

    /** 用户昵称 - 关联查询字段 */
    private String nickName;

    /** 用户头像 - 关联查询字段 */
    private String avatar;

    /** 父评论用户昵称 - 关联查询字段 */
    private String parentNickName;

    /** 子评论列表 */
    private List<AntiFraudKnowledgeComment> children;

    /** 是否点赞 - 当前用户是否点赞过 */
    private Boolean liked;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setKnowledgeId(Long knowledgeId) 
    {
        this.knowledgeId = knowledgeId;
    }

    public Long getKnowledgeId() 
    {
        return knowledgeId;
    }

    public void setUserId(Long userId) 
    {
        this.userId = userId;
    }

    public Long getUserId() 
    {
        return userId;
    }

    public void setParentId(Long parentId) 
    {
        this.parentId = parentId;
    }

    public Long getParentId() 
    {
        return parentId;
    }

    public void setContent(String content) 
    {
        this.content = content;
    }

    public String getContent() 
    {
        return content;
    }

    public void setLikeCount(Integer likeCount) 
    {
        this.likeCount = likeCount;
    }

    public Integer getLikeCount() 
    {
        return likeCount;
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

    public String getKnowledgeTitle()
    {
        return knowledgeTitle;
    }

    public void setKnowledgeTitle(String knowledgeTitle)
    {
        this.knowledgeTitle = knowledgeTitle;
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

    public String getParentNickName()
    {
        return parentNickName;
    }

    public void setParentNickName(String parentNickName)
    {
        this.parentNickName = parentNickName;
    }

    public List<AntiFraudKnowledgeComment> getChildren()
    {
        return children;
    }

    public void setChildren(List<AntiFraudKnowledgeComment> children)
    {
        this.children = children;
    }

    public Boolean getLiked()
    {
        return liked;
    }

    public void setLiked(Boolean liked)
    {
        this.liked = liked;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("knowledgeId", getKnowledgeId())
            .append("userId", getUserId())
            .append("parentId", getParentId())
            .append("content", getContent())
            .append("likeCount", getLikeCount())
            .append("status", getStatus())
            .append("createTime", getCreateTime())
            .toString();
    }
}

