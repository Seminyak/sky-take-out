package com.ruoyi.antifraud.service;

import java.util.List;
import com.ruoyi.antifraud.domain.AntiFraudClueCategory;

/**
 * 线索分类Service接口
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
public interface IAntiFraudClueCategoryService 
{
    /**
     * 查询线索分类
     * 
     * @param id 线索分类主键
     * @return 线索分类
     */
    public AntiFraudClueCategory selectAntiFraudClueCategoryById(Long id);

    /**
     * 查询线索分类列表
     * 
     * @param antiFraudClueCategory 线索分类
     * @return 线索分类集合
     */
    public List<AntiFraudClueCategory> selectAntiFraudClueCategoryList(AntiFraudClueCategory antiFraudClueCategory);

    /**
     * 新增线索分类
     * 
     * @param antiFraudClueCategory 线索分类
     * @return 结果
     */
    public int insertAntiFraudClueCategory(AntiFraudClueCategory antiFraudClueCategory);

    /**
     * 修改线索分类
     * 
     * @param antiFraudClueCategory 线索分类
     * @return 结果
     */
    public int updateAntiFraudClueCategory(AntiFraudClueCategory antiFraudClueCategory);

    /**
     * 批量删除线索分类
     * 
     * @param ids 需要删除的线索分类主键集合
     * @return 结果
     */
    public int deleteAntiFraudClueCategoryByIds(Long[] ids);

    /**
     * 删除线索分类信息
     * 
     * @param id 线索分类主键
     * @return 结果
     */
    public int deleteAntiFraudClueCategoryById(Long id);
}

