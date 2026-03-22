package com.ruoyi.antifraud.mapper;

import java.util.List;
import com.ruoyi.antifraud.domain.AntiFraudKnowledgeCategory;

/**
 * 反诈知识分类Mapper接口
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
public interface AntiFraudKnowledgeCategoryMapper 
{
    /**
     * 查询反诈知识分类
     * 
     * @param id 反诈知识分类主键
     * @return 反诈知识分类
     */
    public AntiFraudKnowledgeCategory selectAntiFraudKnowledgeCategoryById(Long id);

    /**
     * 查询反诈知识分类列表
     * 
     * @param antiFraudKnowledgeCategory 反诈知识分类
     * @return 反诈知识分类集合
     */
    public List<AntiFraudKnowledgeCategory> selectAntiFraudKnowledgeCategoryList(AntiFraudKnowledgeCategory antiFraudKnowledgeCategory);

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
     * 删除反诈知识分类
     * 
     * @param id 反诈知识分类主键
     * @return 结果
     */
    public int deleteAntiFraudKnowledgeCategoryById(Long id);

    /**
     * 批量删除反诈知识分类
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAntiFraudKnowledgeCategoryByIds(Long[] ids);

    /**
     * 查询是否存在子分类
     * 
     * @param id 分类ID
     * @return 结果
     */
    public int hasChildByCategory(Long id);

    /**
     * 检查分类编码是否唯一
     * 
     * @param categoryCode 分类编码
     * @return 结果
     */
    public AntiFraudKnowledgeCategory checkCategoryCodeUnique(String categoryCode);
}

