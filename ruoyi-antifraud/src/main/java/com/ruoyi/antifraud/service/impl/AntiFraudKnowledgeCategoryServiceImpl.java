package com.ruoyi.antifraud.service.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.antifraud.mapper.AntiFraudKnowledgeCategoryMapper;
import com.ruoyi.antifraud.domain.AntiFraudKnowledgeCategory;
import com.ruoyi.antifraud.service.IAntiFraudKnowledgeCategoryService;

/**
 * 反诈知识分类Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
@Service
public class AntiFraudKnowledgeCategoryServiceImpl implements IAntiFraudKnowledgeCategoryService 
{
    @Autowired
    private AntiFraudKnowledgeCategoryMapper antiFraudKnowledgeCategoryMapper;

    /**
     * 查询反诈知识分类
     * 
     * @param id 反诈知识分类主键
     * @return 反诈知识分类
     */
    @Override
    public AntiFraudKnowledgeCategory selectAntiFraudKnowledgeCategoryById(Long id)
    {
        return antiFraudKnowledgeCategoryMapper.selectAntiFraudKnowledgeCategoryById(id);
    }

    /**
     * 查询反诈知识分类列表（树形结构）
     * 
     * @param antiFraudKnowledgeCategory 反诈知识分类
     * @return 反诈知识分类
     */
    @Override
    public List<AntiFraudKnowledgeCategory> selectAntiFraudKnowledgeCategoryList(AntiFraudKnowledgeCategory antiFraudKnowledgeCategory)
    {
        List<AntiFraudKnowledgeCategory> categoryList = antiFraudKnowledgeCategoryMapper.selectAntiFraudKnowledgeCategoryList(antiFraudKnowledgeCategory);
        return buildCategoryTree(categoryList);
    }

    /**
     * 构建前端所需要树结构
     * 
     * @param categories 分类列表
     * @return 树结构列表
     */
    @Override
    public List<AntiFraudKnowledgeCategory> buildCategoryTree(List<AntiFraudKnowledgeCategory> categories)
    {
        List<AntiFraudKnowledgeCategory> returnList = new ArrayList<>();
        List<Long> tempList = categories.stream().map(AntiFraudKnowledgeCategory::getId).collect(Collectors.toList());
        for (Iterator<AntiFraudKnowledgeCategory> iterator = categories.iterator(); iterator.hasNext();)
        {
            AntiFraudKnowledgeCategory category = iterator.next();
            // 如果是顶级节点, 遍历该父节点的所有子节点
            if (!tempList.contains(category.getParentId()))
            {
                recursionFn(categories, category);
                returnList.add(category);
            }
        }
        if (returnList.isEmpty())
        {
            returnList = categories;
        }
        return returnList;
    }

    /**
     * 递归列表
     */
    private void recursionFn(List<AntiFraudKnowledgeCategory> list, AntiFraudKnowledgeCategory t)
    {
        // 得到子节点列表
        List<AntiFraudKnowledgeCategory> childList = getChildList(list, t);
        t.setChildren(childList);
        for (AntiFraudKnowledgeCategory tChild : childList)
        {
            if (hasChild(list, tChild))
            {
                recursionFn(list, tChild);
            }
        }
    }

    /**
     * 得到子节点列表
     */
    private List<AntiFraudKnowledgeCategory> getChildList(List<AntiFraudKnowledgeCategory> list, AntiFraudKnowledgeCategory t)
    {
        List<AntiFraudKnowledgeCategory> tlist = new ArrayList<>();
        Iterator<AntiFraudKnowledgeCategory> it = list.iterator();
        while (it.hasNext())
        {
            AntiFraudKnowledgeCategory n = it.next();
            if (StringUtils.isNotNull(n.getParentId()) && n.getParentId().longValue() == t.getId().longValue())
            {
                tlist.add(n);
            }
        }
        return tlist;
    }

    /**
     * 判断是否有子节点
     */
    private boolean hasChild(List<AntiFraudKnowledgeCategory> list, AntiFraudKnowledgeCategory t)
    {
        return getChildList(list, t).size() > 0;
    }

    /**
     * 新增反诈知识分类
     * 
     * @param antiFraudKnowledgeCategory 反诈知识分类
     * @return 结果
     */
    @Override
    public int insertAntiFraudKnowledgeCategory(AntiFraudKnowledgeCategory antiFraudKnowledgeCategory)
    {
        antiFraudKnowledgeCategory.setCreateTime(DateUtils.getNowDate());
        return antiFraudKnowledgeCategoryMapper.insertAntiFraudKnowledgeCategory(antiFraudKnowledgeCategory);
    }

    /**
     * 修改反诈知识分类
     * 
     * @param antiFraudKnowledgeCategory 反诈知识分类
     * @return 结果
     */
    @Override
    public int updateAntiFraudKnowledgeCategory(AntiFraudKnowledgeCategory antiFraudKnowledgeCategory)
    {
        antiFraudKnowledgeCategory.setUpdateTime(DateUtils.getNowDate());
        return antiFraudKnowledgeCategoryMapper.updateAntiFraudKnowledgeCategory(antiFraudKnowledgeCategory);
    }

    /**
     * 批量删除反诈知识分类
     * 
     * @param ids 需要删除的反诈知识分类主键
     * @return 结果
     */
    @Override
    public int deleteAntiFraudKnowledgeCategoryByIds(Long[] ids)
    {
        return antiFraudKnowledgeCategoryMapper.deleteAntiFraudKnowledgeCategoryByIds(ids);
    }

    /**
     * 删除反诈知识分类信息
     * 
     * @param id 反诈知识分类主键
     * @return 结果
     */
    @Override
    public int deleteAntiFraudKnowledgeCategoryById(Long id)
    {
        return antiFraudKnowledgeCategoryMapper.deleteAntiFraudKnowledgeCategoryById(id);
    }

    /**
     * 校验分类编码是否唯一
     * 
     * @param category 分类信息
     * @return 结果
     */
    @Override
    public boolean checkCategoryCodeUnique(AntiFraudKnowledgeCategory category)
    {
        Long categoryId = StringUtils.isNull(category.getId()) ? -1L : category.getId();
        AntiFraudKnowledgeCategory info = antiFraudKnowledgeCategoryMapper.checkCategoryCodeUnique(category.getCategoryCode());
        if (StringUtils.isNotNull(info) && info.getId().longValue() != categoryId.longValue())
        {
            return false;
        }
        return true;
    }
}

