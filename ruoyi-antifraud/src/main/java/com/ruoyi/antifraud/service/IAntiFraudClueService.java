package com.ruoyi.antifraud.service;

import java.util.List;
import java.util.Map;

import com.ruoyi.antifraud.domain.AntiFraudClue;

/**
 * 线索信息Service接口
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
public interface IAntiFraudClueService 
{
    /**
     * 查询线索信息
     * 
     * @param id 线索信息主键
     * @return 线索信息
     */
    public AntiFraudClue selectAntiFraudClueById(Long id);

    /**
     * 查询线索信息列表
     * 
     * @param antiFraudClue 线索信息
     * @return 线索信息集合
     */
    public List<AntiFraudClue> selectAntiFraudClueList(AntiFraudClue antiFraudClue);

    /**
     * 新增线索信息
     * 
     * @param antiFraudClue 线索信息
     * @return 结果
     */
    public int insertAntiFraudClue(AntiFraudClue antiFraudClue);

    /**
     * 修改线索信息
     * 
     * @param antiFraudClue 线索信息
     * @return 结果
     */
    public int updateAntiFraudClue(AntiFraudClue antiFraudClue);

    /**
     * 批量删除线索信息
     * 
     * @param ids 需要删除的线索信息主键集合
     * @return 结果
     */
    public int deleteAntiFraudClueByIds(Long[] ids);

    /**
     * 删除线索信息信息
     * 
     * @param id 线索信息主键
     * @return 结果
     */
    public int deleteAntiFraudClueById(Long id);

    /**
     * 分配线索
     * 
     * @param id 线索ID
     * @param assignTo 分配给用户ID
     * @param processContent 处理内容
     * @return 结果
     */
    public int assignClue(Long id, Long assignTo, String processContent);

    /**
     * 处理线索
     * 
     * @param id 线索ID
     * @param processResult 处理结果
     * @param processContent 处理内容
     * @return 结果
     */
    public int processClue(Long id, String processResult, String processContent);

    /**
     * 反馈线索
     * 
     * @param id 线索ID
     * @param feedbackContent 反馈内容
     * @param processContent 处理内容
     * @return 结果
     */
    public int feedbackClue(Long id, String feedbackContent, String processContent);

    /**
     * 关闭线索
     * 
     * @param id 线索ID
     * @param processContent 处理内容
     * @return 结果
     */
    public int closeClue(Long id, String processContent);

    /**
     * 统计线索（按状态）
     * 
     * @return 统计结果
     */
    public List<Map<String, Object>> statisticsByStatus();

    /**
     * 统计线索（按分类）
     * 
     * @return 统计结果
     */
    public List<Map<String, Object>> statisticsByCategory();

    /**
     * 审核线索处理记录
     * 
     * @param processId 处理记录ID
     * @param auditStatus 审核状态（1通过 2驳回）
     * @param auditRemark 审核意见
     * @return 结果
     */
    public int auditClueProcess(Long processId, String auditStatus, String auditRemark);
}

