package com.ruoyi.web.controller.antifraud;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.antifraud.domain.AntiFraudKnowledgeCategory;
import com.ruoyi.antifraud.service.IAntiFraudKnowledgeCategoryService;
import com.ruoyi.common.utils.poi.ExcelUtil;

/**
 * 反诈知识分类Controller
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
@RestController
@RequestMapping("/antifraud/knowledge/category")
public class AntiFraudKnowledgeCategoryController extends BaseController
{
    @Autowired
    private IAntiFraudKnowledgeCategoryService antiFraudKnowledgeCategoryService;

    /**
     * 查询反诈知识分类列表（树形结构）
     */
    @PreAuthorize("@ss.hasPermi('antifraud:knowledge:category:list')")
    @GetMapping("/list")
    public AjaxResult list(AntiFraudKnowledgeCategory antiFraudKnowledgeCategory)
    {
        List<AntiFraudKnowledgeCategory> list = antiFraudKnowledgeCategoryService.selectAntiFraudKnowledgeCategoryList(antiFraudKnowledgeCategory);
        return success(list);
    }

    /**
     * 导出反诈知识分类列表
     */
    @PreAuthorize("@ss.hasPermi('antifraud:knowledge:category:export')")
    @Log(title = "反诈知识分类", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AntiFraudKnowledgeCategory antiFraudKnowledgeCategory)
    {
        List<AntiFraudKnowledgeCategory> list = antiFraudKnowledgeCategoryService.selectAntiFraudKnowledgeCategoryList(antiFraudKnowledgeCategory);
        ExcelUtil<AntiFraudKnowledgeCategory> util = new ExcelUtil<AntiFraudKnowledgeCategory>(AntiFraudKnowledgeCategory.class);
        util.exportExcel(response, list, "反诈知识分类数据");
    }

    /**
     * 获取反诈知识分类详细信息
     */
    @PreAuthorize("@ss.hasPermi('antifraud:knowledge:category:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(antiFraudKnowledgeCategoryService.selectAntiFraudKnowledgeCategoryById(id));
    }

    /**
     * 新增反诈知识分类
     */
    @PreAuthorize("@ss.hasPermi('antifraud:knowledge:category:add')")
    @Log(title = "反诈知识分类", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AntiFraudKnowledgeCategory antiFraudKnowledgeCategory)
    {
        if (!antiFraudKnowledgeCategoryService.checkCategoryCodeUnique(antiFraudKnowledgeCategory))
        {
            return error("新增反诈知识分类'" + antiFraudKnowledgeCategory.getCategoryName() + "'失败，分类编码已存在");
        }
        antiFraudKnowledgeCategory.setCreateBy(getUsername());
        return toAjax(antiFraudKnowledgeCategoryService.insertAntiFraudKnowledgeCategory(antiFraudKnowledgeCategory));
    }

    /**
     * 修改反诈知识分类
     */
    @PreAuthorize("@ss.hasPermi('antifraud:knowledge:category:edit')")
    @Log(title = "反诈知识分类", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AntiFraudKnowledgeCategory antiFraudKnowledgeCategory)
    {
        if (!antiFraudKnowledgeCategoryService.checkCategoryCodeUnique(antiFraudKnowledgeCategory))
        {
            return error("修改反诈知识分类'" + antiFraudKnowledgeCategory.getCategoryName() + "'失败，分类编码已存在");
        }
        antiFraudKnowledgeCategory.setUpdateBy(getUsername());
        return toAjax(antiFraudKnowledgeCategoryService.updateAntiFraudKnowledgeCategory(antiFraudKnowledgeCategory));
    }

    /**
     * 删除反诈知识分类
     */
    @PreAuthorize("@ss.hasPermi('antifraud:knowledge:category:remove')")
    @Log(title = "反诈知识分类", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(antiFraudKnowledgeCategoryService.deleteAntiFraudKnowledgeCategoryByIds(ids));
    }
}

