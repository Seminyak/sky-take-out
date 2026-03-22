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
import com.ruoyi.antifraud.domain.AntiFraudForumBoard;
import com.ruoyi.antifraud.service.IAntiFraudForumBoardService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 论坛板块Controller
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
@RestController
@RequestMapping("/antifraud/forum/board")
public class AntiFraudForumBoardController extends BaseController
{
    @Autowired
    private IAntiFraudForumBoardService antiFraudForumBoardService;

    /**
     * 查询论坛板块列表
     */
    @PreAuthorize("@ss.hasPermi('antifraud:forum:board:list')")
    @GetMapping("/list")
    public TableDataInfo list(AntiFraudForumBoard antiFraudForumBoard)
    {
        startPage();
        List<AntiFraudForumBoard> list = antiFraudForumBoardService.selectAntiFraudForumBoardList(antiFraudForumBoard);
        return getDataTable(list);
    }

    /**
     * 导出论坛板块列表
     */
    @PreAuthorize("@ss.hasPermi('antifraud:forum:board:export')")
    @Log(title = "论坛板块", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AntiFraudForumBoard antiFraudForumBoard)
    {
        List<AntiFraudForumBoard> list = antiFraudForumBoardService.selectAntiFraudForumBoardList(antiFraudForumBoard);
        ExcelUtil<AntiFraudForumBoard> util = new ExcelUtil<AntiFraudForumBoard>(AntiFraudForumBoard.class);
        util.exportExcel(response, list, "论坛板块数据");
    }

    /**
     * 获取论坛板块详细信息
     */
    @PreAuthorize("@ss.hasPermi('antifraud:forum:board:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(antiFraudForumBoardService.selectAntiFraudForumBoardById(id));
    }

    /**
     * 新增论坛板块
     */
    @PreAuthorize("@ss.hasPermi('antifraud:forum:board:add')")
    @Log(title = "论坛板块", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AntiFraudForumBoard antiFraudForumBoard)
    {
        return toAjax(antiFraudForumBoardService.insertAntiFraudForumBoard(antiFraudForumBoard));
    }

    /**
     * 修改论坛板块
     */
    @PreAuthorize("@ss.hasPermi('antifraud:forum:board:edit')")
    @Log(title = "论坛板块", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AntiFraudForumBoard antiFraudForumBoard)
    {
        return toAjax(antiFraudForumBoardService.updateAntiFraudForumBoard(antiFraudForumBoard));
    }

    /**
     * 删除论坛板块
     */
    @PreAuthorize("@ss.hasPermi('antifraud:forum:board:remove')")
    @Log(title = "论坛板块", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(antiFraudForumBoardService.deleteAntiFraudForumBoardByIds(ids));
    }
}
