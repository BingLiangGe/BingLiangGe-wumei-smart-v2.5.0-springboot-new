package com.fastbee.iot.convert;

import com.fastbee.iot.domain.DeviceUser;
import com.fastbee.iot.model.vo.DeviceUserVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:22+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class DeviceUserConvertImpl implements DeviceUserConvert {

    @Override
    public DeviceUserVO convertDeviceUserVO(DeviceUser deviceUser) {
        if ( deviceUser == null ) {
            return null;
        }

        DeviceUserVO deviceUserVO = new DeviceUserVO();

        deviceUserVO.setDeviceId( deviceUser.getDeviceId() );
        deviceUserVO.setUserId( deviceUser.getUserId() );
        deviceUserVO.setPhonenumber( deviceUser.getPhonenumber() );
        deviceUserVO.setDelFlag( deviceUser.getDelFlag() );
        deviceUserVO.setCreateBy( deviceUser.getCreateBy() );
        deviceUserVO.setCreateTime( deviceUser.getCreateTime() );
        deviceUserVO.setUpdateBy( deviceUser.getUpdateBy() );
        deviceUserVO.setUpdateTime( deviceUser.getUpdateTime() );
        deviceUserVO.setRemark( deviceUser.getRemark() );

        return deviceUserVO;
    }

    @Override
    public DeviceUser convertDeviceUser(DeviceUserVO deviceUserVO) {
        if ( deviceUserVO == null ) {
            return null;
        }

        DeviceUser deviceUser = new DeviceUser();

        deviceUser.setCreateBy( deviceUserVO.getCreateBy() );
        deviceUser.setCreateTime( deviceUserVO.getCreateTime() );
        deviceUser.setUpdateBy( deviceUserVO.getUpdateBy() );
        deviceUser.setUpdateTime( deviceUserVO.getUpdateTime() );
        deviceUser.setRemark( deviceUserVO.getRemark() );
        deviceUser.setDeviceId( deviceUserVO.getDeviceId() );
        deviceUser.setUserId( deviceUserVO.getUserId() );
        deviceUser.setPhonenumber( deviceUserVO.getPhonenumber() );
        deviceUser.setDelFlag( deviceUserVO.getDelFlag() );

        return deviceUser;
    }

    @Override
    public List<DeviceUserVO> convertDeviceUserVOList(List<DeviceUser> deviceUserList) {
        if ( deviceUserList == null ) {
            return null;
        }

        List<DeviceUserVO> list = new ArrayList<DeviceUserVO>( deviceUserList.size() );
        for ( DeviceUser deviceUser : deviceUserList ) {
            list.add( convertDeviceUserVO( deviceUser ) );
        }

        return list;
    }

    @Override
    public List<DeviceUser> convertDeviceUserList(List<DeviceUserVO> deviceUserVOList) {
        if ( deviceUserVOList == null ) {
            return null;
        }

        List<DeviceUser> list = new ArrayList<DeviceUser>( deviceUserVOList.size() );
        for ( DeviceUserVO deviceUserVO : deviceUserVOList ) {
            list.add( convertDeviceUser( deviceUserVO ) );
        }

        return list;
    }
}
