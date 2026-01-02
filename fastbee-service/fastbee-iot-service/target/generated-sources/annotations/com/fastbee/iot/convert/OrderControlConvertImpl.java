package com.fastbee.iot.convert;

import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fastbee.iot.domain.OrderControl;
import com.fastbee.iot.model.vo.OrderControlVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:21+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class OrderControlConvertImpl implements OrderControlConvert {

    @Override
    public OrderControlVO convertOrderControlVO(OrderControl orderControl) {
        if ( orderControl == null ) {
            return null;
        }

        OrderControlVO orderControlVO = new OrderControlVO();

        orderControlVO.setPageNum( orderControl.getPageNum() );
        orderControlVO.setPageSize( orderControl.getPageSize() );
        orderControlVO.setId( orderControl.getId() );
        orderControlVO.setTenantId( orderControl.getTenantId() );
        orderControlVO.setSelectOrder( orderControl.getSelectOrder() );
        orderControlVO.setStatus( orderControl.getStatus() );
        orderControlVO.setUserId( orderControl.getUserId() );
        orderControlVO.setDeviceId( orderControl.getDeviceId() );
        if ( orderControl.getCount() != null ) {
            orderControlVO.setCount( orderControl.getCount().longValue() );
        }
        orderControlVO.setStartTime( orderControl.getStartTime() );
        orderControlVO.setEndTime( orderControl.getEndTime() );
        orderControlVO.setCreateBy( orderControl.getCreateBy() );
        orderControlVO.setCreateTime( orderControl.getCreateTime() );
        orderControlVO.setUpdateBy( orderControl.getUpdateBy() );
        orderControlVO.setUpdateTime( orderControl.getUpdateTime() );
        orderControlVO.setRemark( orderControl.getRemark() );
        orderControlVO.setFilePath( orderControl.getFilePath() );
        orderControlVO.setImgUrl( orderControl.getImgUrl() );

        return orderControlVO;
    }

    @Override
    public OrderControl convertOrderControl(OrderControlVO orderControlVO) {
        if ( orderControlVO == null ) {
            return null;
        }

        OrderControl orderControl = new OrderControl();

        orderControl.setPageNum( orderControlVO.getPageNum() );
        orderControl.setPageSize( orderControlVO.getPageSize() );
        orderControl.setId( orderControlVO.getId() );
        orderControl.setTenantId( orderControlVO.getTenantId() );
        orderControl.setSelectOrder( orderControlVO.getSelectOrder() );
        orderControl.setStatus( orderControlVO.getStatus() );
        orderControl.setUserId( orderControlVO.getUserId() );
        orderControl.setDeviceId( orderControlVO.getDeviceId() );
        if ( orderControlVO.getCount() != null ) {
            orderControl.setCount( orderControlVO.getCount().intValue() );
        }
        orderControl.setStartTime( orderControlVO.getStartTime() );
        orderControl.setEndTime( orderControlVO.getEndTime() );
        orderControl.setFilePath( orderControlVO.getFilePath() );
        orderControl.setImgUrl( orderControlVO.getImgUrl() );
        orderControl.setCreateBy( orderControlVO.getCreateBy() );
        orderControl.setCreateTime( orderControlVO.getCreateTime() );
        orderControl.setUpdateBy( orderControlVO.getUpdateBy() );
        orderControl.setUpdateTime( orderControlVO.getUpdateTime() );
        orderControl.setRemark( orderControlVO.getRemark() );

        return orderControl;
    }

    @Override
    public List<OrderControlVO> convertOrderControlVOList(List<OrderControl> orderControlList) {
        if ( orderControlList == null ) {
            return null;
        }

        List<OrderControlVO> list = new ArrayList<OrderControlVO>( orderControlList.size() );
        for ( OrderControl orderControl : orderControlList ) {
            list.add( convertOrderControlVO( orderControl ) );
        }

        return list;
    }

    @Override
    public List<OrderControl> convertOrderControlList(List<OrderControlVO> orderControlVOList) {
        if ( orderControlVOList == null ) {
            return null;
        }

        List<OrderControl> list = new ArrayList<OrderControl>( orderControlVOList.size() );
        for ( OrderControlVO orderControlVO : orderControlVOList ) {
            list.add( convertOrderControl( orderControlVO ) );
        }

        return list;
    }

    @Override
    public Page<OrderControlVO> convertOrderControlVOPage(Page<OrderControl> orderControlPage) {
        if ( orderControlPage == null ) {
            return null;
        }

        Page<OrderControlVO> page = new Page<OrderControlVO>();

        page.setPages( orderControlPage.getPages() );
        page.setRecords( convertOrderControlVOList( orderControlPage.getRecords() ) );
        page.setTotal( orderControlPage.getTotal() );
        page.setSize( orderControlPage.getSize() );
        page.setCurrent( orderControlPage.getCurrent() );
        page.setSearchCount( orderControlPage.isSearchCount() );
        page.setOptimizeCountSql( orderControlPage.isOptimizeCountSql() );
        List<OrderItem> list1 = orderControlPage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( orderControlPage.getMaxLimit() );
        page.setCountId( orderControlPage.getCountId() );

        return page;
    }

    @Override
    public Page<OrderControl> convertOrderControlPage(Page<OrderControlVO> orderControlVOPage) {
        if ( orderControlVOPage == null ) {
            return null;
        }

        Page<OrderControl> page = new Page<OrderControl>();

        page.setPages( orderControlVOPage.getPages() );
        page.setRecords( convertOrderControlList( orderControlVOPage.getRecords() ) );
        page.setTotal( orderControlVOPage.getTotal() );
        page.setSize( orderControlVOPage.getSize() );
        page.setCurrent( orderControlVOPage.getCurrent() );
        page.setSearchCount( orderControlVOPage.isSearchCount() );
        page.setOptimizeCountSql( orderControlVOPage.isOptimizeCountSql() );
        List<OrderItem> list1 = orderControlVOPage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( orderControlVOPage.getMaxLimit() );
        page.setCountId( orderControlVOPage.getCountId() );

        return page;
    }
}
