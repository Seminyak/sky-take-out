package com.ruoyi.antifraud.service;

import java.util.List;
import com.ruoyi.antifraud.domain.AntiFraudKnowledgeCategory;

/**
 * 反诈知识分类Service接口
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
public interface IAntiFraudKnowledgeCategoryService 
{
    /**
     * 查询反诈知识分类
     * 
     * @param id 反诈知识分类主键
     * @return 反诈知识分类
     */
    public AntiFraudKnowledgeCategory selectAntiFraudKnowledgeCategoryById(Long id);

    /**
     * 查询反诈知识分类列表（树形结构）
     * 
     * @param antiFraudKnowledgeCategory 反诈知识分类
     * @return 反诈知识分类集合
     */
    public List<AntiFraudKnowledgeCategory> selectAntiFraudKnowledgeCategoryList(AntiFraudKnowledgeCategory antiFraudKnowledgeCategory);

    /**
     * 构建前端所需要树结构
     * 
     * @param categories 分类列表
     * @return 树结构列表
     */
    public List<AntiFraudKnowledgeCategory> buildCategoryTree(List<AntiFraudKnowledgeCategory> categories);

    /**
     * 新增反诈知识分类
     * 
     * @param antiFraudKnowledgeCategory 反诈知识分类
     * @return 结果
     */
    public int insertAntiFraudKnowledgeCategory(AntiFraudKnowledgeCategory antiFraudKnowledgeCategory);

    /**
     * 修改反诈知识分类
     * 
     * @param antiFraudKnowledgeCategory 反诈知识分类
     * @return 结果
     */
    public int updateAntiFraudKnowledgeCategory(AntiFraudKnowledgeCategory antiFraudKnowledgeCategory);

    /**
     * 批量删除反诈知识分类
     * 
     * @param ids 需要删除的反诈知识分类主键集合
     * @return 结果
     */
    public int deleteAntiFraudKnowledgeCategoryByIds(Long[] ids);

    /**
     * 删除反诈知识分类信息
     * 
     * @param id 反诈知识分类主键
     * @return 结果
     */
    public int deleteAntiFraudKnowledgeCategoryById(Long id);

    /**
     * 校验分类编码是否唯一
     * 
     * @param category 分类信息
     * @return 结果
     */
    public boolean checkCategoryCodeUnique(AntiFraudKnowledgeCategory category);
}

