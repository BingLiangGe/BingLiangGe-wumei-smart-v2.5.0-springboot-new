package com.fastbee.iot.convert;

import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fastbee.iot.domain.Bridge;
import com.fastbee.iot.model.vo.BridgeVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:22+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class BridgeConvertImpl implements BridgeConvert {

    @Override
    public BridgeVO convertBridgeVO(Bridge bridge) {
        if ( bridge == null ) {
            return null;
        }

        BridgeVO bridgeVO = new BridgeVO();

        bridgeVO.setId( bridge.getId() );
        bridgeVO.setConfigJson( bridge.getConfigJson() );
        bridgeVO.setName( bridge.getName() );
        bridgeVO.setEnable( bridge.getEnable() );
        bridgeVO.setStatus( bridge.getStatus() );
        if ( bridge.getType() != null ) {
            bridgeVO.setType( bridge.getType().intValue() );
        }
        if ( bridge.getDirection() != null ) {
            bridgeVO.setDirection( bridge.getDirection().intValue() );
        }
        bridgeVO.setRoute( bridge.getRoute() );
        bridgeVO.setDelFlag( bridge.getDelFlag() );
        bridgeVO.setCreateBy( bridge.getCreateBy() );
        bridgeVO.setCreateTime( bridge.getCreateTime() );
        bridgeVO.setUpdateBy( bridge.getUpdateBy() );
        bridgeVO.setUpdateTime( bridge.getUpdateTime() );
        bridgeVO.setRemark( bridge.getRemark() );

        return bridgeVO;
    }

    @Override
    public Bridge convertBridge(BridgeVO bridgeVO) {
        if ( bridgeVO == null ) {
            return null;
        }

        Bridge bridge = new Bridge();

        bridge.setId( bridgeVO.getId() );
        bridge.setConfigJson( bridgeVO.getConfigJson() );
        bridge.setName( bridgeVO.getName() );
        bridge.setEnable( bridgeVO.getEnable() );
        bridge.setStatus( bridgeVO.getStatus() );
        if ( bridgeVO.getType() != null ) {
            bridge.setType( bridgeVO.getType().longValue() );
        }
        if ( bridgeVO.getDirection() != null ) {
            bridge.setDirection( bridgeVO.getDirection().longValue() );
        }
        bridge.setRoute( bridgeVO.getRoute() );
        bridge.setDelFlag( bridgeVO.getDelFlag() );
        bridge.setCreateBy( bridgeVO.getCreateBy() );
        bridge.setCreateTime( bridgeVO.getCreateTime() );
        bridge.setUpdateBy( bridgeVO.getUpdateBy() );
        bridge.setUpdateTime( bridgeVO.getUpdateTime() );
        bridge.setRemark( bridgeVO.getRemark() );

        return bridge;
    }

    @Override
    public List<BridgeVO> convertBridgeVOList(List<Bridge> bridgeList) {
        if ( bridgeList == null ) {
            return null;
        }

        List<BridgeVO> list = new ArrayList<BridgeVO>( bridgeList.size() );
        for ( Bridge bridge : bridgeList ) {
            list.add( convertBridgeVO( bridge ) );
        }

        return list;
    }

    @Override
    public List<Bridge> convertBridgeList(List<BridgeVO> bridgeVOList) {
        if ( bridgeVOList == null ) {
            return null;
        }

        List<Bridge> list = new ArrayList<Bridge>( bridgeVOList.size() );
        for ( BridgeVO bridgeVO : bridgeVOList ) {
            list.add( convertBridge( bridgeVO ) );
        }

        return list;
    }

    @Override
    public Page<BridgeVO> convertBridgeVOPage(Page<Bridge> bridgePage) {
        if ( bridgePage == null ) {
            return null;
        }

        Page<BridgeVO> page = new Page<BridgeVO>();

        page.setPages( bridgePage.getPages() );
        page.setRecords( convertBridgeVOList( bridgePage.getRecords() ) );
        page.setTotal( bridgePage.getTotal() );
        page.setSize( bridgePage.getSize() );
        page.setCurrent( bridgePage.getCurrent() );
        page.setSearchCount( bridgePage.isSearchCount() );
        page.setOptimizeCountSql( bridgePage.isOptimizeCountSql() );
        List<OrderItem> list1 = bridgePage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( bridgePage.getMaxLimit() );
        page.setCountId( bridgePage.getCountId() );

        return page;
    }

    @Override
    public Page<Bridge> convertBridgePage(Page<BridgeVO> bridgeVOPage) {
        if ( bridgeVOPage == null ) {
            return null;
        }

        Page<Bridge> page = new Page<Bridge>();

        page.setPages( bridgeVOPage.getPages() );
        page.setRecords( convertBridgeList( bridgeVOPage.getRecords() ) );
        page.setTotal( bridgeVOPage.getTotal() );
        page.setSize( bridgeVOPage.getSize() );
        page.setCurrent( bridgeVOPage.getCurrent() );
        page.setSearchCount( bridgeVOPage.isSearchCount() );
        page.setOptimizeCountSql( bridgeVOPage.isOptimizeCountSql() );
        List<OrderItem> list1 = bridgeVOPage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( bridgeVOPage.getMaxLimit() );
        page.setCountId( bridgeVOPage.getCountId() );

        return page;
    }
}
