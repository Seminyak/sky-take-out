package com.ruoyi.antifraud.mapper;

import java.util.List;
import com.ruoyi.antifraud.domain.AntiFraudClueProcess;

/**
 * 线索处理记录Mapper接口
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
public interface AntiFraudClueProcessMapper 
{
    /**
     * 查询线索处理记录列表
     * 
     * @param antiFraudClueProcess 线索处理记录
     * @return 线索处理记录集合
     */
    public List<AntiFraudClueProcess> selectAntiFraudClueProcessList(AntiFraudClueProcess antiFraudClueProcess);

    /**
     * 新增线索处理记录
     * 
     * @param antiFraudClueProcess 线索处理记录
     * @return 结果
     */
    public int insertAntiFraudClueProcess(AntiFraudClueProcess antiFraudClueProcess);

    /**
     * 根据线索ID查询处理记录
     * 
     * @param clueId 线索ID
     * @return 处理记录列表
     */
    public List<AntiFraudClueProcess> selectProcessListByClueId(Long clueId);

    /**
     * 根据ID查询处理记录
     * 
     * @param id 处理记录ID
     * @return 处理记录
     */
    public AntiFraudClueProcess selectAntiFraudClueProcessById(Long id);

    /**
     * 更新处理记录
     * 
     * @param antiFraudClueProcess 处理记录
     * @return 结果
     */
    public int updateAntiFraudClueProcess(AntiFraudClueProcess antiFraudClueProcess);
}

