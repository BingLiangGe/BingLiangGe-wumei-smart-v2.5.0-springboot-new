package com.fastbee.notify.convert;

import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fastbee.notify.domain.NotifyLog;
import com.fastbee.notify.vo.NotifyLogVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:14+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class NotifyLogConvertImpl implements NotifyLogConvert {

    @Override
    public NotifyLogVO convertNotifyLogVO(NotifyLog notifyLog) {
        if ( notifyLog == null ) {
            return null;
        }

        NotifyLogVO notifyLogVO = new NotifyLogVO();

        notifyLogVO.setId( notifyLog.getId() );
        notifyLogVO.setChannelId( notifyLog.getChannelId() );
        notifyLogVO.setNotifyTemplateId( notifyLog.getNotifyTemplateId() );
        notifyLogVO.setMsgContent( notifyLog.getMsgContent() );
        notifyLogVO.setSendAccount( notifyLog.getSendAccount() );
        notifyLogVO.setSendStatus( notifyLog.getSendStatus() );
        notifyLogVO.setResultContent( notifyLog.getResultContent() );
        notifyLogVO.setServiceCode( notifyLog.getServiceCode() );
        notifyLogVO.setCreateBy( notifyLog.getCreateBy() );
        notifyLogVO.setCreateTime( notifyLog.getCreateTime() );
        notifyLogVO.setUpdateBy( notifyLog.getUpdateBy() );
        notifyLogVO.setUpdateTime( notifyLog.getUpdateTime() );
        notifyLogVO.setDelFlag( notifyLog.getDelFlag() );
        notifyLogVO.setTenantId( notifyLog.getTenantId() );
        notifyLogVO.setTenantName( notifyLog.getTenantName() );

        return notifyLogVO;
    }

    @Override
    public NotifyLog convertNotifyLog(NotifyLogVO notifyLogVO) {
        if ( notifyLogVO == null ) {
            return null;
        }

        NotifyLog notifyLog = new NotifyLog();

        notifyLog.setId( notifyLogVO.getId() );
        notifyLog.setChannelId( notifyLogVO.getChannelId() );
        notifyLog.setNotifyTemplateId( notifyLogVO.getNotifyTemplateId() );
        notifyLog.setMsgContent( notifyLogVO.getMsgContent() );
        notifyLog.setSendAccount( notifyLogVO.getSendAccount() );
        notifyLog.setSendStatus( notifyLogVO.getSendStatus() );
        notifyLog.setResultContent( notifyLogVO.getResultContent() );
        notifyLog.setServiceCode( notifyLogVO.getServiceCode() );
        notifyLog.setCreateBy( notifyLogVO.getCreateBy() );
        notifyLog.setCreateTime( notifyLogVO.getCreateTime() );
        notifyLog.setUpdateBy( notifyLogVO.getUpdateBy() );
        notifyLog.setUpdateTime( notifyLogVO.getUpdateTime() );
        notifyLog.setDelFlag( notifyLogVO.getDelFlag() );
        notifyLog.setTenantId( notifyLogVO.getTenantId() );
        notifyLog.setTenantName( notifyLogVO.getTenantName() );

        return notifyLog;
    }

    @Override
    public List<NotifyLogVO> convertNotifyLogVOList(List<NotifyLog> notifyLogList) {
        if ( notifyLogList == null ) {
            return null;
        }

        List<NotifyLogVO> list = new ArrayList<NotifyLogVO>( notifyLogList.size() );
        for ( NotifyLog notifyLog : notifyLogList ) {
            list.add( convertNotifyLogVO( notifyLog ) );
        }

        return list;
    }

    @Override
    public List<NotifyLog> convertNotifyLogList(List<NotifyLogVO> notifyLogVOList) {
        if ( notifyLogVOList == null ) {
            return null;
        }

        List<NotifyLog> list = new ArrayList<NotifyLog>( notifyLogVOList.size() );
        for ( NotifyLogVO notifyLogVO : notifyLogVOList ) {
            list.add( convertNotifyLog( notifyLogVO ) );
        }

        return list;
    }

    @Override
    public Page<NotifyLogVO> convertNotifyLogVOPage(Page<NotifyLog> notifyLogPage) {
        if ( notifyLogPage == null ) {
            return null;
        }

        Page<NotifyLogVO> page = new Page<NotifyLogVO>();

        page.setPages( notifyLogPage.getPages() );
        page.setRecords( convertNotifyLogVOList( notifyLogPage.getRecords() ) );
        page.setTotal( notifyLogPage.getTotal() );
        page.setSize( notifyLogPage.getSize() );
        page.setCurrent( notifyLogPage.getCurrent() );
        page.setSearchCount( notifyLogPage.isSearchCount() );
        page.setOptimizeCountSql( notifyLogPage.isOptimizeCountSql() );
        List<OrderItem> list1 = notifyLogPage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( notifyLogPage.getMaxLimit() );
        page.setCountId( notifyLogPage.getCountId() );

        return page;
    }

    @Override
    public Page<NotifyLog> convertNotifyLogPage(Page<NotifyLogVO> notifyLogVOPage) {
        if ( notifyLogVOPage == null ) {
            return null;
        }

        Page<NotifyLog> page = new Page<NotifyLog>();

        page.setPages( notifyLogVOPage.getPages() );
        page.setRecords( convertNotifyLogList( notifyLogVOPage.getRecords() ) );
        page.setTotal( notifyLogVOPage.getTotal() );
        page.setSize( notifyLogVOPage.getSize() );
        page.setCurrent( notifyLogVOPage.getCurrent() );
        page.setSearchCount( notifyLogVOPage.isSearchCount() );
        page.setOptimizeCountSql( notifyLogVOPage.isOptimizeCountSql() );
        List<OrderItem> list1 = notifyLogVOPage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( notifyLogVOPage.getMaxLimit() );
        page.setCountId( notifyLogVOPage.getCountId() );

        return page;
    }
}
