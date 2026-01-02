package com.fastbee.iot.convert;

import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fastbee.iot.domain.AlertLog;
import com.fastbee.iot.model.vo.AlertLogVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:22+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class AlertLogConvertImpl implements AlertLogConvert {

    @Override
    public AlertLogVO convertAlertLogVO(AlertLog alertLog) {
        if ( alertLog == null ) {
            return null;
        }

        AlertLogVO alertLogVO = new AlertLogVO();

        alertLogVO.setAlertLogId( alertLog.getAlertLogId() );
        alertLogVO.setAlertName( alertLog.getAlertName() );
        alertLogVO.setAlertLevel( alertLog.getAlertLevel() );
        alertLogVO.setStatus( alertLog.getStatus() );
        alertLogVO.setSerialNumber( alertLog.getSerialNumber() );
        alertLogVO.setProductId( alertLog.getProductId() );
        alertLogVO.setDetail( alertLog.getDetail() );
        alertLogVO.setCreateBy( alertLog.getCreateBy() );
        alertLogVO.setCreateTime( alertLog.getCreateTime() );
        alertLogVO.setUpdateBy( alertLog.getUpdateBy() );
        alertLogVO.setUpdateTime( alertLog.getUpdateTime() );
        alertLogVO.setRemark( alertLog.getRemark() );
        alertLogVO.setUserId( alertLog.getUserId() );
        alertLogVO.setDeviceName( alertLog.getDeviceName() );

        return alertLogVO;
    }

    @Override
    public AlertLog convertAlertLog(AlertLogVO alertLogVO) {
        if ( alertLogVO == null ) {
            return null;
        }

        AlertLog alertLog = new AlertLog();

        alertLog.setAlertLogId( alertLogVO.getAlertLogId() );
        alertLog.setAlertName( alertLogVO.getAlertName() );
        alertLog.setAlertLevel( alertLogVO.getAlertLevel() );
        alertLog.setStatus( alertLogVO.getStatus() );
        alertLog.setSerialNumber( alertLogVO.getSerialNumber() );
        alertLog.setProductId( alertLogVO.getProductId() );
        alertLog.setDetail( alertLogVO.getDetail() );
        alertLog.setCreateBy( alertLogVO.getCreateBy() );
        alertLog.setCreateTime( alertLogVO.getCreateTime() );
        alertLog.setUpdateBy( alertLogVO.getUpdateBy() );
        alertLog.setUpdateTime( alertLogVO.getUpdateTime() );
        alertLog.setRemark( alertLogVO.getRemark() );
        alertLog.setUserId( alertLogVO.getUserId() );
        alertLog.setDeviceName( alertLogVO.getDeviceName() );

        return alertLog;
    }

    @Override
    public List<AlertLogVO> convertAlertLogVOList(List<AlertLog> alertLogList) {
        if ( alertLogList == null ) {
            return null;
        }

        List<AlertLogVO> list = new ArrayList<AlertLogVO>( alertLogList.size() );
        for ( AlertLog alertLog : alertLogList ) {
            list.add( convertAlertLogVO( alertLog ) );
        }

        return list;
    }

    @Override
    public List<AlertLog> convertAlertLogList(List<AlertLogVO> alertLogVOList) {
        if ( alertLogVOList == null ) {
            return null;
        }

        List<AlertLog> list = new ArrayList<AlertLog>( alertLogVOList.size() );
        for ( AlertLogVO alertLogVO : alertLogVOList ) {
            list.add( convertAlertLog( alertLogVO ) );
        }

        return list;
    }

    @Override
    public Page<AlertLogVO> convertAlertLogVOPage(Page<AlertLog> alertLogPage) {
        if ( alertLogPage == null ) {
            return null;
        }

        Page<AlertLogVO> page = new Page<AlertLogVO>();

        page.setPages( alertLogPage.getPages() );
        page.setRecords( convertAlertLogVOList( alertLogPage.getRecords() ) );
        page.setTotal( alertLogPage.getTotal() );
        page.setSize( alertLogPage.getSize() );
        page.setCurrent( alertLogPage.getCurrent() );
        page.setSearchCount( alertLogPage.isSearchCount() );
        page.setOptimizeCountSql( alertLogPage.isOptimizeCountSql() );
        List<OrderItem> list1 = alertLogPage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( alertLogPage.getMaxLimit() );
        page.setCountId( alertLogPage.getCountId() );

        return page;
    }

    @Override
    public Page<AlertLog> convertAlertLogPage(Page<AlertLogVO> alertLogVOPage) {
        if ( alertLogVOPage == null ) {
            return null;
        }

        Page<AlertLog> page = new Page<AlertLog>();

        page.setPages( alertLogVOPage.getPages() );
        page.setRecords( convertAlertLogList( alertLogVOPage.getRecords() ) );
        page.setTotal( alertLogVOPage.getTotal() );
        page.setSize( alertLogVOPage.getSize() );
        page.setCurrent( alertLogVOPage.getCurrent() );
        page.setSearchCount( alertLogVOPage.isSearchCount() );
        page.setOptimizeCountSql( alertLogVOPage.isOptimizeCountSql() );
        List<OrderItem> list1 = alertLogVOPage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( alertLogVOPage.getMaxLimit() );
        page.setCountId( alertLogVOPage.getCountId() );

        return page;
    }
}
