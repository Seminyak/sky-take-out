package com.ruoyi.web.controller.antifraud;

import java.util.List;
import java.util.Map;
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
import com.ruoyi.antifraud.domain.AntiFraudForumPost;
import com.ruoyi.antifraud.service.IAntiFraudForumPostService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 论坛帖子Controller
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
@RestController
@RequestMapping("/antifraud/forum/post")
public class AntiFraudForumPostController extends BaseController
{
    @Autowired
    private IAntiFraudForumPostService antiFraudForumPostService;

    /**
     * 查询论坛帖子列表
     */
    @PreAuthorize("@ss.hasPermi('antifraud:forum:post:list')")
    @GetMapping("/list")
    public TableDataInfo list(AntiFraudForumPost antiFraudForumPost)
    {
        startPage();
        List<AntiFraudForumPost> list = antiFraudForumPostService.selectAntiFraudForumPostList(antiFraudForumPost);
        return getDataTable(list);
    }

    /**
     * 导出论坛帖子列表
     */
    @PreAuthorize("@ss.hasPermi('antifraud:forum:post:export')")
    @Log(title = "论坛帖子", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AntiFraudForumPost antiFraudForumPost)
    {
        List<AntiFraudForumPost> list = antiFraudForumPostService.selectAntiFraudForumPostList(antiFraudForumPost);
        ExcelUtil<AntiFraudForumPost> util = new ExcelUtil<AntiFraudForumPost>(AntiFraudForumPost.class);
        util.exportExcel(response, list, "论坛帖子数据");
    }

    /**
     * 获取论坛帖子详细信息
     */
    @PreAuthorize("@ss.hasPermi('antifraud:forum:post:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(antiFraudForumPostService.selectAntiFraudForumPostById(id));
    }

    /**
     * 新增论坛帖子
     */
    @PreAuthorize("@ss.hasPermi('antifraud:forum:post:add')")
    @Log(title = "论坛帖子", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AntiFraudForumPost antiFraudForumPost)
    {
        return toAjax(antiFraudForumPostService.insertAntiFraudForumPost(antiFraudForumPost));
    }

    /**
     * 修改论坛帖子
     */
    @PreAuthorize("@ss.hasPermi('antifraud:forum:post:edit')")
    @Log(title = "论坛帖子", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AntiFraudForumPost antiFraudForumPost)
    {
        return toAjax(antiFraudForumPostService.updateAntiFraudForumPost(antiFraudForumPost));
    }

    /**
     * 删除论坛帖子
     */
    @PreAuthorize("@ss.hasPermi('antifraud:forum:post:remove')")
    @Log(title = "论坛帖子", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(antiFraudForumPostService.deleteAntiFraudForumPostByIds(ids));
    }

    /**
     * 审核帖子
     */
    @PreAuthorize("@ss.hasPermi('antifraud:forum:post:audit')")
    @Log(title = "审核帖子", businessType = BusinessType.UPDATE)
    @PutMapping("/audit/{id}")
    public AjaxResult audit(@PathVariable Long id, @RequestBody Map<String, String> params)
    {
        String status = params.get("status");
        return toAjax(antiFraudForumPostService.auditPost(id, status));
    }

    /**
     * 置顶帖子
     */
    @PreAuthorize("@ss.hasPermi('antifraud:forum:post:top')")
    @Log(title = "置顶帖子", businessType = BusinessType.UPDATE)
    @PutMapping("/top/{id}")
    public AjaxResult top(@PathVariable Long id, @RequestBody Map<String, String> params)
    {
        String isTop = params.get("isTop");
        return toAjax(antiFraudForumPostService.topPost(id, isTop));
    }

    /**
     * 设置精华
     */
    @PreAuthorize("@ss.hasPermi('antifraud:forum:post:essence')")
    @Log(title = "设置精华", businessType = BusinessType.UPDATE)
    @PutMapping("/essence/{id}")
    public AjaxResult essence(@PathVariable Long id, @RequestBody Map<String, String> params)
    {
        String isEssence = params.get("isEssence");
        return toAjax(antiFraudForumPostService.essencePost(id, isEssence));
    }
}
