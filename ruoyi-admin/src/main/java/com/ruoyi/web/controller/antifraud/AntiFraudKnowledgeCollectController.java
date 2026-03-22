package com.ruoyi.web.controller.antifraud;

import com.ruoyi.antifraud.domain.AntiFraudKnowledgeCollect;
import com.ruoyi.antifraud.service.IAntiFraudKnowledgeCollectService;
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
 * 知识收藏Controller
 * 
 * @author ruoyi
 */
@RestController
@RequestMapping("/antifraud/knowledge/collect")
public class AntiFraudKnowledgeCollectController extends BaseController
{
    @Autowired
    private IAntiFraudKnowledgeCollectService antiFraudKnowledgeCollectService;

    /**
     * 查询知识收藏列表
     */
    @PreAuthorize("@ss.hasPermi('antifraud:collect:list')")
    @GetMapping("/list")
    public TableDataInfo list(AntiFraudKnowledgeCollect antiFraudKnowledgeCollect)
    {
        startPage();
        List<AntiFraudKnowledgeCollect> list = antiFraudKnowledgeCollectService.selectAntiFraudKnowledgeCollectList(antiFraudKnowledgeCollect);
        return getDataTable(list);
    }

    /**
     * 导出知识收藏列表
     */
    @PreAuthorize("@ss.hasPermi('antifraud:collect:export')")
    @Log(title = "知识收藏", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AntiFraudKnowledgeCollect antiFraudKnowledgeCollect)
    {
        List<AntiFraudKnowledgeCollect> list = antiFraudKnowledgeCollectService.selectAntiFraudKnowledgeCollectList(antiFraudKnowledgeCollect);
        ExcelUtil<AntiFraudKnowledgeCollect> util = new ExcelUtil<AntiFraudKnowledgeCollect>(AntiFraudKnowledgeCollect.class);
        util.exportExcel(response, list, "知识收藏数据");
    }

    /**
     * 获取知识收藏详细信息
     */
    @PreAuthorize("@ss.hasPermi('antifraud:collect:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(antiFraudKnowledgeCollectService.selectAntiFraudKnowledgeCollectById(id));
    }

    /**
     * 新增知识收藏
     */
    @PreAuthorize("@ss.hasPermi('antifraud:collect:add')")
    @Log(title = "知识收藏", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AntiFraudKnowledgeCollect antiFraudKnowledgeCollect)
    {
        return toAjax(antiFraudKnowledgeCollectService.insertAntiFraudKnowledgeCollect(antiFraudKnowledgeCollect));
    }

    /**
     * 删除知识收藏
     */
    @PreAuthorize("@ss.hasPermi('antifraud:collect:remove')")
    @Log(title = "知识收藏", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(antiFraudKnowledgeCollectService.deleteAntiFraudKnowledgeCollectByIds(ids));
    }

    /**
     * 收藏知识（前台接口，无需权限）
     */
    @PostMapping("/collect/{knowledgeId}")
    public AjaxResult collectKnowledge(@PathVariable("knowledgeId") Long knowledgeId)
    {
        int result = antiFraudKnowledgeCollectService.collectKnowledge(knowledgeId);
        if (result > 0)
        {
            return AjaxResult.success("收藏成功");
        }
        else
        {
            return AjaxResult.error("您已收藏过该知识");
        }
    }

    /**
     * 取消收藏（前台接口，无需权限）
     */
    @DeleteMapping("/uncollect/{knowledgeId}")
    public AjaxResult uncollectKnowledge(@PathVariable("knowledgeId") Long knowledgeId)
    {
        return toAjax(antiFraudKnowledgeCollectService.uncollectKnowledge(knowledgeId));
    }

    /**
     * 检查是否已收藏（前台接口，无需权限）
     */
    @GetMapping("/isCollected/{knowledgeId}")
    public AjaxResult isCollected(@PathVariable("knowledgeId") Long knowledgeId)
    {
        boolean collected = antiFraudKnowledgeCollectService.isCollected(knowledgeId);
        return AjaxResult.success(collected);
    }

    /**
     * 查询我的收藏列表（前台接口，无需权限）
     */
    @GetMapping("/myList")
    public TableDataInfo myCollectList(AntiFraudKnowledgeCollect antiFraudKnowledgeCollect)
    {
        startPage();
        List<AntiFraudKnowledgeCollect> list = antiFraudKnowledgeCollectService.selectMyCollectList(antiFraudKnowledgeCollect);
        return getDataTable(list);
    }

    /**
     * 统计某知识的收藏数
     */
    @GetMapping("/count/{knowledgeId}")
    public AjaxResult countByKnowledgeId(@PathVariable("knowledgeId") Long knowledgeId)
    {
        int count = antiFraudKnowledgeCollectService.countByKnowledgeId(knowledgeId);
        return AjaxResult.success(count);
    }
}

