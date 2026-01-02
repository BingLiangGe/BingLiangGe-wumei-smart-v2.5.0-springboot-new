package com.fastbee.iot.convert;

import com.fastbee.iot.domain.DeviceShare;
import com.fastbee.iot.model.vo.DeviceShareVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:22+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class DeviceShareConvertImpl implements DeviceShareConvert {

    @Override
    public DeviceShareVO convertDeviceShareVO(DeviceShare deviceShare) {
        if ( deviceShare == null ) {
            return null;
        }

        DeviceShareVO deviceShareVO = new DeviceShareVO();

        deviceShareVO.setDeviceId( deviceShare.getDeviceId() );
        deviceShareVO.setUserId( deviceShare.getUserId() );
        deviceShareVO.setPhonenumber( deviceShare.getPhonenumber() );
        deviceShareVO.setPerms( deviceShare.getPerms() );
        deviceShareVO.setDelFlag( deviceShare.getDelFlag() );
        deviceShareVO.setCreateBy( deviceShare.getCreateBy() );
        deviceShareVO.setCreateTime( deviceShare.getCreateTime() );
        deviceShareVO.setUpdateBy( deviceShare.getUpdateBy() );
        deviceShareVO.setUpdateTime( deviceShare.getUpdateTime() );
        deviceShareVO.setRemark( deviceShare.getRemark() );

        return deviceShareVO;
    }

    @Override
    public DeviceShare convertDeviceShare(DeviceShareVO deviceShareVO) {
        if ( deviceShareVO == null ) {
            return null;
        }

        DeviceShare deviceShare = new DeviceShare();

        deviceShare.setCreateBy( deviceShareVO.getCreateBy() );
        deviceShare.setCreateTime( deviceShareVO.getCreateTime() );
        deviceShare.setUpdateBy( deviceShareVO.getUpdateBy() );
        deviceShare.setUpdateTime( deviceShareVO.getUpdateTime() );
        deviceShare.setRemark( deviceShareVO.getRemark() );
        deviceShare.setDeviceId( deviceShareVO.getDeviceId() );
        deviceShare.setUserId( deviceShareVO.getUserId() );
        deviceShare.setPhonenumber( deviceShareVO.getPhonenumber() );
        deviceShare.setPerms( deviceShareVO.getPerms() );
        deviceShare.setDelFlag( deviceShareVO.getDelFlag() );

        return deviceShare;
    }

    @Override
    public List<DeviceShareVO> convertDeviceShareVOList(List<DeviceShare> deviceShareList) {
        if ( deviceShareList == null ) {
            return null;
        }

        List<DeviceShareVO> list = new ArrayList<DeviceShareVO>( deviceShareList.size() );
        for ( DeviceShare deviceShare : deviceShareList ) {
            list.add( convertDeviceShareVO( deviceShare ) );
        }

        return list;
    }

    @Override
    public List<DeviceShare> convertDeviceShareList(List<DeviceShareVO> deviceShareVOList) {
        if ( deviceShareVOList == null ) {
            return null;
        }

        List<DeviceShare> list = new ArrayList<DeviceShare>( deviceShareVOList.size() );
        for ( DeviceShareVO deviceShareVO : deviceShareVOList ) {
            list.add( convertDeviceShare( deviceShareVO ) );
        }

        return list;
    }
}
