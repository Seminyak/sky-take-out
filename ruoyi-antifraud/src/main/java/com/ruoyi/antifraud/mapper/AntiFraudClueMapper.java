package com.ruoyi.antifraud.mapper;

import java.util.List;
import java.util.Map;

import com.ruoyi.antifraud.domain.AntiFraudClue;
import org.apache.ibatis.annotations.Param;

/**
 * 线索信息Mapper接口
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
public interface AntiFraudClueMapper 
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
     * 删除线索信息
     * 
     * @param id 线索信息主键
     * @return 结果
     */
    public int deleteAntiFraudClueById(Long id);

    /**
     * 批量删除线索信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAntiFraudClueByIds(Long[] ids);

    /**
     * 分配线索
     * 
     * @param id 线索ID
     * @param assignTo 分配给用户ID
     * @return 结果
     */
    public int assignClue(@Param("id") Long id, @Param("assignTo") Long assignTo);

    /**
     * 处理线索
     * 
     * @param id 线索ID
     * @param processResult 处理结果
     * @return 结果
     */
    public int processClue(@Param("id") Long id, @Param("processResult") String processResult);

    /**
     * 反馈线索
     * 
     * @param id 线索ID
     * @param feedbackContent 反馈内容
     * @return 结果
     */
    public int feedbackClue(@Param("id") Long id, @Param("feedbackContent") String feedbackContent);

    /**
     * 关闭线索
     * 
     * @param id 线索ID
     * @return 结果
     */
    public int closeClue(Long id);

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
     * 获取最大线索编号
     * 
     * @return 最大编号
     */
    public String getMaxClueNo();
}

