package com.fastbee.iot.convert;

import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fastbee.iot.domain.Alert;
import com.fastbee.iot.model.vo.AlertVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:21+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class AlertConvertImpl implements AlertConvert {

    @Override
    public AlertVO convertAlertVO(Alert alert) {
        if ( alert == null ) {
            return null;
        }

        AlertVO alertVO = new AlertVO();

        alertVO.setPageNum( alert.getPageNum() );
        alertVO.setPageSize( alert.getPageSize() );
        alertVO.setAlertId( alert.getAlertId() );
        alertVO.setAlertName( alert.getAlertName() );
        alertVO.setAlertLevel( alert.getAlertLevel() );
        alertVO.setStatus( alert.getStatus() );
        alertVO.setNotify( alert.getNotify() );
        alertVO.setCreateBy( alert.getCreateBy() );
        alertVO.setCreateTime( alert.getCreateTime() );
        alertVO.setUpdateBy( alert.getUpdateBy() );
        alertVO.setUpdateTime( alert.getUpdateTime() );
        alertVO.setRemark( alert.getRemark() );
        alertVO.setTenantId( alert.getTenantId() );
        alertVO.setTenantName( alert.getTenantName() );

        return alertVO;
    }

    @Override
    public Alert convertAlert(AlertVO alertVO) {
        if ( alertVO == null ) {
            return null;
        }

        Alert alert = new Alert();

        alert.setPageNum( alertVO.getPageNum() );
        alert.setPageSize( alertVO.getPageSize() );
        alert.setCreateBy( alertVO.getCreateBy() );
        alert.setCreateTime( alertVO.getCreateTime() );
        alert.setUpdateBy( alertVO.getUpdateBy() );
        alert.setUpdateTime( alertVO.getUpdateTime() );
        alert.setRemark( alertVO.getRemark() );
        alert.setAlertId( alertVO.getAlertId() );
        alert.setAlertName( alertVO.getAlertName() );
        alert.setAlertLevel( alertVO.getAlertLevel() );
        alert.setStatus( alertVO.getStatus() );
        alert.setNotify( alertVO.getNotify() );
        alert.setTenantId( alertVO.getTenantId() );
        alert.setTenantName( alertVO.getTenantName() );

        return alert;
    }

    @Override
    public List<AlertVO> convertAlertVOList(List<Alert> alertList) {
        if ( alertList == null ) {
            return null;
        }

        List<AlertVO> list = new ArrayList<AlertVO>( alertList.size() );
        for ( Alert alert : alertList ) {
            list.add( convertAlertVO( alert ) );
        }

        return list;
    }

    @Override
    public List<Alert> convertAlertList(List<AlertVO> alertVOList) {
        if ( alertVOList == null ) {
            return null;
        }

        List<Alert> list = new ArrayList<Alert>( alertVOList.size() );
        for ( AlertVO alertVO : alertVOList ) {
            list.add( convertAlert( alertVO ) );
        }

        return list;
    }

    @Override
    public Page<AlertVO> convertAlertVOPage(Page<Alert> alertPage) {
        if ( alertPage == null ) {
            return null;
        }

        Page<AlertVO> page = new Page<AlertVO>();

        page.setPages( alertPage.getPages() );
        page.setRecords( convertAlertVOList( alertPage.getRecords() ) );
        page.setTotal( alertPage.getTotal() );
        page.setSize( alertPage.getSize() );
        page.setCurrent( alertPage.getCurrent() );
        page.setSearchCount( alertPage.isSearchCount() );
        page.setOptimizeCountSql( alertPage.isOptimizeCountSql() );
        List<OrderItem> list1 = alertPage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( alertPage.getMaxLimit() );
        page.setCountId( alertPage.getCountId() );

        return page;
    }

    @Override
    public Page<Alert> convertAlertPage(Page<AlertVO> alertVOPage) {
        if ( alertVOPage == null ) {
            return null;
        }

        Page<Alert> page = new Page<Alert>();

        page.setPages( alertVOPage.getPages() );
        page.setRecords( convertAlertList( alertVOPage.getRecords() ) );
        page.setTotal( alertVOPage.getTotal() );
        page.setSize( alertVOPage.getSize() );
        page.setCurrent( alertVOPage.getCurrent() );
        page.setSearchCount( alertVOPage.isSearchCount() );
        page.setOptimizeCountSql( alertVOPage.isOptimizeCountSql() );
        List<OrderItem> list1 = alertVOPage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( alertVOPage.getMaxLimit() );
        page.setCountId( alertVOPage.getCountId() );

        return page;
    }
}
