package com.fastbee.iot.convert;

import com.fastbee.iot.domain.SubGateway;
import com.fastbee.iot.model.vo.SubGatewayVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:22+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class SubGatewayConvertImpl implements SubGatewayConvert {

    @Override
    public SubGatewayVO convertSubGatewayVO(SubGateway subGateway) {
        if ( subGateway == null ) {
            return null;
        }

        SubGatewayVO subGatewayVO = new SubGatewayVO();

        subGatewayVO.setId( subGateway.getId() );
        subGatewayVO.setGwDeviceId( subGateway.getGwDeviceId() );
        subGatewayVO.setSubDeviceId( subGateway.getSubDeviceId() );
        subGatewayVO.setSlaveId( subGateway.getSlaveId() );
        subGatewayVO.setCreateBy( subGateway.getCreateBy() );
        subGatewayVO.setCreateTime( subGateway.getCreateTime() );
        subGatewayVO.setUpdateBy( subGateway.getUpdateBy() );
        subGatewayVO.setUpdateTime( subGateway.getUpdateTime() );
        subGatewayVO.setRemark( subGateway.getRemark() );

        return subGatewayVO;
    }

    @Override
    public SubGateway convertSubGateway(SubGatewayVO subGatewayVO) {
        if ( subGatewayVO == null ) {
            return null;
        }

        SubGateway subGateway = new SubGateway();

        subGateway.setCreateBy( subGatewayVO.getCreateBy() );
        subGateway.setCreateTime( subGatewayVO.getCreateTime() );
        subGateway.setUpdateBy( subGatewayVO.getUpdateBy() );
        subGateway.setUpdateTime( subGatewayVO.getUpdateTime() );
        subGateway.setRemark( subGatewayVO.getRemark() );
        subGateway.setId( subGatewayVO.getId() );
        subGateway.setGwDeviceId( subGatewayVO.getGwDeviceId() );
        subGateway.setSubDeviceId( subGatewayVO.getSubDeviceId() );
        subGateway.setSlaveId( subGatewayVO.getSlaveId() );

        return subGateway;
    }

    @Override
    public List<SubGatewayVO> convertSubGatewayVOList(List<SubGateway> subGatewayList) {
        if ( subGatewayList == null ) {
            return null;
        }

        List<SubGatewayVO> list = new ArrayList<SubGatewayVO>( subGatewayList.size() );
        for ( SubGateway subGateway : subGatewayList ) {
            list.add( convertSubGatewayVO( subGateway ) );
        }

        return list;
    }

    @Override
    public List<SubGateway> convertSubGatewayList(List<SubGatewayVO> subGatewayVOList) {
        if ( subGatewayVOList == null ) {
            return null;
        }

        List<SubGateway> list = new ArrayList<SubGateway>( subGatewayVOList.size() );
        for ( SubGatewayVO subGatewayVO : subGatewayVOList ) {
            list.add( convertSubGateway( subGatewayVO ) );
        }

        return list;
    }
}
