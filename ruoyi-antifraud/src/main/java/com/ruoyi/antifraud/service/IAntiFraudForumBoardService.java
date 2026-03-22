package com.ruoyi.antifraud.service;

import java.util.List;
import com.ruoyi.antifraud.domain.AntiFraudForumBoard;

/**
 * 论坛板块Service接口
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
public interface IAntiFraudForumBoardService 
{
    /**
     * 查询论坛板块
     * 
     * @param id 论坛板块主键
     * @return 论坛板块
     */
    public AntiFraudForumBoard selectAntiFraudForumBoardById(Long id);

    /**
     * 查询论坛板块列表
     * 
     * @param antiFraudForumBoard 论坛板块
     * @return 论坛板块集合
     */
    public List<AntiFraudForumBoard> selectAntiFraudForumBoardList(AntiFraudForumBoard antiFraudForumBoard);

    /**
     * 新增论坛板块
     * 
     * @param antiFraudForumBoard 论坛板块
     * @return 结果
     */
    public int insertAntiFraudForumBoard(AntiFraudForumBoard antiFraudForumBoard);

    /**
     * 修改论坛板块
     * 
     * @param antiFraudForumBoard 论坛板块
     * @return 结果
     */
    public int updateAntiFraudForumBoard(AntiFraudForumBoard antiFraudForumBoard);

    /**
     * 批量删除论坛板块
     * 
     * @param ids 需要删除的论坛板块主键集合
     * @return 结果
     */
    public int deleteAntiFraudForumBoardByIds(Long[] ids);

    /**
     * 删除论坛板块信息
     * 
     * @param id 论坛板块主键
     * @return 结果
     */
    public int deleteAntiFraudForumBoardById(Long id);
}
