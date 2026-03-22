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
import com.ruoyi.antifraud.domain.AntiFraudNotice;
import com.ruoyi.antifraud.service.IAntiFraudNoticeService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 社区公告Controller
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
@RestController
@RequestMapping("/antifraud/notice")
public class AntiFraudNoticeController extends BaseController
{
    @Autowired
    private IAntiFraudNoticeService antiFraudNoticeService;

    /**
     * 查询社区公告列表
     */
    @PreAuthorize("@ss.hasPermi('antifraud:notice:list')")
    @GetMapping("/list")
    public TableDataInfo list(AntiFraudNotice antiFraudNotice)
    {
        startPage();
        List<AntiFraudNotice> list = antiFraudNoticeService.selectAntiFraudNoticeList(antiFraudNotice);
        return getDataTable(list);
    }

    /**
     * 导出社区公告列表
     */
    @PreAuthorize("@ss.hasPermi('antifraud:notice:export')")
    @Log(title = "社区公告", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AntiFraudNotice antiFraudNotice)
    {
        List<AntiFraudNotice> list = antiFraudNoticeService.selectAntiFraudNoticeList(antiFraudNotice);
        ExcelUtil<AntiFraudNotice> util = new ExcelUtil<AntiFraudNotice>(AntiFraudNotice.class);
        util.exportExcel(response, list, "社区公告数据");
    }

    /**
     * 获取社区公告详细信息
     */
    @PreAuthorize("@ss.hasPermi('antifraud:notice:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(antiFraudNoticeService.selectAntiFraudNoticeById(id));
    }

    /**
     * 新增社区公告
     */
    @PreAuthorize("@ss.hasPermi('antifraud:notice:add')")
    @Log(title = "社区公告", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AntiFraudNotice antiFraudNotice)
    {
        return toAjax(antiFraudNoticeService.insertAntiFraudNotice(antiFraudNotice));
    }

    /**
     * 修改社区公告
     */
    @PreAuthorize("@ss.hasPermi('antifraud:notice:edit')")
    @Log(title = "社区公告", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AntiFraudNotice antiFraudNotice)
    {
        return toAjax(antiFraudNoticeService.updateAntiFraudNotice(antiFraudNotice));
    }

    /**
     * 删除社区公告
     */
    @PreAuthorize("@ss.hasPermi('antifraud:notice:remove')")
    @Log(title = "社区公告", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(antiFraudNoticeService.deleteAntiFraudNoticeByIds(ids));
    }

    /**
     * 发布公告
     */
    @PreAuthorize("@ss.hasPermi('antifraud:notice:publish')")
    @Log(title = "发布公告", businessType = BusinessType.UPDATE)
    @PutMapping("/publish/{id}")
    public AjaxResult publish(@PathVariable Long id)
    {
        return toAjax(antiFraudNoticeService.publishNotice(id));
    }

    /**
     * 置顶公告
     */
    @PreAuthorize("@ss.hasPermi('antifraud:notice:top')")
    @Log(title = "置顶公告", businessType = BusinessType.UPDATE)
    @PutMapping("/top/{id}")
    public AjaxResult top(@PathVariable Long id, @RequestBody Map<String, String> params)
    {
        String isTop = params.get("isTop");
        return toAjax(antiFraudNoticeService.topNotice(id, isTop));
    }
}
