package com.ruoyi.web.controller.portal;

import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.antifraud.domain.AntiFraudForumBoard;
import com.ruoyi.antifraud.domain.AntiFraudForumPost;
import com.ruoyi.antifraud.domain.AntiFraudForumReply;
import com.ruoyi.antifraud.service.IAntiFraudForumBoardService;
import com.ruoyi.antifraud.service.IAntiFraudForumPostService;
import com.ruoyi.antifraud.service.IAntiFraudForumReplyService;
import com.ruoyi.common.utils.SecurityUtils;

/**
 * 前台论坛Controller
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
@RestController
@RequestMapping("/portal/forum")
public class PortalForumController extends BaseController
{
    @Autowired
    private IAntiFraudForumBoardService boardService;

    @Autowired
    private IAntiFraudForumPostService postService;

    @Autowired
    private IAntiFraudForumReplyService replyService;

    /**
     * 获取板块列表
     */
    @GetMapping("/boards")
    public AjaxResult listBoards()
    {
        AntiFraudForumBoard board = new AntiFraudForumBoard();
        board.setStatus("0"); // 只显示正常状态的板块
        List<AntiFraudForumBoard> list = boardService.selectAntiFraudForumBoardList(board);
        return success(list);
    }

    /**
     * 获取板块详情
     */
    @GetMapping("/boards/{id}")
    public AjaxResult getBoardDetail(@PathVariable Long id)
    {
        return success(boardService.selectAntiFraudForumBoardById(id));
    }

    /**
     * 获取帖子列表
     */
    @GetMapping("/posts")
    public TableDataInfo listPosts(AntiFraudForumPost post)
    {
        startPage();
        post.setStatus("1"); // 只显示已发布的帖子
        List<AntiFraudForumPost> list = postService.selectAntiFraudForumPostList(post);
        return getDataTable(list);
    }

    /**
     * 获取热门帖子
     */
    @GetMapping("/posts/hot")
    public AjaxResult getHotPosts(@RequestParam(defaultValue = "10") int limit)
    {
        List<AntiFraudForumPost> list = postService.selectHotPostList(limit);
        return success(list);
    }

    /**
     * 获取帖子详情
     */
    @GetMapping("/posts/{id}")
    public AjaxResult getPostDetail(@PathVariable Long id)
    {
        AntiFraudForumPost post = postService.selectAntiFraudForumPostById(id);
        if (post != null && "1".equals(post.getStatus()))
        {
            // 增加浏览数
            postService.increaseViewCount(id);
            return success(post);
        }
        return error("帖子不存在或未发布");
    }

    /**
     * 发布帖子
     */
    @PostMapping("/posts")
    public AjaxResult publishPost(@RequestBody AntiFraudForumPost post)
    {
        try {
            post.setUserId(SecurityUtils.getUserId());
            post.setStatus("1"); // 直接发布（如需审核改为0）
            post.setCreateTime(new Date());
            int result = postService.insertAntiFraudForumPost(post);
            if (result > 0) {
                return AjaxResult.success("发布成功");
            }
            return AjaxResult.error("发布失败");
        } catch (Exception e) {
            e.printStackTrace();
            return AjaxResult.error("发布失败：" + e.getMessage());
        }
    }

    /**
     * 点赞帖子
     */
    @PutMapping("/posts/{id}/like")
    public AjaxResult likePost(@PathVariable Long id)
    {
        return toAjax(postService.likePost(id));
    }

    /**
     * 获取我的帖子
     */
    @GetMapping("/posts/my")
    public TableDataInfo myPosts()
    {
        startPage();
        AntiFraudForumPost post = new AntiFraudForumPost();
        post.setUserId(SecurityUtils.getUserId());
        List<AntiFraudForumPost> list = postService.selectAntiFraudForumPostList(post);
        return getDataTable(list);
    }

    /**
     * 获取回复列表
     */
    @GetMapping("/posts/{postId}/replies")
    public AjaxResult listReplies(@PathVariable Long postId)
    {
        List<AntiFraudForumReply> list = replyService.selectReplyListByPostId(postId);
        return success(list);
    }

    /**
     * 发布回复
     */
    @PostMapping("/replies")
    public AjaxResult publishReply(@RequestBody AntiFraudForumReply reply)
    {
        try {
            reply.setUserId(SecurityUtils.getUserId());
            reply.setStatus("1"); // 直接发布
            reply.setCreateTime(new Date());
            int result = replyService.insertAntiFraudForumReply(reply);
            if (result > 0) {
                // 增加帖子的回复数
                postService.increaseReplyCount(reply.getPostId());
                return AjaxResult.success("回复成功");
            }
            return AjaxResult.error("回复失败");
        } catch (Exception e) {
            e.printStackTrace();
            return AjaxResult.error("回复失败：" + e.getMessage());
        }
    }

    /**
     * 点赞回复
     */
    @PutMapping("/replies/{id}/like")
    public AjaxResult likeReply(@PathVariable Long id)
    {
        return toAjax(replyService.likeReply(id));
    }
}

