package com.ruoyi.web.controller.portal;

import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.antifraud.domain.AntiFraudKnowledgeComment;
import com.ruoyi.antifraud.service.IAntiFraudKnowledgeCommentService;
import com.ruoyi.common.utils.SecurityUtils;

/**
 * 前台知识评论Controller
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
@RestController
@RequestMapping("/portal/knowledge/comment")
public class PortalKnowledgeCommentController extends BaseController
{
    @Autowired
    private IAntiFraudKnowledgeCommentService antiFraudKnowledgeCommentService;

    /**
     * 获取评论树
     */
    @GetMapping("/tree/{knowledgeId}")
    public AjaxResult getCommentTree(@PathVariable Long knowledgeId)
    {
        List<AntiFraudKnowledgeComment> tree = antiFraudKnowledgeCommentService.selectCommentTreeByKnowledgeId(knowledgeId);
        return success(tree);
    }

    /**
     * 发布评论
     */
    @PostMapping
    public AjaxResult publishComment(@RequestBody AntiFraudKnowledgeComment comment)
    {
        comment.setUserId(SecurityUtils.getUserId());
        comment.setNickName(SecurityUtils.getUsername());
        return toAjax(antiFraudKnowledgeCommentService.insertAntiFraudKnowledgeComment(comment));
    }

    /**
     * 点赞评论
     */
    @PutMapping("/like/{id}")
    public AjaxResult likeComment(@PathVariable Long id)
    {
        return toAjax(antiFraudKnowledgeCommentService.likeComment(id));
    }
}

