package com.ruoyi.web.controller.portal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.antifraud.domain.AntiFraudKnowledgeCollect;
import com.ruoyi.antifraud.service.IAntiFraudKnowledgeCollectService;
import com.ruoyi.common.utils.SecurityUtils;

import java.util.List;

/**
 * 前台知识收藏Controller
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
@RestController
@RequestMapping("/portal/knowledge/collect")
public class PortalKnowledgeCollectController extends BaseController
{
    @Autowired
    private IAntiFraudKnowledgeCollectService antiFraudKnowledgeCollectService;

    /**
     * 收藏知识
     */
    @PostMapping("/{knowledgeId}")
    public AjaxResult collect(@PathVariable Long knowledgeId)
    {
        AntiFraudKnowledgeCollect collect = new AntiFraudKnowledgeCollect();
        collect.setKnowledgeId(knowledgeId);
        collect.setUserId(SecurityUtils.getUserId());
        return toAjax(antiFraudKnowledgeCollectService.insertAntiFraudKnowledgeCollect(collect));
    }

    /**
     * 取消收藏
     */
    @DeleteMapping("/{knowledgeId}")
    public AjaxResult uncollect(@PathVariable Long knowledgeId)
    {
        Long userId = SecurityUtils.getUserId();
        return toAjax(antiFraudKnowledgeCollectService.deleteByKnowledgeIdAndUserId(knowledgeId, userId));
    }

    /**
     * 检查是否已收藏
     */
    @GetMapping("/check/{knowledgeId}")
    public AjaxResult checkCollected(@PathVariable Long knowledgeId)
    {
        boolean collected = antiFraudKnowledgeCollectService.isCollected(knowledgeId);
        return success(collected);
    }

    /**
     * 获取我的收藏列表
     */
    @GetMapping("/my")
    public TableDataInfo myCollects(AntiFraudKnowledgeCollect collect)
    {
        startPage();
        List<AntiFraudKnowledgeCollect> list = antiFraudKnowledgeCollectService.selectMyCollectList(collect);
        return getDataTable(list);
    }
}

