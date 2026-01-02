package com.fastbee.sip.convert;

import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fastbee.sip.domain.MediaServer;
import com.fastbee.sip.model.vo.MediaServerVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:32+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class MediaServerConvertImpl implements MediaServerConvert {

    @Override
    public MediaServerVO convertMediaServerVO(MediaServer mediaServer) {
        if ( mediaServer == null ) {
            return null;
        }

        MediaServerVO mediaServerVO = new MediaServerVO();

        mediaServerVO.setId( mediaServer.getId() );
        mediaServerVO.setServerId( mediaServer.getServerId() );
        mediaServerVO.setTenantId( mediaServer.getTenantId() );
        mediaServerVO.setTenantName( mediaServer.getTenantName() );
        if ( mediaServer.getEnabled() != null ) {
            mediaServerVO.setEnabled( mediaServer.getEnabled().intValue() );
        }
        mediaServerVO.setProtocol( mediaServer.getProtocol() );
        mediaServerVO.setIp( mediaServer.getIp() );
        mediaServerVO.setDomainAlias( mediaServer.getDomainAlias() );
        mediaServerVO.setHookurl( mediaServer.getHookurl() );
        mediaServerVO.setSecret( mediaServer.getSecret() );
        mediaServerVO.setPortHttp( mediaServer.getPortHttp() );
        mediaServerVO.setPortHttps( mediaServer.getPortHttps() );
        mediaServerVO.setPortRtmp( mediaServer.getPortRtmp() );
        mediaServerVO.setPortRtsp( mediaServer.getPortRtsp() );
        mediaServerVO.setRtpProxyPort( mediaServer.getRtpProxyPort() );
        if ( mediaServer.getRtpEnable() != null ) {
            mediaServerVO.setRtpEnable( mediaServer.getRtpEnable().intValue() );
        }
        mediaServerVO.setRtpPortRange( mediaServer.getRtpPortRange() );
        mediaServerVO.setRecordPort( mediaServer.getRecordPort() );
        if ( mediaServer.getAutoConfig() != null ) {
            mediaServerVO.setAutoConfig( mediaServer.getAutoConfig().intValue() );
        }
        if ( mediaServer.getStatus() != null ) {
            mediaServerVO.setStatus( mediaServer.getStatus().intValue() );
        }
        mediaServerVO.setDelFlag( mediaServer.getDelFlag() );
        mediaServerVO.setCreateBy( mediaServer.getCreateBy() );
        mediaServerVO.setCreateTime( mediaServer.getCreateTime() );
        mediaServerVO.setUpdateBy( mediaServer.getUpdateBy() );
        mediaServerVO.setUpdateTime( mediaServer.getUpdateTime() );
        mediaServerVO.setRemark( mediaServer.getRemark() );
        mediaServerVO.setPortWs( mediaServer.getPortWs() );

        return mediaServerVO;
    }

    @Override
    public MediaServer convertMediaServer(MediaServerVO mediaServerVO) {
        if ( mediaServerVO == null ) {
            return null;
        }

        MediaServer mediaServer = new MediaServer();

        mediaServer.setCreateBy( mediaServerVO.getCreateBy() );
        mediaServer.setCreateTime( mediaServerVO.getCreateTime() );
        mediaServer.setUpdateBy( mediaServerVO.getUpdateBy() );
        mediaServer.setUpdateTime( mediaServerVO.getUpdateTime() );
        mediaServer.setId( mediaServerVO.getId() );
        mediaServer.setServerId( mediaServerVO.getServerId() );
        mediaServer.setTenantId( mediaServerVO.getTenantId() );
        mediaServer.setTenantName( mediaServerVO.getTenantName() );
        if ( mediaServerVO.getEnabled() != null ) {
            mediaServer.setEnabled( mediaServerVO.getEnabled().longValue() );
        }
        mediaServer.setProtocol( mediaServerVO.getProtocol() );
        mediaServer.setIp( mediaServerVO.getIp() );
        mediaServer.setDomainAlias( mediaServerVO.getDomainAlias() );
        mediaServer.setHookurl( mediaServerVO.getHookurl() );
        mediaServer.setSecret( mediaServerVO.getSecret() );
        mediaServer.setPortHttp( mediaServerVO.getPortHttp() );
        mediaServer.setPortHttps( mediaServerVO.getPortHttps() );
        mediaServer.setPortRtmp( mediaServerVO.getPortRtmp() );
        mediaServer.setPortRtsp( mediaServerVO.getPortRtsp() );
        mediaServer.setRtpProxyPort( mediaServerVO.getRtpProxyPort() );
        if ( mediaServerVO.getRtpEnable() != null ) {
            mediaServer.setRtpEnable( mediaServerVO.getRtpEnable().longValue() );
        }
        mediaServer.setRtpPortRange( mediaServerVO.getRtpPortRange() );
        mediaServer.setRecordPort( mediaServerVO.getRecordPort() );
        if ( mediaServerVO.getAutoConfig() != null ) {
            mediaServer.setAutoConfig( mediaServerVO.getAutoConfig().longValue() );
        }
        if ( mediaServerVO.getStatus() != null ) {
            mediaServer.setStatus( mediaServerVO.getStatus().longValue() );
        }
        mediaServer.setDelFlag( mediaServerVO.getDelFlag() );
        mediaServer.setRemark( mediaServerVO.getRemark() );
        mediaServer.setPortWs( mediaServerVO.getPortWs() );

        return mediaServer;
    }

    @Override
    public List<MediaServerVO> convertMediaServerVOList(List<MediaServer> mediaServerList) {
        if ( mediaServerList == null ) {
            return null;
        }

        List<MediaServerVO> list = new ArrayList<MediaServerVO>( mediaServerList.size() );
        for ( MediaServer mediaServer : mediaServerList ) {
            list.add( convertMediaServerVO( mediaServer ) );
        }

        return list;
    }

    @Override
    public List<MediaServer> convertMediaServerList(List<MediaServerVO> mediaServerVOList) {
        if ( mediaServerVOList == null ) {
            return null;
        }

        List<MediaServer> list = new ArrayList<MediaServer>( mediaServerVOList.size() );
        for ( MediaServerVO mediaServerVO : mediaServerVOList ) {
            list.add( convertMediaServer( mediaServerVO ) );
        }

        return list;
    }

    @Override
    public Page<MediaServerVO> convertMediaServerVOPage(Page<MediaServer> mediaServerPage) {
        if ( mediaServerPage == null ) {
            return null;
        }

        Page<MediaServerVO> page = new Page<MediaServerVO>();

        page.setPages( mediaServerPage.getPages() );
        page.setRecords( convertMediaServerVOList( mediaServerPage.getRecords() ) );
        page.setTotal( mediaServerPage.getTotal() );
        page.setSize( mediaServerPage.getSize() );
        page.setCurrent( mediaServerPage.getCurrent() );
        page.setSearchCount( mediaServerPage.isSearchCount() );
        page.setOptimizeCountSql( mediaServerPage.isOptimizeCountSql() );
        List<OrderItem> list1 = mediaServerPage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( mediaServerPage.getMaxLimit() );
        page.setCountId( mediaServerPage.getCountId() );

        return page;
    }

    @Override
    public Page<MediaServer> convertMediaServerPage(Page<MediaServerVO> mediaServerVOPage) {
        if ( mediaServerVOPage == null ) {
            return null;
        }

        Page<MediaServer> page = new Page<MediaServer>();

        page.setPages( mediaServerVOPage.getPages() );
        page.setRecords( convertMediaServerList( mediaServerVOPage.getRecords() ) );
        page.setTotal( mediaServerVOPage.getTotal() );
        page.setSize( mediaServerVOPage.getSize() );
        page.setCurrent( mediaServerVOPage.getCurrent() );
        page.setSearchCount( mediaServerVOPage.isSearchCount() );
        page.setOptimizeCountSql( mediaServerVOPage.isOptimizeCountSql() );
        List<OrderItem> list1 = mediaServerVOPage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( mediaServerVOPage.getMaxLimit() );
        page.setCountId( mediaServerVOPage.getCountId() );

        return page;
    }
}
