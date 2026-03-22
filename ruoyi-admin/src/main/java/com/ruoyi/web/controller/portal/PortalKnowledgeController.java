package com.ruoyi.web.controller.portal;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.antifraud.domain.AntiFraudKnowledge;
import com.ruoyi.antifraud.service.IAntiFraudKnowledgeService;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 前台知识浏览Controller
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
@RestController
@RequestMapping("/portal/knowledge")
public class PortalKnowledgeController extends BaseController
{
    @Autowired
    private IAntiFraudKnowledgeService antiFraudKnowledgeService;

    /**
     * 查询已发布的知识列表（前台展示）
     */
    @GetMapping("/list")
    public TableDataInfo list(AntiFraudKnowledge antiFraudKnowledge)
    {
        startPage();
        List<AntiFraudKnowledge> list = antiFraudKnowledgeService.selectPublishedKnowledgeList(antiFraudKnowledge);
        return getDataTable(list);
    }

    /**
     * 获取知识详细信息（前台展示）
     */
    @GetMapping("/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        AntiFraudKnowledge knowledge = antiFraudKnowledgeService.selectAntiFraudKnowledgeById(id);
        if (knowledge != null && "2".equals(knowledge.getPublishStatus()))
        {
            // 增加浏览次数
            antiFraudKnowledgeService.increaseViewCount(id);
            return success(knowledge);
        }
        return error("知识不存在或未发布");
    }

    /**
     * 获取推荐知识列表
     */
    @GetMapping("/recommend")
    public AjaxResult getRecommendList(@RequestParam(defaultValue = "10") int limit)
    {
        List<AntiFraudKnowledge> list = antiFraudKnowledgeService.selectRecommendKnowledgeList(limit);
        return success(list);
    }

    /**
     * 搜索知识
     */
    @GetMapping("/search")
    public TableDataInfo search(@RequestParam String keyword,
                                  @RequestParam(required = false) Long categoryId,
                                  @RequestParam(required = false) String contentType)
    {
        startPage();
        AntiFraudKnowledge antiFraudKnowledge = new AntiFraudKnowledge();
        antiFraudKnowledge.setTitle(keyword);
        antiFraudKnowledge.setCategoryId(categoryId);
        antiFraudKnowledge.setContentType(contentType);
        List<AntiFraudKnowledge> list = antiFraudKnowledgeService.selectPublishedKnowledgeList(antiFraudKnowledge);
        return getDataTable(list);
    }
}

