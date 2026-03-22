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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.antifraud.domain.AntiFraudKnowledge;
import com.ruoyi.antifraud.service.IAntiFraudKnowledgeService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 反诈知识Controller
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
@RestController
@RequestMapping("/antifraud/knowledge")
public class AntiFraudKnowledgeController extends BaseController
{
    @Autowired
    private IAntiFraudKnowledgeService antiFraudKnowledgeService;

    /**
     * 查询反诈知识列表
     */
    @PreAuthorize("@ss.hasPermi('antifraud:knowledge:list')")
    @GetMapping("/list")
    public TableDataInfo list(AntiFraudKnowledge antiFraudKnowledge)
    {
        startPage();
        List<AntiFraudKnowledge> list = antiFraudKnowledgeService.selectAntiFraudKnowledgeList(antiFraudKnowledge);
        return getDataTable(list);
    }

    /**
     * 导出反诈知识列表
     */
    @PreAuthorize("@ss.hasPermi('antifraud:knowledge:export')")
    @Log(title = "反诈知识", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AntiFraudKnowledge antiFraudKnowledge)
    {
        List<AntiFraudKnowledge> list = antiFraudKnowledgeService.selectAntiFraudKnowledgeList(antiFraudKnowledge);
        ExcelUtil<AntiFraudKnowledge> util = new ExcelUtil<AntiFraudKnowledge>(AntiFraudKnowledge.class);
        util.exportExcel(response, list, "反诈知识数据");
    }

    /**
     * 获取反诈知识详细信息
     */
    @PreAuthorize("@ss.hasPermi('antifraud:knowledge:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(antiFraudKnowledgeService.selectAntiFraudKnowledgeById(id));
    }

    /**
     * 新增反诈知识
     */
    @PreAuthorize("@ss.hasPermi('antifraud:knowledge:add')")
    @Log(title = "反诈知识", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AntiFraudKnowledge antiFraudKnowledge)
    {
        antiFraudKnowledge.setCreateBy(getUsername());
        return toAjax(antiFraudKnowledgeService.insertAntiFraudKnowledge(antiFraudKnowledge));
    }

    /**
     * 修改反诈知识
     */
    @PreAuthorize("@ss.hasPermi('antifraud:knowledge:edit')")
    @Log(title = "反诈知识", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AntiFraudKnowledge antiFraudKnowledge)
    {
        antiFraudKnowledge.setUpdateBy(getUsername());
        return toAjax(antiFraudKnowledgeService.updateAntiFraudKnowledge(antiFraudKnowledge));
    }

    /**
     * 删除反诈知识
     */
    @PreAuthorize("@ss.hasPermi('antifraud:knowledge:remove')")
    @Log(title = "反诈知识", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(antiFraudKnowledgeService.deleteAntiFraudKnowledgeByIds(ids));
    }

    /**
     * 审核通过
     */
    @PreAuthorize("@ss.hasPermi('antifraud:knowledge:audit')")
    @Log(title = "反诈知识审核", businessType = BusinessType.UPDATE)
    @PutMapping("/audit/pass/{id}")
    public AjaxResult auditPass(@PathVariable Long id, @RequestParam(required = false) String auditRemark)
    {
        return toAjax(antiFraudKnowledgeService.auditKnowledgePass(id, getUsername(), auditRemark));
    }

    /**
     * 审核拒绝
     */
    @PreAuthorize("@ss.hasPermi('antifraud:knowledge:audit')")
    @Log(title = "反诈知识审核", businessType = BusinessType.UPDATE)
    @PutMapping("/audit/reject/{id}")
    public AjaxResult auditReject(@PathVariable Long id, @RequestParam String auditRemark)
    {
        return toAjax(antiFraudKnowledgeService.auditKnowledgeReject(id, getUsername(), auditRemark));
    }

    /**
     * 提交审核
     */
    @PreAuthorize("@ss.hasPermi('antifraud:knowledge:publish')")
    @Log(title = "反诈知识发布", businessType = BusinessType.UPDATE)
    @PutMapping("/publish/{id}")
    public AjaxResult publish(@PathVariable Long id)
    {
        return toAjax(antiFraudKnowledgeService.publishKnowledge(id));
    }

    /**
     * 下架知识
     */
    @PreAuthorize("@ss.hasPermi('antifraud:knowledge:offline')")
    @Log(title = "反诈知识下架", businessType = BusinessType.UPDATE)
    @PutMapping("/offline/{id}")
    public AjaxResult offline(@PathVariable Long id)
    {
        return toAjax(antiFraudKnowledgeService.offlineKnowledge(id));
    }

    /**
     * 置顶/取消置顶
     */
    @PreAuthorize("@ss.hasPermi('antifraud:knowledge:top')")
    @Log(title = "反诈知识置顶", businessType = BusinessType.UPDATE)
    @PutMapping("/top/{id}/{isTop}")
    public AjaxResult toggleTop(@PathVariable Long id, @PathVariable String isTop)
    {
        return toAjax(antiFraudKnowledgeService.toggleTop(id, isTop));
    }

    /**
     * 推荐/取消推荐
     */
    @PreAuthorize("@ss.hasPermi('antifraud:knowledge:recommend')")
    @Log(title = "反诈知识推荐", businessType = BusinessType.UPDATE)
    @PutMapping("/recommend/{id}/{isRecommend}")
    public AjaxResult toggleRecommend(@PathVariable Long id, @PathVariable String isRecommend)
    {
        return toAjax(antiFraudKnowledgeService.toggleRecommend(id, isRecommend));
    }
}

