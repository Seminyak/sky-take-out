package com.ruoyi.web.controller.antifraud;

import com.ruoyi.antifraud.domain.AntiFraudKnowledgeComment;
import com.ruoyi.antifraud.service.IAntiFraudKnowledgeCommentService;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 知识评论Controller
 * 
 * @author ruoyi
 */
@RestController
@RequestMapping("/antifraud/knowledge/comment")
public class AntiFraudKnowledgeCommentController extends BaseController
{
    @Autowired
    private IAntiFraudKnowledgeCommentService antiFraudKnowledgeCommentService;

    /**
     * 查询知识评论列表
     */
    @PreAuthorize("@ss.hasPermi('antifraud:comment:list')")
    @GetMapping("/list")
    public TableDataInfo list(AntiFraudKnowledgeComment antiFraudKnowledgeComment)
    {
        startPage();
        List<AntiFraudKnowledgeComment> list = antiFraudKnowledgeCommentService.selectAntiFraudKnowledgeCommentList(antiFraudKnowledgeComment);
        return getDataTable(list);
    }

    /**
     * 导出知识评论列表
     */
    @PreAuthorize("@ss.hasPermi('antifraud:comment:export')")
    @Log(title = "知识评论", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AntiFraudKnowledgeComment antiFraudKnowledgeComment)
    {
        List<AntiFraudKnowledgeComment> list = antiFraudKnowledgeCommentService.selectAntiFraudKnowledgeCommentList(antiFraudKnowledgeComment);
        ExcelUtil<AntiFraudKnowledgeComment> util = new ExcelUtil<AntiFraudKnowledgeComment>(AntiFraudKnowledgeComment.class);
        util.exportExcel(response, list, "知识评论数据");
    }

    /**
     * 获取知识评论详细信息
     */
    @PreAuthorize("@ss.hasPermi('antifraud:comment:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(antiFraudKnowledgeCommentService.selectAntiFraudKnowledgeCommentById(id));
    }

    /**
     * 新增知识评论
     */
    @PreAuthorize("@ss.hasPermi('antifraud:comment:add')")
    @Log(title = "知识评论", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AntiFraudKnowledgeComment antiFraudKnowledgeComment)
    {
        return toAjax(antiFraudKnowledgeCommentService.insertAntiFraudKnowledgeComment(antiFraudKnowledgeComment));
    }

    /**
     * 修改知识评论
     */
    @PreAuthorize("@ss.hasPermi('antifraud:comment:edit')")
    @Log(title = "知识评论", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AntiFraudKnowledgeComment antiFraudKnowledgeComment)
    {
        return toAjax(antiFraudKnowledgeCommentService.updateAntiFraudKnowledgeComment(antiFraudKnowledgeComment));
    }

    /**
     * 删除知识评论
     */
    @PreAuthorize("@ss.hasPermi('antifraud:comment:remove')")
    @Log(title = "知识评论", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(antiFraudKnowledgeCommentService.deleteAntiFraudKnowledgeCommentByIds(ids));
    }

    /**
     * 查询某知识的评论树（前台接口，无需权限）
     */
    @GetMapping("/tree/{knowledgeId}")
    public AjaxResult getCommentTree(@PathVariable("knowledgeId") Long knowledgeId)
    {
        List<AntiFraudKnowledgeComment> tree = antiFraudKnowledgeCommentService.selectCommentTreeByKnowledgeId(knowledgeId);
        return success(tree);
    }

    /**
     * 发表评论（前台接口，无需权限）
     */
    @PostMapping("/publish")
    public AjaxResult publishComment(@RequestBody AntiFraudKnowledgeComment comment)
    {
        return toAjax(antiFraudKnowledgeCommentService.publishComment(comment));
    }

    /**
     * 评论点赞（前台接口，无需权限）
     */
    @PostMapping("/like/{id}")
    public AjaxResult likeComment(@PathVariable("id") Long id)
    {
        return toAjax(antiFraudKnowledgeCommentService.likeComment(id));
    }

    /**
     * 取消点赞（前台接口，无需权限）
     */
    @PostMapping("/unlike/{id}")
    public AjaxResult unlikeComment(@PathVariable("id") Long id)
    {
        return toAjax(antiFraudKnowledgeCommentService.unlikeComment(id));
    }

    /**
     * 审核评论（管理员）
     */
    @PreAuthorize("@ss.hasPermi('antifraud:comment:audit')")
    @Log(title = "评论审核", businessType = BusinessType.UPDATE)
    @PutMapping("/audit/{id}/{status}")
    public AjaxResult auditComment(@PathVariable("id") Long id, @PathVariable("status") String status)
    {
        return toAjax(antiFraudKnowledgeCommentService.auditComment(id, status));
    }

    /**
     * 统计某知识的评论数
     */
    @GetMapping("/count/{knowledgeId}")
    public AjaxResult countByKnowledgeId(@PathVariable("knowledgeId") Long knowledgeId)
    {
        int count = antiFraudKnowledgeCommentService.countByKnowledgeId(knowledgeId);
        return AjaxResult.success(count);
    }
}

