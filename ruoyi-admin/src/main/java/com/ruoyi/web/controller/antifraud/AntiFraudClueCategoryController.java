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
import com.ruoyi.antifraud.domain.AntiFraudClueCategory;
import com.ruoyi.antifraud.service.IAntiFraudClueCategoryService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 线索分类Controller
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
@RestController
@RequestMapping("/antifraud/clue/category")
public class AntiFraudClueCategoryController extends BaseController
{
    @Autowired
    private IAntiFraudClueCategoryService antiFraudClueCategoryService;

    /**
     * 查询线索分类列表
     */
    @PreAuthorize("@ss.hasPermi('antifraud:clue:category:list')")
    @GetMapping("/list")
    public TableDataInfo list(AntiFraudClueCategory antiFraudClueCategory)
    {
        startPage();
        List<AntiFraudClueCategory> list = antiFraudClueCategoryService.selectAntiFraudClueCategoryList(antiFraudClueCategory);
        return getDataTable(list);
    }

    /**
     * 导出线索分类列表
     */
    @PreAuthorize("@ss.hasPermi('antifraud:clue:category:export')")
    @Log(title = "线索分类", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AntiFraudClueCategory antiFraudClueCategory)
    {
        List<AntiFraudClueCategory> list = antiFraudClueCategoryService.selectAntiFraudClueCategoryList(antiFraudClueCategory);
        ExcelUtil<AntiFraudClueCategory> util = new ExcelUtil<AntiFraudClueCategory>(AntiFraudClueCategory.class);
        util.exportExcel(response, list, "线索分类数据");
    }

    /**
     * 获取线索分类详细信息
     */
    @PreAuthorize("@ss.hasPermi('antifraud:clue:category:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(antiFraudClueCategoryService.selectAntiFraudClueCategoryById(id));
    }

    /**
     * 新增线索分类
     */
    @PreAuthorize("@ss.hasPermi('antifraud:clue:category:add')")
    @Log(title = "线索分类", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AntiFraudClueCategory antiFraudClueCategory)
    {
        return toAjax(antiFraudClueCategoryService.insertAntiFraudClueCategory(antiFraudClueCategory));
    }

    /**
     * 修改线索分类
     */
    @PreAuthorize("@ss.hasPermi('antifraud:clue:category:edit')")
    @Log(title = "线索分类", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AntiFraudClueCategory antiFraudClueCategory)
    {
        return toAjax(antiFraudClueCategoryService.updateAntiFraudClueCategory(antiFraudClueCategory));
    }

    /**
     * 删除线索分类
     */
    @PreAuthorize("@ss.hasPermi('antifraud:clue:category:remove')")
    @Log(title = "线索分类", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(antiFraudClueCategoryService.deleteAntiFraudClueCategoryByIds(ids));
    }
}

