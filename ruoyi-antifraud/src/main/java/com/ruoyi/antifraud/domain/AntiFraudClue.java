package com.ruoyi.antifraud.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 线索信息对象 anti_fraud_clue
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
public class AntiFraudClue extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 线索ID */
    private Long id;

    /** 线索编号 */
    @Excel(name = "线索编号")
    private String clueNo;

    /** 分类ID */
    @Excel(name = "分类ID")
    private Long categoryId;

    /** 分类名称 */
    @Excel(name = "分类名称")
    private String categoryName;

    /** 线索标题 */
    @Excel(name = "线索标题")
    private String title;

    /** 线索描述 */
    @Excel(name = "线索描述")
    private String description;

    /** 证据文件（JSON数组） */
    private String evidenceFiles;

    /** 联系方式 */
    @Excel(name = "联系方式")
    private String contactInfo;

    /** 事发地点 */
    @Excel(name = "事发地点")
    private String location;

    /** 发生时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "发生时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date occurTime;

    /** 是否匿名（0否 1是） */
    @Excel(name = "是否匿名", readConverterExp = "0=否,1=是")
    private String isAnonymous;

    /** 提交用户ID */
    private Long submitUserId;

    /** 提交用户昵称 */
    @Excel(name = "提交用户")
    private String submitUserName;

    /** 提交时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "提交时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date submitTime;

    /** 紧急程度（1紧急 2一般 3不紧急） */
    @Excel(name = "紧急程度", readConverterExp = "1=紧急,2=一般,3=不紧急")
    private String priorityLevel;

    /** 处理状态（0待处理 1处理中 2已处理 3已关闭） */
    @Excel(name = "处理状态", readConverterExp = "0=待处理,1=处理中,2=已处理,3=已关闭")
    private String processStatus;

    /** 分配给（用户ID） */
    private Long assignTo;

    /** 分配给（用户昵称） */
    @Excel(name = "处理人")
    private String assignToName;

    /** 分配时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date assignTime;

    /** 处理结果 */
    private String processResult;

    /** 处理时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date processTime;

    /** 关闭时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date closeTime;

    /** 反馈内容 */
    private String feedbackContent;

    /** 反馈时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date feedbackTime;

    /** 是否已核实（0未核实 1已核实） */
    @Excel(name = "是否已核实", readConverterExp = "0=未核实,1=已核实")
    private String isVerified;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setClueNo(String clueNo) 
    {
        this.clueNo = clueNo;
    }

    public String getClueNo() 
    {
        return clueNo;
    }

    public void setCategoryId(Long categoryId) 
    {
        this.categoryId = categoryId;
    }

    public Long getCategoryId() 
    {
        return categoryId;
    }

    public void setCategoryName(String categoryName) 
    {
        this.categoryName = categoryName;
    }

    public String getCategoryName() 
    {
        return categoryName;
    }

    public void setTitle(String title) 
    {
        this.title = title;
    }

    public String getTitle() 
    {
        return title;
    }

    public void setDescription(String description) 
    {
        this.description = description;
    }

    public String getDescription() 
    {
        return description;
    }

    public void setEvidenceFiles(String evidenceFiles) 
    {
        this.evidenceFiles = evidenceFiles;
    }

    public String getEvidenceFiles() 
    {
        return evidenceFiles;
    }

    public void setContactInfo(String contactInfo) 
    {
        this.contactInfo = contactInfo;
    }

    public String getContactInfo() 
    {
        return contactInfo;
    }

    public void setLocation(String location) 
    {
        this.location = location;
    }

    public String getLocation() 
    {
        return location;
    }

    public void setOccurTime(Date occurTime) 
    {
        this.occurTime = occurTime;
    }

    public Date getOccurTime() 
    {
        return occurTime;
    }

    public void setIsAnonymous(String isAnonymous) 
    {
        this.isAnonymous = isAnonymous;
    }

    public String getIsAnonymous() 
    {
        return isAnonymous;
    }

    public void setSubmitUserId(Long submitUserId) 
    {
        this.submitUserId = submitUserId;
    }

    public Long getSubmitUserId() 
    {
        return submitUserId;
    }

    public void setSubmitUserName(String submitUserName) 
    {
        this.submitUserName = submitUserName;
    }

    public String getSubmitUserName() 
    {
        return submitUserName;
    }

    public void setSubmitTime(Date submitTime) 
    {
        this.submitTime = submitTime;
    }

    public Date getSubmitTime() 
    {
        return submitTime;
    }

    public void setPriorityLevel(String priorityLevel) 
    {
        this.priorityLevel = priorityLevel;
    }

    public String getPriorityLevel() 
    {
        return priorityLevel;
    }

    public void setProcessStatus(String processStatus) 
    {
        this.processStatus = processStatus;
    }

    public String getProcessStatus() 
    {
        return processStatus;
    }

    public void setAssignTo(Long assignTo) 
    {
        this.assignTo = assignTo;
    }

    public Long getAssignTo() 
    {
        return assignTo;
    }

    public void setAssignToName(String assignToName) 
    {
        this.assignToName = assignToName;
    }

    public String getAssignToName() 
    {
        return assignToName;
    }

    public void setAssignTime(Date assignTime) 
    {
        this.assignTime = assignTime;
    }

    public Date getAssignTime() 
    {
        return assignTime;
    }

    public void setProcessResult(String processResult) 
    {
        this.processResult = processResult;
    }

    public String getProcessResult() 
    {
        return processResult;
    }

    public void setProcessTime(Date processTime) 
    {
        this.processTime = processTime;
    }

    public Date getProcessTime() 
    {
        return processTime;
    }

    public void setCloseTime(Date closeTime) 
    {
        this.closeTime = closeTime;
    }

    public Date getCloseTime() 
    {
        return closeTime;
    }

    public void setFeedbackContent(String feedbackContent) 
    {
        this.feedbackContent = feedbackContent;
    }

    public String getFeedbackContent() 
    {
        return feedbackContent;
    }

    public void setFeedbackTime(Date feedbackTime) 
    {
        this.feedbackTime = feedbackTime;
    }

    public Date getFeedbackTime() 
    {
        return feedbackTime;
    }

    public void setIsVerified(String isVerified) 
    {
        this.isVerified = isVerified;
    }

    public String getIsVerified() 
    {
        return isVerified;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("clueNo", getClueNo())
            .append("categoryId", getCategoryId())
            .append("title", getTitle())
            .append("description", getDescription())
            .append("evidenceFiles", getEvidenceFiles())
            .append("contactInfo", getContactInfo())
            .append("location", getLocation())
            .append("occurTime", getOccurTime())
            .append("isAnonymous", getIsAnonymous())
            .append("submitUserId", getSubmitUserId())
            .append("submitTime", getSubmitTime())
            .append("priorityLevel", getPriorityLevel())
            .append("processStatus", getProcessStatus())
            .append("assignTo", getAssignTo())
            .append("assignTime", getAssignTime())
            .append("processResult", getProcessResult())
            .append("processTime", getProcessTime())
            .append("closeTime", getCloseTime())
            .append("feedbackContent", getFeedbackContent())
            .append("feedbackTime", getFeedbackTime())
            .append("isVerified", getIsVerified())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}

