package com.fastbee.iot.convert;

import com.fastbee.iot.domain.SipRelation;
import com.fastbee.iot.model.vo.SipRelationVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:22+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class SipRelationConvertImpl implements SipRelationConvert {

    @Override
    public SipRelationVO convertSipRelationVO(SipRelation sipRelation) {
        if ( sipRelation == null ) {
            return null;
        }

        SipRelationVO sipRelationVO = new SipRelationVO();

        sipRelationVO.setId( sipRelation.getId() );
        sipRelationVO.setChannelId( sipRelation.getChannelId() );
        sipRelationVO.setReDeviceId( sipRelation.getReDeviceId() );
        sipRelationVO.setReSceneModelId( sipRelation.getReSceneModelId() );
        sipRelationVO.setCreateBy( sipRelation.getCreateBy() );
        sipRelationVO.setCreateTime( sipRelation.getCreateTime() );
        sipRelationVO.setUpdateBy( sipRelation.getUpdateBy() );
        sipRelationVO.setUpdateTime( sipRelation.getUpdateTime() );
        sipRelationVO.setRemark( sipRelation.getRemark() );

        return sipRelationVO;
    }

    @Override
    public SipRelation convertSipRelation(SipRelationVO sipRelationVO) {
        if ( sipRelationVO == null ) {
            return null;
        }

        SipRelation sipRelation = new SipRelation();

        sipRelation.setCreateBy( sipRelationVO.getCreateBy() );
        sipRelation.setCreateTime( sipRelationVO.getCreateTime() );
        sipRelation.setUpdateBy( sipRelationVO.getUpdateBy() );
        sipRelation.setUpdateTime( sipRelationVO.getUpdateTime() );
        sipRelation.setRemark( sipRelationVO.getRemark() );
        sipRelation.setId( sipRelationVO.getId() );
        sipRelation.setChannelId( sipRelationVO.getChannelId() );
        sipRelation.setReDeviceId( sipRelationVO.getReDeviceId() );
        sipRelation.setReSceneModelId( sipRelationVO.getReSceneModelId() );

        return sipRelation;
    }

    @Override
    public List<SipRelationVO> convertSipRelationVOList(List<SipRelation> sipRelationList) {
        if ( sipRelationList == null ) {
            return null;
        }

        List<SipRelationVO> list = new ArrayList<SipRelationVO>( sipRelationList.size() );
        for ( SipRelation sipRelation : sipRelationList ) {
            list.add( convertSipRelationVO( sipRelation ) );
        }

        return list;
    }

    @Override
    public List<SipRelation> convertSipRelationList(List<SipRelationVO> sipRelationVOList) {
        if ( sipRelationVOList == null ) {
            return null;
        }

        List<SipRelation> list = new ArrayList<SipRelation>( sipRelationVOList.size() );
        for ( SipRelationVO sipRelationVO : sipRelationVOList ) {
            list.add( convertSipRelation( sipRelationVO ) );
        }

        return list;
    }
}
