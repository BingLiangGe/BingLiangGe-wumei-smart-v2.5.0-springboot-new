package com.fastbee.sip.convert;

import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fastbee.sip.domain.SipDeviceChannel;
import com.fastbee.sip.model.vo.SipDeviceChannelVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:32+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class SipDeviceChannelConvertImpl implements SipDeviceChannelConvert {

    @Override
    public SipDeviceChannelVO convertSipDeviceChannelVO(SipDeviceChannel sipDeviceChannel) {
        if ( sipDeviceChannel == null ) {
            return null;
        }

        SipDeviceChannelVO sipDeviceChannelVO = new SipDeviceChannelVO();

        sipDeviceChannelVO.setPageNum( sipDeviceChannel.getPageNum() );
        sipDeviceChannelVO.setPageSize( sipDeviceChannel.getPageSize() );
        sipDeviceChannelVO.setId( sipDeviceChannel.getId() );
        sipDeviceChannelVO.setTenantId( sipDeviceChannel.getTenantId() );
        sipDeviceChannelVO.setTenantName( sipDeviceChannel.getTenantName() );
        sipDeviceChannelVO.setProductId( sipDeviceChannel.getProductId() );
        sipDeviceChannelVO.setProductName( sipDeviceChannel.getProductName() );
        sipDeviceChannelVO.setUserId( sipDeviceChannel.getUserId() );
        sipDeviceChannelVO.setDeviceSipId( sipDeviceChannel.getDeviceSipId() );
        sipDeviceChannelVO.setChannelSipId( sipDeviceChannel.getChannelSipId() );
        sipDeviceChannelVO.setChannelName( sipDeviceChannel.getChannelName() );
        sipDeviceChannelVO.setRegisterTime( sipDeviceChannel.getRegisterTime() );
        sipDeviceChannelVO.setDeviceType( sipDeviceChannel.getDeviceType() );
        sipDeviceChannelVO.setChannelType( sipDeviceChannel.getChannelType() );
        sipDeviceChannelVO.setCitycode( sipDeviceChannel.getCitycode() );
        sipDeviceChannelVO.setCivilcode( sipDeviceChannel.getCivilcode() );
        sipDeviceChannelVO.setManufacture( sipDeviceChannel.getManufacture() );
        sipDeviceChannelVO.setModel( sipDeviceChannel.getModel() );
        sipDeviceChannelVO.setOwner( sipDeviceChannel.getOwner() );
        sipDeviceChannelVO.setBlock( sipDeviceChannel.getBlock() );
        sipDeviceChannelVO.setAddress( sipDeviceChannel.getAddress() );
        sipDeviceChannelVO.setParentid( sipDeviceChannel.getParentid() );
        sipDeviceChannelVO.setIpaddress( sipDeviceChannel.getIpaddress() );
        sipDeviceChannelVO.setPort( sipDeviceChannel.getPort() );
        sipDeviceChannelVO.setPassword( sipDeviceChannel.getPassword() );
        sipDeviceChannelVO.setPtztype( sipDeviceChannel.getPtztype() );
        sipDeviceChannelVO.setPtztypetext( sipDeviceChannel.getPtztypetext() );
        sipDeviceChannelVO.setStatus( sipDeviceChannel.getStatus() );
        sipDeviceChannelVO.setLongitude( sipDeviceChannel.getLongitude() );
        sipDeviceChannelVO.setLatitude( sipDeviceChannel.getLatitude() );
        sipDeviceChannelVO.setStreamid( sipDeviceChannel.getStreamid() );
        sipDeviceChannelVO.setSubcount( sipDeviceChannel.getSubcount() );
        sipDeviceChannelVO.setParental( sipDeviceChannel.getParental() );
        sipDeviceChannelVO.setHasaudio( sipDeviceChannel.getHasaudio() );
        sipDeviceChannelVO.setDelFlag( sipDeviceChannel.getDelFlag() );
        sipDeviceChannelVO.setCreateBy( sipDeviceChannel.getCreateBy() );
        sipDeviceChannelVO.setCreateTime( sipDeviceChannel.getCreateTime() );
        sipDeviceChannelVO.setUpdateBy( sipDeviceChannel.getUpdateBy() );
        sipDeviceChannelVO.setUpdateTime( sipDeviceChannel.getUpdateTime() );
        sipDeviceChannelVO.setRemark( sipDeviceChannel.getRemark() );

        return sipDeviceChannelVO;
    }

    @Override
    public SipDeviceChannel convertSipDeviceChannel(SipDeviceChannelVO sipDeviceChannelVO) {
        if ( sipDeviceChannelVO == null ) {
            return null;
        }

        SipDeviceChannel sipDeviceChannel = new SipDeviceChannel();

        sipDeviceChannel.setPageNum( sipDeviceChannelVO.getPageNum() );
        sipDeviceChannel.setPageSize( sipDeviceChannelVO.getPageSize() );
        sipDeviceChannel.setId( sipDeviceChannelVO.getId() );
        sipDeviceChannel.setTenantId( sipDeviceChannelVO.getTenantId() );
        sipDeviceChannel.setTenantName( sipDeviceChannelVO.getTenantName() );
        sipDeviceChannel.setProductId( sipDeviceChannelVO.getProductId() );
        sipDeviceChannel.setProductName( sipDeviceChannelVO.getProductName() );
        sipDeviceChannel.setUserId( sipDeviceChannelVO.getUserId() );
        sipDeviceChannel.setDeviceSipId( sipDeviceChannelVO.getDeviceSipId() );
        sipDeviceChannel.setChannelSipId( sipDeviceChannelVO.getChannelSipId() );
        sipDeviceChannel.setChannelName( sipDeviceChannelVO.getChannelName() );
        sipDeviceChannel.setRegisterTime( sipDeviceChannelVO.getRegisterTime() );
        sipDeviceChannel.setDeviceType( sipDeviceChannelVO.getDeviceType() );
        sipDeviceChannel.setChannelType( sipDeviceChannelVO.getChannelType() );
        sipDeviceChannel.setCitycode( sipDeviceChannelVO.getCitycode() );
        sipDeviceChannel.setCivilcode( sipDeviceChannelVO.getCivilcode() );
        sipDeviceChannel.setManufacture( sipDeviceChannelVO.getManufacture() );
        sipDeviceChannel.setModel( sipDeviceChannelVO.getModel() );
        sipDeviceChannel.setOwner( sipDeviceChannelVO.getOwner() );
        sipDeviceChannel.setBlock( sipDeviceChannelVO.getBlock() );
        sipDeviceChannel.setAddress( sipDeviceChannelVO.getAddress() );
        sipDeviceChannel.setParentid( sipDeviceChannelVO.getParentid() );
        sipDeviceChannel.setIpaddress( sipDeviceChannelVO.getIpaddress() );
        sipDeviceChannel.setPort( sipDeviceChannelVO.getPort() );
        sipDeviceChannel.setPassword( sipDeviceChannelVO.getPassword() );
        sipDeviceChannel.setPtztype( sipDeviceChannelVO.getPtztype() );
        sipDeviceChannel.setPtztypetext( sipDeviceChannelVO.getPtztypetext() );
        sipDeviceChannel.setStatus( sipDeviceChannelVO.getStatus() );
        sipDeviceChannel.setLongitude( sipDeviceChannelVO.getLongitude() );
        sipDeviceChannel.setLatitude( sipDeviceChannelVO.getLatitude() );
        sipDeviceChannel.setStreamid( sipDeviceChannelVO.getStreamid() );
        sipDeviceChannel.setSubcount( sipDeviceChannelVO.getSubcount() );
        sipDeviceChannel.setParental( sipDeviceChannelVO.getParental() );
        sipDeviceChannel.setHasaudio( sipDeviceChannelVO.getHasaudio() );
        sipDeviceChannel.setDelFlag( sipDeviceChannelVO.getDelFlag() );
        sipDeviceChannel.setCreateBy( sipDeviceChannelVO.getCreateBy() );
        sipDeviceChannel.setCreateTime( sipDeviceChannelVO.getCreateTime() );
        sipDeviceChannel.setUpdateBy( sipDeviceChannelVO.getUpdateBy() );
        sipDeviceChannel.setUpdateTime( sipDeviceChannelVO.getUpdateTime() );
        sipDeviceChannel.setRemark( sipDeviceChannelVO.getRemark() );

        return sipDeviceChannel;
    }

    @Override
    public List<SipDeviceChannelVO> convertSipDeviceChannelVOList(List<SipDeviceChannel> sipDeviceChannelList) {
        if ( sipDeviceChannelList == null ) {
            return null;
        }

        List<SipDeviceChannelVO> list = new ArrayList<SipDeviceChannelVO>( sipDeviceChannelList.size() );
        for ( SipDeviceChannel sipDeviceChannel : sipDeviceChannelList ) {
            list.add( convertSipDeviceChannelVO( sipDeviceChannel ) );
        }

        return list;
    }

    @Override
    public List<SipDeviceChannel> convertSipDeviceChannelList(List<SipDeviceChannelVO> sipDeviceChannelVOList) {
        if ( sipDeviceChannelVOList == null ) {
            return null;
        }

        List<SipDeviceChannel> list = new ArrayList<SipDeviceChannel>( sipDeviceChannelVOList.size() );
        for ( SipDeviceChannelVO sipDeviceChannelVO : sipDeviceChannelVOList ) {
            list.add( convertSipDeviceChannel( sipDeviceChannelVO ) );
        }

        return list;
    }

    @Override
    public Page<SipDeviceChannelVO> convertSipDeviceChannelVOPage(Page<SipDeviceChannel> sipDeviceChannelPage) {
        if ( sipDeviceChannelPage == null ) {
            return null;
        }

        Page<SipDeviceChannelVO> page = new Page<SipDeviceChannelVO>();

        page.setPages( sipDeviceChannelPage.getPages() );
        page.setRecords( convertSipDeviceChannelVOList( sipDeviceChannelPage.getRecords() ) );
        page.setTotal( sipDeviceChannelPage.getTotal() );
        page.setSize( sipDeviceChannelPage.getSize() );
        page.setCurrent( sipDeviceChannelPage.getCurrent() );
        page.setSearchCount( sipDeviceChannelPage.isSearchCount() );
        page.setOptimizeCountSql( sipDeviceChannelPage.isOptimizeCountSql() );
        List<OrderItem> list1 = sipDeviceChannelPage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( sipDeviceChannelPage.getMaxLimit() );
        page.setCountId( sipDeviceChannelPage.getCountId() );

        return page;
    }

    @Override
    public Page<SipDeviceChannel> convertSipDeviceChannelPage(Page<SipDeviceChannelVO> sipDeviceChannelVOPage) {
        if ( sipDeviceChannelVOPage == null ) {
            return null;
        }

        Page<SipDeviceChannel> page = new Page<SipDeviceChannel>();

        page.setPages( sipDeviceChannelVOPage.getPages() );
        page.setRecords( convertSipDeviceChannelList( sipDeviceChannelVOPage.getRecords() ) );
        page.setTotal( sipDeviceChannelVOPage.getTotal() );
        page.setSize( sipDeviceChannelVOPage.getSize() );
        page.setCurrent( sipDeviceChannelVOPage.getCurrent() );
        page.setSearchCount( sipDeviceChannelVOPage.isSearchCount() );
        page.setOptimizeCountSql( sipDeviceChannelVOPage.isOptimizeCountSql() );
        List<OrderItem> list1 = sipDeviceChannelVOPage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( sipDeviceChannelVOPage.getMaxLimit() );
        page.setCountId( sipDeviceChannelVOPage.getCountId() );

        return page;
    }
}
