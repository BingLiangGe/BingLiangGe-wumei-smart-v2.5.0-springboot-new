package com.fastbee.iot.convert;

import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fastbee.iot.domain.DeviceRecord;
import com.fastbee.iot.model.vo.DeviceRecordVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:22+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class DeviceRecordConvertImpl implements DeviceRecordConvert {

    @Override
    public DeviceRecordVO convertDeviceRecordVO(DeviceRecord deviceRecord) {
        if ( deviceRecord == null ) {
            return null;
        }

        DeviceRecordVO deviceRecordVO = new DeviceRecordVO();

        deviceRecordVO.setId( deviceRecord.getId() );
        deviceRecordVO.setOperateDeptId( deviceRecord.getOperateDeptId() );
        deviceRecordVO.setTargetDeptId( deviceRecord.getTargetDeptId() );
        deviceRecordVO.setProductId( deviceRecord.getProductId() );
        deviceRecordVO.setDeviceId( deviceRecord.getDeviceId() );
        deviceRecordVO.setSerialNumber( deviceRecord.getSerialNumber() );
        deviceRecordVO.setParentId( deviceRecord.getParentId() );
        deviceRecordVO.setType( deviceRecord.getType() );
        deviceRecordVO.setDistributeType( deviceRecord.getDistributeType() );
        if ( deviceRecord.getTotal() != null ) {
            deviceRecordVO.setTotal( deviceRecord.getTotal().longValue() );
        }
        if ( deviceRecord.getSuccessQuantity() != null ) {
            deviceRecordVO.setSuccessQuantity( deviceRecord.getSuccessQuantity().longValue() );
        }
        if ( deviceRecord.getFailQuantity() != null ) {
            deviceRecordVO.setFailQuantity( deviceRecord.getFailQuantity().longValue() );
        }
        deviceRecordVO.setStatus( deviceRecord.getStatus() );
        deviceRecordVO.setTenantId( deviceRecord.getTenantId() );
        deviceRecordVO.setTenantName( deviceRecord.getTenantName() );
        deviceRecordVO.setCreateBy( deviceRecord.getCreateBy() );
        deviceRecordVO.setCreateTime( deviceRecord.getCreateTime() );
        deviceRecordVO.setUpdateBy( deviceRecord.getUpdateBy() );
        deviceRecordVO.setUpdateTime( deviceRecord.getUpdateTime() );
        deviceRecordVO.setDelFlag( deviceRecord.getDelFlag() );

        return deviceRecordVO;
    }

    @Override
    public List<DeviceRecordVO> convertDeviceRecordVOList(List<DeviceRecord> deviceRecordList) {
        if ( deviceRecordList == null ) {
            return null;
        }

        List<DeviceRecordVO> list = new ArrayList<DeviceRecordVO>( deviceRecordList.size() );
        for ( DeviceRecord deviceRecord : deviceRecordList ) {
            list.add( convertDeviceRecordVO( deviceRecord ) );
        }

        return list;
    }

    @Override
    public Page<DeviceRecordVO> convertDeviceRecordVOPage(Page<DeviceRecord> deviceRecordPage) {
        if ( deviceRecordPage == null ) {
            return null;
        }

        Page<DeviceRecordVO> page = new Page<DeviceRecordVO>();

        page.setPages( deviceRecordPage.getPages() );
        page.setRecords( convertDeviceRecordVOList( deviceRecordPage.getRecords() ) );
        page.setTotal( deviceRecordPage.getTotal() );
        page.setSize( deviceRecordPage.getSize() );
        page.setCurrent( deviceRecordPage.getCurrent() );
        page.setSearchCount( deviceRecordPage.isSearchCount() );
        page.setOptimizeCountSql( deviceRecordPage.isOptimizeCountSql() );
        List<OrderItem> list1 = deviceRecordPage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( deviceRecordPage.getMaxLimit() );
        page.setCountId( deviceRecordPage.getCountId() );

        return page;
    }
}
