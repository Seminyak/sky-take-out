package com.ruoyi.antifraud.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 线索处理审计日志对象 anti_fraud_clue_audit_log
 * 
 * @author ruoyi
 * @date 2025-10-30
 */
public class AntiFraudClueAuditLog
{
    private static final long serialVersionUID = 1L;

    /** 日志ID */
    private Long id;

    /** 线索ID */
    private Long clueId;

    /** 处理记录ID */
    private Long processId;

    /** 审计类型（CREATE创建 UPDATE更新 DELETE删除 AUDIT审核 MATERIAL材料上传） */
    private String auditType;

    /** 审计动作描述 */
    private String auditAction;

    /** 旧值（JSON格式） */
    private String oldValue;

    /** 新值（JSON格式） */
    private String newValue;

    /** 操作人用户ID */
    private Long auditUserId;

    /** 操作人姓名 */
    private String auditUserName;

    /** 操作IP */
    private String auditIp;

    /** 操作时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date auditTime;

    /** 审计备注 */
    private String auditRemark;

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

    public void setProcessId(Long processId) 
    {
        this.processId = processId;
    }

    public Long getProcessId() 
    {
        return processId;
    }

    public void setAuditType(String auditType) 
    {
        this.auditType = auditType;
    }

    public String getAuditType() 
    {
        return auditType;
    }

    public void setAuditAction(String auditAction) 
    {
        this.auditAction = auditAction;
    }

    public String getAuditAction() 
    {
        return auditAction;
    }

    public void setOldValue(String oldValue) 
    {
        this.oldValue = oldValue;
    }

    public String getOldValue() 
    {
        return oldValue;
    }

    public void setNewValue(String newValue) 
    {
        this.newValue = newValue;
    }

    public String getNewValue() 
    {
        return newValue;
    }

    public void setAuditUserId(Long auditUserId) 
    {
        this.auditUserId = auditUserId;
    }

    public Long getAuditUserId() 
    {
        return auditUserId;
    }

    public void setAuditUserName(String auditUserName) 
    {
        this.auditUserName = auditUserName;
    }

    public String getAuditUserName() 
    {
        return auditUserName;
    }

    public void setAuditIp(String auditIp) 
    {
        this.auditIp = auditIp;
    }

    public String getAuditIp() 
    {
        return auditIp;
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

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("clueId", getClueId())
            .append("processId", getProcessId())
            .append("auditType", getAuditType())
            .append("auditAction", getAuditAction())
            .append("oldValue", getOldValue())
            .append("newValue", getNewValue())
            .append("auditUserId", getAuditUserId())
            .append("auditUserName", getAuditUserName())
            .append("auditIp", getAuditIp())
            .append("auditTime", getAuditTime())
            .append("auditRemark", getAuditRemark())
            .toString();
    }
}

