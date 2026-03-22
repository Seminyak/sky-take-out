package com.ruoyi.antifraud.service.impl;

import java.util.Date;
import java.util.List;
import java.util.Map;

import com.ruoyi.antifraud.domain.AntiFraudClueProcess;
import com.ruoyi.antifraud.mapper.AntiFraudClueProcessMapper;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.antifraud.mapper.AntiFraudClueMapper;
import com.ruoyi.antifraud.domain.AntiFraudClue;
import com.ruoyi.antifraud.service.IAntiFraudClueService;

/**
 * 线索信息Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
@Service
public class AntiFraudClueServiceImpl implements IAntiFraudClueService 
{
    @Autowired
    private AntiFraudClueMapper antiFraudClueMapper;

    @Autowired
    private AntiFraudClueProcessMapper antiFraudClueProcessMapper;

    @Override
    public AntiFraudClue selectAntiFraudClueById(Long id)
    {
        return antiFraudClueMapper.selectAntiFraudClueById(id);
    }

    @Override
    public List<AntiFraudClue> selectAntiFraudClueList(AntiFraudClue antiFraudClue)
    {
        return antiFraudClueMapper.selectAntiFraudClueList(antiFraudClue);
    }

    @Override
    @Transactional
    public int insertAntiFraudClue(AntiFraudClue antiFraudClue)
    {
        // 生成线索编号
        String maxClueNo = antiFraudClueMapper.getMaxClueNo();
        String newClueNo = generateClueNo(maxClueNo);
        antiFraudClue.setClueNo(newClueNo);
        antiFraudClue.setSubmitTime(new Date());
        antiFraudClue.setProcessStatus("0"); // 待处理
        antiFraudClue.setCreateTime(DateUtils.getNowDate());
        return antiFraudClueMapper.insertAntiFraudClue(antiFraudClue);
    }

    @Override
    public int updateAntiFraudClue(AntiFraudClue antiFraudClue)
    {
        antiFraudClue.setUpdateTime(DateUtils.getNowDate());
        return antiFraudClueMapper.updateAntiFraudClue(antiFraudClue);
    }

    @Override
    public int deleteAntiFraudClueByIds(Long[] ids)
    {
        return antiFraudClueMapper.deleteAntiFraudClueByIds(ids);
    }

    @Override
    public int deleteAntiFraudClueById(Long id)
    {
        return antiFraudClueMapper.deleteAntiFraudClueById(id);
    }

    @Override
    @Transactional
    public int assignClue(Long id, Long assignTo, String processContent)
    {
        // 更新线索分配信息
        int result = antiFraudClueMapper.assignClue(id, assignTo);
        
        // 记录处理过程（优化后：记录详细的处理人ID、处理结果、处理备注）
        if (result > 0) {
            AntiFraudClueProcess process = new AntiFraudClueProcess();
            process.setClueId(id);
            process.setProcessType("1"); // 分配
            process.setProcessContent(processContent != null ? processContent : "线索已分配");
            process.setProcessResult("已分配给指定处理人"); // 处理结果（独立字段）
            process.setProcessRemark(processContent); // 处理备注（独立字段）
            process.setProcessBy(SecurityUtils.getUsername()); // 处理人姓名
            process.setProcessUserId(SecurityUtils.getUserId()); // 处理人ID（新增）
            process.setProcessTime(new Date());
            antiFraudClueProcessMapper.insertAntiFraudClueProcess(process);
        }
        
        return result;
    }

    @Override
    @Transactional
    public int processClue(Long id, String processResult, String processContent)
    {
        // ⚠️ 注意：处理线索时，处理材料将在前端强制验证
        // 本方法需要配合processClueWithMaterial方法使用
        
        // 更新线索处理信息
        int result = antiFraudClueMapper.processClue(id, processResult);
        
        // 记录处理过程（优化后：记录详细的处理人ID、处理结果、处理备注）
        if (result > 0) {
            AntiFraudClueProcess process = new AntiFraudClueProcess();
            process.setClueId(id);
            process.setProcessType("2"); // 处理
            process.setProcessContent(processContent != null ? processContent : "线索处理");
            process.setProcessResult(processResult); // 处理结果（独立字段）
            process.setProcessRemark(processContent); // 处理备注（独立字段）
            process.setProcessStatus("0"); // 待审核
            process.setMaterialCount(0); // 材料数量（前端上传后会更新）
            process.setMaterialStatus("2"); // 材料不完整（需要补充）
            process.setProcessBy(SecurityUtils.getUsername()); // 处理人姓名
            process.setProcessUserId(SecurityUtils.getUserId()); // 处理人ID（新增）
            process.setProcessTime(new Date());
            process.setIsValid("1"); // 有效
            antiFraudClueProcessMapper.insertAntiFraudClueProcess(process);
            
            // 处理完成后自动反馈给上报人
            antiFraudClueMapper.feedbackClue(id, "您的线索已处理完成：" + processResult);
        }
        
        return result;
    }
    
    /**
     * 处理线索（带材料验证）
     * @param id 线索ID
     * @param processResult 处理结果
     * @param processContent 处理内容
     * @param processFiles 处理材料文件（必填）
     * @return 结果
     */
    @Transactional
    public int processClueWithMaterial(Long id, String processResult, String processContent, String processFiles)
    {
        // ✅ 强制验证：处理材料必须上传
        if (StringUtils.isEmpty(processFiles)) {
            throw new RuntimeException("处理线索必须上传处理材料！");
        }
        
        // 统计材料数量
        int materialCount = processFiles.split(",").length;
        
        // 更新线索处理信息
        int result = antiFraudClueMapper.processClue(id, processResult);
        
        // 记录处理过程
        if (result > 0) {
            AntiFraudClueProcess process = new AntiFraudClueProcess();
            process.setClueId(id);
            process.setProcessType("2"); // 处理
            process.setProcessContent(processContent != null ? processContent : "线索处理");
            process.setProcessResult(processResult); // 处理结果
            process.setProcessRemark(processContent); // 处理备注
            process.setProcessStatus("0"); // 待审核
            process.setProcessFiles(processFiles); // 处理材料（必填）
            process.setMaterialCount(materialCount); // 材料数量
            process.setMaterialStatus("0"); // 待审核
            process.setProcessBy(SecurityUtils.getUsername());
            process.setProcessUserId(SecurityUtils.getUserId());
            process.setProcessTime(new Date());
            process.setIsValid("1"); // 有效
            antiFraudClueProcessMapper.insertAntiFraudClueProcess(process);
            
            // 处理完成后自动反馈给上报人
            antiFraudClueMapper.feedbackClue(id, "您的线索已处理完成：" + processResult);
        }
        
        return result;
    }

    @Override
    @Transactional
    public int feedbackClue(Long id, String feedbackContent, String processContent)
    {
        // 更新线索反馈信息
        int result = antiFraudClueMapper.feedbackClue(id, feedbackContent);
        
        // 记录处理过程（优化后：记录详细的处理人ID、处理结果、处理备注）
        if (result > 0) {
            AntiFraudClueProcess process = new AntiFraudClueProcess();
            process.setClueId(id);
            process.setProcessType("3"); // 反馈
            process.setProcessContent(processContent != null ? processContent : "线索反馈");
            process.setProcessResult(feedbackContent); // 处理结果（反馈内容）
            process.setProcessRemark(processContent); // 处理备注（独立字段）
            process.setProcessBy(SecurityUtils.getUsername()); // 处理人姓名
            process.setProcessUserId(SecurityUtils.getUserId()); // 处理人ID（新增）
            process.setProcessTime(new Date());
            antiFraudClueProcessMapper.insertAntiFraudClueProcess(process);
        }
        
        return result;
    }

    @Override
    @Transactional
    public int closeClue(Long id, String processContent)
    {
        // 更新线索关闭信息
        int result = antiFraudClueMapper.closeClue(id);
        
        // 记录处理过程（优化后：记录详细的处理人ID、处理结果、处理备注）
        if (result > 0) {
            AntiFraudClueProcess process = new AntiFraudClueProcess();
            process.setClueId(id);
            process.setProcessType("4"); // 关闭
            process.setProcessContent(processContent != null ? processContent : "线索已关闭");
            process.setProcessResult("线索已关闭"); // 处理结果（独立字段）
            process.setProcessRemark(processContent); // 处理备注（独立字段）
            process.setProcessBy(SecurityUtils.getUsername()); // 处理人姓名
            process.setProcessUserId(SecurityUtils.getUserId()); // 处理人ID（新增）
            process.setProcessTime(new Date());
            antiFraudClueProcessMapper.insertAntiFraudClueProcess(process);
        }
        
        return result;
    }

    @Override
    public List<Map<String, Object>> statisticsByStatus()
    {
        return antiFraudClueMapper.statisticsByStatus();
    }

    @Override
    public List<Map<String, Object>> statisticsByCategory()
    {
        return antiFraudClueMapper.statisticsByCategory();
    }

    /**
     * 生成线索编号
     * 规则：CLUE + 年月日 + 4位流水号
     * 例如：CLUE202510280001
     */
    private String generateClueNo(String maxClueNo)
    {
        String datePrefix = DateUtils.dateTimeNow("yyyyMMdd");
        String prefix = "CLUE" + datePrefix;
        
        if (maxClueNo == null || !maxClueNo.startsWith(prefix)) {
            return prefix + "0001";
        }
        
        try {
            int sequence = Integer.parseInt(maxClueNo.substring(prefix.length()));
            return prefix + String.format("%04d", sequence + 1);
        } catch (Exception e) {
            return prefix + "0001";
        }
    }

    /**
     * 审核线索处理记录
     */
    @Override
    @Transactional
    public int auditClueProcess(Long processId, String auditStatus, String auditRemark)
    {
        // 1. 查询处理记录
        AntiFraudClueProcess process = antiFraudClueProcessMapper.selectAntiFraudClueProcessById(processId);
        if (process == null) {
            throw new RuntimeException("处理记录不存在");
        }
        
        // 2. 更新审核信息
        process.setProcessStatus(auditStatus); // 1通过 2驳回
        process.setAuditBy(SecurityUtils.getUsername());
        process.setAuditTime(new Date());
        process.setAuditRemark(auditRemark);
        process.setUpdateBy(SecurityUtils.getUsername());
        process.setUpdateTime(new Date());
        
        // 3. 如果审核通过，材料状态也设为通过
        if ("1".equals(auditStatus)) {
            process.setMaterialStatus("1"); // 材料审核通过
        }
        
        int result = antiFraudClueProcessMapper.updateAntiFraudClueProcess(process);
        
        // 4. 根据审核结果更新线索状态
        if (result > 0) {
            AntiFraudClue clue = antiFraudClueMapper.selectAntiFraudClueById(process.getClueId());
            if (clue != null) {
                if ("1".equals(auditStatus)) {
                    // 审核通过 → 线索状态改为"已处理"
                    clue.setProcessStatus("2");
                } else if ("2".equals(auditStatus)) {
                    // 审核驳回 → 线索状态改回"处理中"，允许重新处理
                    clue.setProcessStatus("1");
                }
                antiFraudClueMapper.updateAntiFraudClue(clue);
            }
        }
        
        return result;
    }
}

