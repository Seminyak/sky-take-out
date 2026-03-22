package com.ruoyi.antifraud.mapper;

import java.util.List;
import com.ruoyi.antifraud.domain.AntiFraudNotice;
import org.apache.ibatis.annotations.Param;

/**
 * 社区公告Mapper接口
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
public interface AntiFraudNoticeMapper 
{
    /**
     * 查询社区公告
     * 
     * @param id 社区公告主键
     * @return 社区公告
     */
    public AntiFraudNotice selectAntiFraudNoticeById(Long id);

    /**
     * 查询社区公告列表
     * 
     * @param antiFraudNotice 社区公告
     * @return 社区公告集合
     */
    public List<AntiFraudNotice> selectAntiFraudNoticeList(AntiFraudNotice antiFraudNotice);

    /**
     * 查询已发布的公告列表
     * 
     * @param antiFraudNotice 社区公告
     * @return 社区公告集合
     */
    public List<AntiFraudNotice> selectPublishedNoticeList(AntiFraudNotice antiFraudNotice);

    /**
     * 查询最新公告
     * 
     * @param limit 数量
     * @return 社区公告集合
     */
    public List<AntiFraudNotice> selectLatestNotices(@Param("limit") int limit);

    /**
     * 查询置顶公告
     * 
     * @return 社区公告集合
     */
    public List<AntiFraudNotice> selectTopNotices();

    /**
     * 新增社区公告
     * 
     * @param antiFraudNotice 社区公告
     * @return 结果
     */
    public int insertAntiFraudNotice(AntiFraudNotice antiFraudNotice);

    /**
     * 修改社区公告
     * 
     * @param antiFraudNotice 社区公告
     * @return 结果
     */
    public int updateAntiFraudNotice(AntiFraudNotice antiFraudNotice);

    /**
     * 删除社区公告
     * 
     * @param id 社区公告主键
     * @return 结果
     */
    public int deleteAntiFraudNoticeById(Long id);

    /**
     * 批量删除社区公告
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAntiFraudNoticeByIds(Long[] ids);

    /**
     * 发布公告
     * 
     * @param id 公告ID
     * @return 结果
     */
    public int publishNotice(Long id);

    /**
     * 置顶公告
     * 
     * @param id 公告ID
     * @param isTop 是否置顶
     * @return 结果
     */
    public int topNotice(@Param("id") Long id, @Param("isTop") String isTop);
}
