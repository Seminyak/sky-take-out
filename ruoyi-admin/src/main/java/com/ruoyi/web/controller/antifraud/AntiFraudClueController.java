package com.ruoyi.web.controller.antifraud;

import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.antifraud.domain.AntiFraudClueProcess;
import com.ruoyi.antifraud.mapper.AntiFraudClueProcessMapper;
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
import com.ruoyi.antifraud.domain.AntiFraudClue;
import com.ruoyi.antifraud.service.IAntiFraudClueService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 线索信息Controller
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
@RestController
@RequestMapping("/antifraud/clue")
public class AntiFraudClueController extends BaseController
{
    @Autowired
    private IAntiFraudClueService antiFraudClueService;

    @Autowired
    private AntiFraudClueProcessMapper antiFraudClueProcessMapper;

    /**
     * 查询线索信息列表
     */
    @PreAuthorize("@ss.hasPermi('antifraud:clue:list')")
    @GetMapping("/list")
    public TableDataInfo list(AntiFraudClue antiFraudClue)
    {
        startPage();
        List<AntiFraudClue> list = antiFraudClueService.selectAntiFraudClueList(antiFraudClue);
        return getDataTable(list);
    }

    /**
     * 导出线索信息列表
     */
    @PreAuthorize("@ss.hasPermi('antifraud:clue:export')")
    @Log(title = "线索信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AntiFraudClue antiFraudClue)
    {
        List<AntiFraudClue> list = antiFraudClueService.selectAntiFraudClueList(antiFraudClue);
        ExcelUtil<AntiFraudClue> util = new ExcelUtil<AntiFraudClue>(AntiFraudClue.class);
        util.exportExcel(response, list, "线索信息数据");
    }

    /**
     * 获取线索信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('antifraud:clue:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(antiFraudClueService.selectAntiFraudClueById(id));
    }

    /**
     * 获取线索处理记录
     */
    @PreAuthorize("@ss.hasPermi('antifraud:clue:query')")
    @GetMapping(value = "/process/{id}")
    public AjaxResult getProcessList(@PathVariable("id") Long id)
    {
        List<AntiFraudClueProcess> processList = antiFraudClueProcessMapper.selectProcessListByClueId(id);
        return success(processList);
    }

    /**
     * 新增线索信息
     */
    @PreAuthorize("@ss.hasPermi('antifraud:clue:add')")
    @Log(title = "线索信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AntiFraudClue antiFraudClue)
    {
        return toAjax(antiFraudClueService.insertAntiFraudClue(antiFraudClue));
    }
    /**
     * 修改线索信息
     */
    @PreAuthorize("@ss.hasPermi('antifraud:clue:edit')")
    @Log(title = "线索信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AntiFraudClue antiFraudClue)
    {
        return toAjax(antiFraudClueService.updateAntiFraudClue(antiFraudClue));
    }

    /**
     * 删除线索信息
     */
    @PreAuthorize("@ss.hasPermi('antifraud:clue:remove')")
    @Log(title = "线索信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(antiFraudClueService.deleteAntiFraudClueByIds(ids));
    }

    /**
     * 分配线索
     */
    @PreAuthorize("@ss.hasPermi('antifraud:clue:assign')")
    @Log(title = "分配线索", businessType = BusinessType.UPDATE)
    @PutMapping("/assign/{id}/{assignTo}")
    public AjaxResult assign(@PathVariable Long id, @PathVariable Long assignTo, @RequestBody Map<String, String> params)
    {
        String processContent = params.get("processContent");
        return toAjax(antiFraudClueService.assignClue(id, assignTo, processContent));
    }

    /**
     * 处理线索
     */
    @PreAuthorize("@ss.hasPermi('antifraud:clue:process')")
    @Log(title = "处理线索", businessType = BusinessType.UPDATE)
    @PutMapping("/process/{id}")
    public AjaxResult process(@PathVariable Long id, @RequestBody Map<String, String> params)
    {
        String processResult = params.get("processResult");
        String processContent = params.get("processContent");
        return toAjax(antiFraudClueService.processClue(id, processResult, processContent));
    }

    /**
     * 反馈线索（已移除，反馈功能应由系统自动完成，不需要管理员手动反馈）
     * 管理员处理完线索后，系统自动通知上报人
     */
    // @PreAuthorize("@ss.hasPermi('antifraud:clue:feedback')")
    // @Log(title = "反馈线索", businessType = BusinessType.UPDATE)
    // @PutMapping("/feedback/{id}")
    // public AjaxResult feedback(@PathVariable Long id, @RequestBody Map<String, String> params)
    // {
    //     String feedbackContent = params.get("feedbackContent");
    //     String processContent = params.get("processContent");
    //     return toAjax(antiFraudClueService.feedbackClue(id, feedbackContent, processContent));
    // }

    /**
     * 关闭线索
     */
    @PreAuthorize("@ss.hasPermi('antifraud:clue:close')")
    @Log(title = "关闭线索", businessType = BusinessType.UPDATE)
    @PutMapping("/close/{id}")
    public AjaxResult close(@PathVariable Long id, @RequestBody Map<String, String> params)
    {
        String processContent = params.get("processContent");
        return toAjax(antiFraudClueService.closeClue(id, processContent));
    }

    /**
     * 统计线索（按状态）
     */
    @PreAuthorize("@ss.hasPermi('antifraud:clue:query')")
    @GetMapping("/statistics/status")
    public AjaxResult statisticsByStatus()
    {
        return success(antiFraudClueService.statisticsByStatus());
    }

    /**
     * 统计线索（按分类）
     */
    @PreAuthorize("@ss.hasPermi('antifraud:clue:query')")
    @GetMapping("/statistics/category")
    public AjaxResult statisticsByCategory()
    {
        return success(antiFraudClueService.statisticsByCategory());
    }

    /**
     * 审核线索处理记录
     * 权限：线索管理员、社区管理员、超级系统管理员
     */
    @PreAuthorize("@ss.hasAnyRoles('clue_admin,community_admin,admin')")
    @Log(title = "审核线索处理", businessType = BusinessType.UPDATE)
    @PutMapping("/audit/{processId}")
    public AjaxResult auditProcess(@PathVariable Long processId, @RequestBody Map<String, String> params)
    {
        String auditStatus = params.get("auditStatus"); // 1通过 2驳回
        String auditRemark = params.get("auditRemark");
        return toAjax(antiFraudClueService.auditClueProcess(processId, auditStatus, auditRemark));
    }
}

