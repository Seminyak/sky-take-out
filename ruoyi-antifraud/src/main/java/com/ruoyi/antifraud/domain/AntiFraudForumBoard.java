package com.ruoyi.antifraud.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 论坛板块对象 anti_fraud_forum_board
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
public class AntiFraudForumBoard extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 板块ID */
    private Long id;

    /** 板块名称 */
    @Excel(name = "板块名称")
    private String boardName;

    /** 板块描述 */
    @Excel(name = "板块描述")
    private String boardDesc;

    /** 图标 */
    @Excel(name = "图标")
    private String icon;

    /** 排序 */
    @Excel(name = "排序")
    private Integer sortOrder;

    /** 状态（0正常 1停用） */
    @Excel(name = "状态", readConverterExp = "0=正常,1=停用")
    private String status;

    /** 帖子数量（非数据库字段） */
    private Integer postCount;

    // 添加description字段作为boardDesc的别名，方便前端使用
    public String getDescription() {
        return this.boardDesc;
    }

    public void setDescription(String description) {
        this.boardDesc = description;
    }

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setBoardName(String boardName) 
    {
        this.boardName = boardName;
    }

    public String getBoardName() 
    {
        return boardName;
    }

    public void setBoardDesc(String boardDesc) 
    {
        this.boardDesc = boardDesc;
    }

    public String getBoardDesc() 
    {
        return boardDesc;
    }

    public void setIcon(String icon) 
    {
        this.icon = icon;
    }

    public String getIcon() 
    {
        return icon;
    }

    public void setSortOrder(Integer sortOrder) 
    {
        this.sortOrder = sortOrder;
    }

    public Integer getSortOrder() 
    {
        return sortOrder;
    }

    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }

    public Integer getPostCount()
    {
        return postCount;
    }

    public void setPostCount(Integer postCount)
    {
        this.postCount = postCount;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("boardName", getBoardName())
            .append("boardDesc", getBoardDesc())
            .append("icon", getIcon())
            .append("sortOrder", getSortOrder())
            .append("status", getStatus())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
