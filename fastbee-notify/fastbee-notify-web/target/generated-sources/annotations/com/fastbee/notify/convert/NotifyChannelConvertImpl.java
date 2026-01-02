package com.fastbee.notify.convert;

import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fastbee.notify.domain.NotifyChannel;
import com.fastbee.notify.vo.NotifyChannelVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:14+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class NotifyChannelConvertImpl implements NotifyChannelConvert {

    @Override
    public NotifyChannelVO convertNotifyChannelVO(NotifyChannel notifyChannel) {
        if ( notifyChannel == null ) {
            return null;
        }

        NotifyChannelVO notifyChannelVO = new NotifyChannelVO();

        notifyChannelVO.setId( notifyChannel.getId() );
        notifyChannelVO.setName( notifyChannel.getName() );
        notifyChannelVO.setChannelType( notifyChannel.getChannelType() );
        notifyChannelVO.setProvider( notifyChannel.getProvider() );
        notifyChannelVO.setConfigContent( notifyChannel.getConfigContent() );
        notifyChannelVO.setTenantId( notifyChannel.getTenantId() );
        notifyChannelVO.setTenantName( notifyChannel.getTenantName() );
        notifyChannelVO.setCreateBy( notifyChannel.getCreateBy() );
        notifyChannelVO.setCreateTime( notifyChannel.getCreateTime() );
        notifyChannelVO.setUpdateBy( notifyChannel.getUpdateBy() );
        notifyChannelVO.setUpdateTime( notifyChannel.getUpdateTime() );
        notifyChannelVO.setDelFlag( notifyChannel.getDelFlag() );

        return notifyChannelVO;
    }

    @Override
    public NotifyChannel convertNotifyChannel(NotifyChannelVO notifyChannelVO) {
        if ( notifyChannelVO == null ) {
            return null;
        }

        NotifyChannel notifyChannel = new NotifyChannel();

        notifyChannel.setId( notifyChannelVO.getId() );
        notifyChannel.setName( notifyChannelVO.getName() );
        notifyChannel.setChannelType( notifyChannelVO.getChannelType() );
        notifyChannel.setProvider( notifyChannelVO.getProvider() );
        notifyChannel.setConfigContent( notifyChannelVO.getConfigContent() );
        notifyChannel.setTenantId( notifyChannelVO.getTenantId() );
        notifyChannel.setTenantName( notifyChannelVO.getTenantName() );
        notifyChannel.setCreateBy( notifyChannelVO.getCreateBy() );
        notifyChannel.setCreateTime( notifyChannelVO.getCreateTime() );
        notifyChannel.setUpdateBy( notifyChannelVO.getUpdateBy() );
        notifyChannel.setUpdateTime( notifyChannelVO.getUpdateTime() );
        notifyChannel.setDelFlag( notifyChannelVO.getDelFlag() );

        return notifyChannel;
    }

    @Override
    public List<NotifyChannelVO> convertNotifyChannelVOList(List<NotifyChannel> notifyChannelList) {
        if ( notifyChannelList == null ) {
            return null;
        }

        List<NotifyChannelVO> list = new ArrayList<NotifyChannelVO>( notifyChannelList.size() );
        for ( NotifyChannel notifyChannel : notifyChannelList ) {
            list.add( convertNotifyChannelVO( notifyChannel ) );
        }

        return list;
    }

    @Override
    public List<NotifyChannel> convertNotifyChannelList(List<NotifyChannelVO> notifyChannelVOList) {
        if ( notifyChannelVOList == null ) {
            return null;
        }

        List<NotifyChannel> list = new ArrayList<NotifyChannel>( notifyChannelVOList.size() );
        for ( NotifyChannelVO notifyChannelVO : notifyChannelVOList ) {
            list.add( convertNotifyChannel( notifyChannelVO ) );
        }

        return list;
    }

    @Override
    public Page<NotifyChannelVO> convertNotifyChannelVOPage(Page<NotifyChannel> notifyChannelPage) {
        if ( notifyChannelPage == null ) {
            return null;
        }

        Page<NotifyChannelVO> page = new Page<NotifyChannelVO>();

        page.setPages( notifyChannelPage.getPages() );
        page.setRecords( convertNotifyChannelVOList( notifyChannelPage.getRecords() ) );
        page.setTotal( notifyChannelPage.getTotal() );
        page.setSize( notifyChannelPage.getSize() );
        page.setCurrent( notifyChannelPage.getCurrent() );
        page.setSearchCount( notifyChannelPage.isSearchCount() );
        page.setOptimizeCountSql( notifyChannelPage.isOptimizeCountSql() );
        List<OrderItem> list1 = notifyChannelPage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( notifyChannelPage.getMaxLimit() );
        page.setCountId( notifyChannelPage.getCountId() );

        return page;
    }

    @Override
    public Page<NotifyChannel> convertNotifyChannelPage(Page<NotifyChannelVO> notifyChannelVOPage) {
        if ( notifyChannelVOPage == null ) {
            return null;
        }

        Page<NotifyChannel> page = new Page<NotifyChannel>();

        page.setPages( notifyChannelVOPage.getPages() );
        page.setRecords( convertNotifyChannelList( notifyChannelVOPage.getRecords() ) );
        page.setTotal( notifyChannelVOPage.getTotal() );
        page.setSize( notifyChannelVOPage.getSize() );
        page.setCurrent( notifyChannelVOPage.getCurrent() );
        page.setSearchCount( notifyChannelVOPage.isSearchCount() );
        page.setOptimizeCountSql( notifyChannelVOPage.isOptimizeCountSql() );
        List<OrderItem> list1 = notifyChannelVOPage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( notifyChannelVOPage.getMaxLimit() );
        page.setCountId( notifyChannelVOPage.getCountId() );

        return page;
    }
}
