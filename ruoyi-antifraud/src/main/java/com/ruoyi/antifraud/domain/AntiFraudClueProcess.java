package com.ruoyi.antifraud.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 线索处理记录对象 anti_fraud_clue_process
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
public class AntiFraudClueProcess
{
    private static final long serialVersionUID = 1L;

    /** 记录ID */
    private Long id;

    /** 线索ID */
    private Long clueId;

    /** 处理类型（1分配 2处理 3反馈 4关闭） */
    private String processType;

    /** 处理内容 */
    private String processContent;

    /** 处理附件（JSON数组） */
    private String processFiles;

    /** 处理人 */
    private String processBy;

    /** 处理人用户ID */
    private Long processUserId;

    /** 处理结果 */
    private String processResult;

    /** 处理备注 */
    private String processRemark;

    /** 处理状态（0待审核 1已通过 2已驳回） */
    private String processStatus;

    /** 处理材料数量 */
    private Integer materialCount;

    /** 材料审核状态（0待审核 1已通过 2不完整） */
    private String materialStatus;

    /** 审核人 */
    private String auditBy;

    /** 审核时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date auditTime;

    /** 审核意见 */
    private String auditRemark;

    /** 是否有效（0无效 1有效） */
    private String isValid;

    /** 更新人 */
    private String updateBy;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    /** 处理时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date processTime;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setClueId(Long clueId) 
    {
        this.clueId = clueId;
    }

    public Long getClueId() 
    {
        return clueId;
    }

    public void setProcessType(String processType) 
    {
        this.processType = processType;
    }

    public String getProcessType() 
    {
        return processType;
    }

    public void setProcessContent(String processContent) 
    {
        this.processContent = processContent;
    }

    public String getProcessContent() 
    {
        return processContent;
    }

    public void setProcessFiles(String processFiles) 
    {
        this.processFiles = processFiles;
    }

    public String getProcessFiles() 
    {
        return processFiles;
    }

    public void setProcessBy(String processBy) 
    {
        this.processBy = processBy;
    }

    public String getProcessBy() 
    {
        return processBy;
    }

    public void setProcessUserId(Long processUserId) 
    {
        this.processUserId = processUserId;
    }

    public Long getProcessUserId() 
    {
        return processUserId;
    }

    public void setProcessResult(String processResult) 
    {
        this.processResult = processResult;
    }

    public String getProcessResult() 
    {
        return processResult;
    }

    public void setProcessRemark(String processRemark) 
    {
        this.processRemark = processRemark;
    }

    public String getProcessRemark() 
    {
        return processRemark;
    }

    public void setProcessStatus(String processStatus) 
    {
        this.processStatus = processStatus;
    }

    public String getProcessStatus() 
    {
        return processStatus;
    }

    public void setMaterialCount(Integer materialCount) 
    {
        this.materialCount = materialCount;
    }

    public Integer getMaterialCount() 
    {
        return materialCount;
    }

    public void setMaterialStatus(String materialStatus) 
    {
        this.materialStatus = materialStatus;
    }

    public String getMaterialStatus() 
    {
        return materialStatus;
    }

    public void setAuditBy(String auditBy) 
    {
        this.auditBy = auditBy;
    }

    public String getAuditBy() 
    {
        return auditBy;
    }

    public void setAuditTime(Date auditTime) 
    {
        this.auditTime = auditTime;
    }

    public Date getAuditTime() 
    {
        return auditTime;
    }

    public void setAuditRemark(String auditRemark) 
    {
        this.auditRemark = auditRemark;
    }

    public String getAuditRemark() 
    {
        return auditRemark;
    }

    public void setIsValid(String isValid) 
    {
        this.isValid = isValid;
    }

    public String getIsValid() 
    {
        return isValid;
    }

    public void setUpdateBy(String updateBy) 
    {
        this.updateBy = updateBy;
    }

    public String getUpdateBy() 
    {
        return updateBy;
    }

    public void setUpdateTime(Date updateTime) 
    {
        this.updateTime = updateTime;
    }

    public Date getUpdateTime() 
    {
        return updateTime;
    }

    public void setProcessTime(Date processTime) 
    {
        this.processTime = processTime;
    }

    public Date getProcessTime() 
    {
        return processTime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("clueId", getClueId())
            .append("processType", getProcessType())
            .append("processContent", getProcessContent())
            .append("processResult", getProcessResult())
            .append("processRemark", getProcessRemark())
            .append("processStatus", getProcessStatus())
            .append("materialCount", getMaterialCount())
            .append("materialStatus", getMaterialStatus())
            .append("processFiles", getProcessFiles())
            .append("processBy", getProcessBy())
            .append("processUserId", getProcessUserId())
            .append("processTime", getProcessTime())
            .append("auditBy", getAuditBy())
            .append("auditTime", getAuditTime())
            .append("auditRemark", getAuditRemark())
            .append("isValid", getIsValid())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}

