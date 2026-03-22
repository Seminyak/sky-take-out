package com.ruoyi.antifraud.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.antifraud.mapper.AntiFraudClueCategoryMapper;
import com.ruoyi.antifraud.domain.AntiFraudClueCategory;
import com.ruoyi.antifraud.service.IAntiFraudClueCategoryService;

/**
 * 线索分类Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
@Service
public class AntiFraudClueCategoryServiceImpl implements IAntiFraudClueCategoryService 
{
    @Autowired
    private AntiFraudClueCategoryMapper antiFraudClueCategoryMapper;

    /**
     * 查询线索分类
     * 
     * @param id 线索分类主键
     * @return 线索分类
     */
    @Override
    public AntiFraudClueCategory selectAntiFraudClueCategoryById(Long id)
    {
        return antiFraudClueCategoryMapper.selectAntiFraudClueCategoryById(id);
    }

    /**
     * 查询线索分类列表
     * 
     * @param antiFraudClueCategory 线索分类
     * @return 线索分类
     */
    @Override
    public List<AntiFraudClueCategory> selectAntiFraudClueCategoryList(AntiFraudClueCategory antiFraudClueCategory)
    {
        return antiFraudClueCategoryMapper.selectAntiFraudClueCategoryList(antiFraudClueCategory);
    }

    /**
     * 新增线索分类
     * 
     * @param antiFraudClueCategory 线索分类
     * @return 结果
     */
    @Override
    public int insertAntiFraudClueCategory(AntiFraudClueCategory antiFraudClueCategory)
    {
        antiFraudClueCategory.setCreateTime(DateUtils.getNowDate());
        return antiFraudClueCategoryMapper.insertAntiFraudClueCategory(antiFraudClueCategory);
    }

    /**
     * 修改线索分类
     * 
     * @param antiFraudClueCategory 线索分类
     * @return 结果
     */
    @Override
    public int updateAntiFraudClueCategory(AntiFraudClueCategory antiFraudClueCategory)
    {
        antiFraudClueCategory.setUpdateTime(DateUtils.getNowDate());
        return antiFraudClueCategoryMapper.updateAntiFraudClueCategory(antiFraudClueCategory);
    }

    /**
     * 批量删除线索分类
     * 
     * @param ids 需要删除的线索分类主键
     * @return 结果
     */
    @Override
    public int deleteAntiFraudClueCategoryByIds(Long[] ids)
    {
        return antiFraudClueCategoryMapper.deleteAntiFraudClueCategoryByIds(ids);
    }

    /**
     * 删除线索分类信息
     * 
     * @param id 线索分类主键
     * @return 结果
     */
    @Override
    public int deleteAntiFraudClueCategoryById(Long id)
    {
        return antiFraudClueCategoryMapper.deleteAntiFraudClueCategoryById(id);
    }
}

