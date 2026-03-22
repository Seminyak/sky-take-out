package com.ruoyi.web.controller.portal;

import com.ruoyi.antifraud.domain.AntiFraudClue;
import com.ruoyi.antifraud.domain.AntiFraudClueCategory;
import com.ruoyi.antifraud.domain.AntiFraudClueProcess;
import com.ruoyi.antifraud.mapper.AntiFraudClueProcessMapper;
import com.ruoyi.antifraud.service.IAntiFraudClueCategoryService;
import com.ruoyi.antifraud.service.IAntiFraudClueService;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 前台线索Controller
 * 
 * @author ruoyi
 */
@RestController
@RequestMapping("/portal/clue")
public class PortalClueController extends BaseController
{
    @Autowired
    private IAntiFraudClueService antiFraudClueService;

    @Autowired
    private IAntiFraudClueCategoryService clueCategoryService;

    @Autowired
    private AntiFraudClueProcessMapper antiFraudClueProcessMapper;

    /**
     * 获取线索分类列表（前台接口，无需权限）
     */
    @GetMapping("/categories")
    public AjaxResult listCategories()
    {
        AntiFraudClueCategory category = new AntiFraudClueCategory();
        List<AntiFraudClueCategory> list = clueCategoryService.selectAntiFraudClueCategoryList(category);
        return success(list);
    }

    /**
     * 上报线索（前台接口，无需权限）
     */
    @Log(title = "线索上报", businessType = BusinessType.INSERT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody AntiFraudClue antiFraudClue)
    {
        // 设置提交用户信息
        Long userId = SecurityUtils.getUserId();
        String username = SecurityUtils.getUsername();
        
        antiFraudClue.setSubmitUserId(userId);
        antiFraudClue.setSubmitUserName(username);
        
        // 如果是匿名，清空用户信息显示
        if ("1".equals(antiFraudClue.getIsAnonymous())) {
            antiFraudClue.setSubmitUserName("匿名用户");
        }
        
        int result = antiFraudClueService.insertAntiFraudClue(antiFraudClue);
        if (result > 0) {
            return AjaxResult.success("线索上报成功，感谢您的贡献！我们会尽快处理");
        }
        return AjaxResult.error("线索上报失败，请稍后重试");
    }

    /**
     * 查询我的线索列表（前台接口，无需权限）
     */
    @GetMapping("/myList")
    public TableDataInfo myList(AntiFraudClue antiFraudClue)
    {
        startPage();
        Long userId = SecurityUtils.getUserId();
        antiFraudClue.setSubmitUserId(userId);
        List<AntiFraudClue> list = antiFraudClueService.selectAntiFraudClueList(antiFraudClue);
        return getDataTable(list);
    }

    /**
     * 获取我的线索详情（前台接口，无需权限）
     */
    @GetMapping(value = "/detail/{id}")
    public AjaxResult getDetail(@PathVariable("id") Long id)
    {
        AntiFraudClue clue = antiFraudClueService.selectAntiFraudClueById(id);
        
        // 验证是否是自己的线索
        Long userId = SecurityUtils.getUserId();
        if (clue != null && clue.getSubmitUserId().equals(userId)) {
            return success(clue);
        }
        
        return error("无权查看此线索");
    }

    /**
     * 查询我的线索处理记录（前台接口，无需权限）
     */
    @GetMapping(value = "/process/{id}")
    public AjaxResult getProcessList(@PathVariable("id") Long id)
    {
        AntiFraudClue clue = antiFraudClueService.selectAntiFraudClueById(id);
        
        // 验证是否是自己的线索
        Long userId = SecurityUtils.getUserId();
        if (clue != null && clue.getSubmitUserId().equals(userId)) {
            List<AntiFraudClueProcess> processList = antiFraudClueProcessMapper.selectProcessListByClueId(id);
            return success(processList);
        }
        
        return error("无权查看此线索处理记录");
    }
}

