package com.fastbee.sip.convert;

import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fastbee.sip.domain.SipDevice;
import com.fastbee.sip.model.vo.SipDeviceVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:32+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class SipDeviceConvertImpl implements SipDeviceConvert {

    @Override
    public SipDeviceVO convertSipDeviceVO(SipDevice sipDevice) {
        if ( sipDevice == null ) {
            return null;
        }

        SipDeviceVO sipDeviceVO = new SipDeviceVO();

        sipDeviceVO.setDeviceId( sipDevice.getDeviceId() );
        sipDeviceVO.setProductId( sipDevice.getProductId() );
        sipDeviceVO.setProductName( sipDevice.getProductName() );
        sipDeviceVO.setDeviceSipId( sipDevice.getDeviceSipId() );
        sipDeviceVO.setDeviceName( sipDevice.getDeviceName() );
        sipDeviceVO.setManufacturer( sipDevice.getManufacturer() );
        sipDeviceVO.setModel( sipDevice.getModel() );
        sipDeviceVO.setFirmware( sipDevice.getFirmware() );
        sipDeviceVO.setTransport( sipDevice.getTransport() );
        sipDeviceVO.setStreammode( sipDevice.getStreammode() );
        sipDeviceVO.setOnline( sipDevice.getOnline() );
        sipDeviceVO.setRegistertime( sipDevice.getRegistertime() );
        sipDeviceVO.setLastconnecttime( sipDevice.getLastconnecttime() );
        sipDeviceVO.setActiveTime( sipDevice.getActiveTime() );
        sipDeviceVO.setIp( sipDevice.getIp() );
        sipDeviceVO.setPort( sipDevice.getPort() );
        sipDeviceVO.setHostaddress( sipDevice.getHostaddress() );
        sipDeviceVO.setDelFlag( sipDevice.getDelFlag() );
        sipDeviceVO.setCreateBy( sipDevice.getCreateBy() );
        sipDeviceVO.setCreateTime( sipDevice.getCreateTime() );
        sipDeviceVO.setUpdateBy( sipDevice.getUpdateBy() );
        sipDeviceVO.setUpdateTime( sipDevice.getUpdateTime() );
        sipDeviceVO.setRemark( sipDevice.getRemark() );

        return sipDeviceVO;
    }

    @Override
    public SipDevice convertSipDevice(SipDeviceVO sipDeviceVO) {
        if ( sipDeviceVO == null ) {
            return null;
        }

        SipDevice sipDevice = new SipDevice();

        sipDevice.setDeviceId( sipDeviceVO.getDeviceId() );
        sipDevice.setProductId( sipDeviceVO.getProductId() );
        sipDevice.setProductName( sipDeviceVO.getProductName() );
        sipDevice.setDeviceSipId( sipDeviceVO.getDeviceSipId() );
        sipDevice.setDeviceName( sipDeviceVO.getDeviceName() );
        sipDevice.setManufacturer( sipDeviceVO.getManufacturer() );
        sipDevice.setModel( sipDeviceVO.getModel() );
        sipDevice.setFirmware( sipDeviceVO.getFirmware() );
        sipDevice.setTransport( sipDeviceVO.getTransport() );
        sipDevice.setStreammode( sipDeviceVO.getStreammode() );
        sipDevice.setOnline( sipDeviceVO.getOnline() );
        sipDevice.setRegistertime( sipDeviceVO.getRegistertime() );
        sipDevice.setLastconnecttime( sipDeviceVO.getLastconnecttime() );
        sipDevice.setActiveTime( sipDeviceVO.getActiveTime() );
        sipDevice.setIp( sipDeviceVO.getIp() );
        sipDevice.setPort( sipDeviceVO.getPort() );
        sipDevice.setHostaddress( sipDeviceVO.getHostaddress() );
        sipDevice.setDelFlag( sipDeviceVO.getDelFlag() );
        sipDevice.setCreateBy( sipDeviceVO.getCreateBy() );
        sipDevice.setCreateTime( sipDeviceVO.getCreateTime() );
        sipDevice.setUpdateBy( sipDeviceVO.getUpdateBy() );
        sipDevice.setUpdateTime( sipDeviceVO.getUpdateTime() );
        sipDevice.setRemark( sipDeviceVO.getRemark() );

        return sipDevice;
    }

    @Override
    public List<SipDeviceVO> convertSipDeviceVOList(List<SipDevice> sipDeviceList) {
        if ( sipDeviceList == null ) {
            return null;
        }

        List<SipDeviceVO> list = new ArrayList<SipDeviceVO>( sipDeviceList.size() );
        for ( SipDevice sipDevice : sipDeviceList ) {
            list.add( convertSipDeviceVO( sipDevice ) );
        }

        return list;
    }

    @Override
    public List<SipDevice> convertSipDeviceList(List<SipDeviceVO> sipDeviceVOList) {
        if ( sipDeviceVOList == null ) {
            return null;
        }

        List<SipDevice> list = new ArrayList<SipDevice>( sipDeviceVOList.size() );
        for ( SipDeviceVO sipDeviceVO : sipDeviceVOList ) {
            list.add( convertSipDevice( sipDeviceVO ) );
        }

        return list;
    }

    @Override
    public Page<SipDeviceVO> convertSipDeviceVOPage(Page<SipDevice> sipDevicePage) {
        if ( sipDevicePage == null ) {
            return null;
        }

        Page<SipDeviceVO> page = new Page<SipDeviceVO>();

        page.setPages( sipDevicePage.getPages() );
        page.setRecords( convertSipDeviceVOList( sipDevicePage.getRecords() ) );
        page.setTotal( sipDevicePage.getTotal() );
        page.setSize( sipDevicePage.getSize() );
        page.setCurrent( sipDevicePage.getCurrent() );
        page.setSearchCount( sipDevicePage.isSearchCount() );
        page.setOptimizeCountSql( sipDevicePage.isOptimizeCountSql() );
        List<OrderItem> list1 = sipDevicePage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( sipDevicePage.getMaxLimit() );
        page.setCountId( sipDevicePage.getCountId() );

        return page;
    }

    @Override
    public Page<SipDevice> convertSipDevicePage(Page<SipDeviceVO> sipDeviceVOPage) {
        if ( sipDeviceVOPage == null ) {
            return null;
        }

        Page<SipDevice> page = new Page<SipDevice>();

        page.setPages( sipDeviceVOPage.getPages() );
        page.setRecords( convertSipDeviceList( sipDeviceVOPage.getRecords() ) );
        page.setTotal( sipDeviceVOPage.getTotal() );
        page.setSize( sipDeviceVOPage.getSize() );
        page.setCurrent( sipDeviceVOPage.getCurrent() );
        page.setSearchCount( sipDeviceVOPage.isSearchCount() );
        page.setOptimizeCountSql( sipDeviceVOPage.isOptimizeCountSql() );
        List<OrderItem> list1 = sipDeviceVOPage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( sipDeviceVOPage.getMaxLimit() );
        page.setCountId( sipDeviceVOPage.getCountId() );

        return page;
    }
}
