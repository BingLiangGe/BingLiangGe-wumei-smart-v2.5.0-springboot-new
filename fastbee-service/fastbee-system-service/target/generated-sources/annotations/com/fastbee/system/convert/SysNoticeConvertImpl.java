package com.fastbee.system.convert;

import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fastbee.system.domain.SysNotice;
import com.fastbee.system.domain.vo.SysNoticeVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T15:36:28+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class SysNoticeConvertImpl implements SysNoticeConvert {

    @Override
    public SysNoticeVO convertSysNoticeVO(SysNotice sysNotice) {
        if ( sysNotice == null ) {
            return null;
        }

        SysNoticeVO sysNoticeVO = new SysNoticeVO();

        sysNoticeVO.setNoticeId( sysNotice.getNoticeId() );
        sysNoticeVO.setNoticeTitle( sysNotice.getNoticeTitle() );
        sysNoticeVO.setNoticeType( sysNotice.getNoticeType() );
        sysNoticeVO.setNoticeContent( sysNotice.getNoticeContent() );
        sysNoticeVO.setStatus( sysNotice.getStatus() );
        sysNoticeVO.setCreateBy( sysNotice.getCreateBy() );
        sysNoticeVO.setCreateTime( sysNotice.getCreateTime() );
        sysNoticeVO.setUpdateBy( sysNotice.getUpdateBy() );
        sysNoticeVO.setUpdateTime( sysNotice.getUpdateTime() );
        sysNoticeVO.setRemark( sysNotice.getRemark() );

        return sysNoticeVO;
    }

    @Override
    public SysNotice convertSysNotice(SysNoticeVO sysNoticeVO) {
        if ( sysNoticeVO == null ) {
            return null;
        }

        SysNotice sysNotice = new SysNotice();

        sysNotice.setNoticeId( sysNoticeVO.getNoticeId() );
        sysNotice.setNoticeTitle( sysNoticeVO.getNoticeTitle() );
        sysNotice.setNoticeType( sysNoticeVO.getNoticeType() );
        sysNotice.setNoticeContent( sysNoticeVO.getNoticeContent() );
        sysNotice.setStatus( sysNoticeVO.getStatus() );
        sysNotice.setCreateBy( sysNoticeVO.getCreateBy() );
        sysNotice.setCreateTime( sysNoticeVO.getCreateTime() );
        sysNotice.setUpdateBy( sysNoticeVO.getUpdateBy() );
        sysNotice.setUpdateTime( sysNoticeVO.getUpdateTime() );
        sysNotice.setRemark( sysNoticeVO.getRemark() );

        return sysNotice;
    }

    @Override
    public List<SysNoticeVO> convertSysNoticeVOList(List<SysNotice> sysNoticeList) {
        if ( sysNoticeList == null ) {
            return null;
        }

        List<SysNoticeVO> list = new ArrayList<SysNoticeVO>( sysNoticeList.size() );
        for ( SysNotice sysNotice : sysNoticeList ) {
            list.add( convertSysNoticeVO( sysNotice ) );
        }

        return list;
    }

    @Override
    public List<SysNotice> convertSysNoticeList(List<SysNoticeVO> sysNoticeVOList) {
        if ( sysNoticeVOList == null ) {
            return null;
        }

        List<SysNotice> list = new ArrayList<SysNotice>( sysNoticeVOList.size() );
        for ( SysNoticeVO sysNoticeVO : sysNoticeVOList ) {
            list.add( convertSysNotice( sysNoticeVO ) );
        }

        return list;
    }

    @Override
    public Page<SysNoticeVO> convertSysNoticeVOPage(Page<SysNotice> sysNoticePage) {
        if ( sysNoticePage == null ) {
            return null;
        }

        Page<SysNoticeVO> page = new Page<SysNoticeVO>();

        page.setPages( sysNoticePage.getPages() );
        page.setRecords( convertSysNoticeVOList( sysNoticePage.getRecords() ) );
        page.setTotal( sysNoticePage.getTotal() );
        page.setSize( sysNoticePage.getSize() );
        page.setCurrent( sysNoticePage.getCurrent() );
        page.setSearchCount( sysNoticePage.isSearchCount() );
        page.setOptimizeCountSql( sysNoticePage.isOptimizeCountSql() );
        List<OrderItem> list1 = sysNoticePage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( sysNoticePage.getMaxLimit() );
        page.setCountId( sysNoticePage.getCountId() );

        return page;
    }

    @Override
    public Page<SysNotice> convertSysNoticePage(Page<SysNoticeVO> sysNoticeVOPage) {
        if ( sysNoticeVOPage == null ) {
            return null;
        }

        Page<SysNotice> page = new Page<SysNotice>();

        page.setPages( sysNoticeVOPage.getPages() );
        page.setRecords( convertSysNoticeList( sysNoticeVOPage.getRecords() ) );
        page.setTotal( sysNoticeVOPage.getTotal() );
        page.setSize( sysNoticeVOPage.getSize() );
        page.setCurrent( sysNoticeVOPage.getCurrent() );
        page.setSearchCount( sysNoticeVOPage.isSearchCount() );
        page.setOptimizeCountSql( sysNoticeVOPage.isOptimizeCountSql() );
        List<OrderItem> list1 = sysNoticeVOPage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( sysNoticeVOPage.getMaxLimit() );
        page.setCountId( sysNoticeVOPage.getCountId() );

        return page;
    }
}
