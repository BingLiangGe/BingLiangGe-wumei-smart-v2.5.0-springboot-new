package com.fastbee.iot.convert;

import com.fastbee.iot.domain.DeviceJob;
import com.fastbee.iot.model.vo.DeviceJobVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:22+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class DeviceJobConvertImpl implements DeviceJobConvert {

    @Override
    public DeviceJobVO convertDeviceJobVO(DeviceJob deviceJob) {
        if ( deviceJob == null ) {
            return null;
        }

        DeviceJobVO deviceJobVO = new DeviceJobVO();

        deviceJobVO.setJobId( deviceJob.getJobId() );
        deviceJobVO.setJobName( deviceJob.getJobName() );
        deviceJobVO.setJobGroup( deviceJob.getJobGroup() );
        deviceJobVO.setCronExpression( deviceJob.getCronExpression() );
        deviceJobVO.setMisfirePolicy( deviceJob.getMisfirePolicy() );
        deviceJobVO.setConcurrent( deviceJob.getConcurrent() );
        deviceJobVO.setStatus( deviceJob.getStatus() );
        deviceJobVO.setCreateBy( deviceJob.getCreateBy() );
        deviceJobVO.setCreateTime( deviceJob.getCreateTime() );
        deviceJobVO.setUpdateBy( deviceJob.getUpdateBy() );
        deviceJobVO.setUpdateTime( deviceJob.getUpdateTime() );
        deviceJobVO.setRemark( deviceJob.getRemark() );
        deviceJobVO.setDeviceId( deviceJob.getDeviceId() );
        deviceJobVO.setSerialNumber( deviceJob.getSerialNumber() );
        deviceJobVO.setDeviceName( deviceJob.getDeviceName() );
        deviceJobVO.setIsAdvance( deviceJob.getIsAdvance() );
        deviceJobVO.setActions( deviceJob.getActions() );
        deviceJobVO.setJobType( deviceJob.getJobType() );
        deviceJobVO.setProductId( deviceJob.getProductId() );
        deviceJobVO.setProductName( deviceJob.getProductName() );
        deviceJobVO.setSceneId( deviceJob.getSceneId() );
        deviceJobVO.setAlertId( deviceJob.getAlertId() );
        deviceJobVO.setAlertTrigger( deviceJob.getAlertTrigger() );
        deviceJobVO.setDatasourceId( deviceJob.getDatasourceId() );

        return deviceJobVO;
    }

    @Override
    public DeviceJob convertDeviceJob(DeviceJobVO deviceJobVO) {
        if ( deviceJobVO == null ) {
            return null;
        }

        DeviceJob deviceJob = new DeviceJob();

        deviceJob.setCreateBy( deviceJobVO.getCreateBy() );
        deviceJob.setCreateTime( deviceJobVO.getCreateTime() );
        deviceJob.setUpdateBy( deviceJobVO.getUpdateBy() );
        deviceJob.setUpdateTime( deviceJobVO.getUpdateTime() );
        deviceJob.setRemark( deviceJobVO.getRemark() );
        deviceJob.setDatasourceId( deviceJobVO.getDatasourceId() );
        deviceJob.setAlertTrigger( deviceJobVO.getAlertTrigger() );
        deviceJob.setSerialNumber( deviceJobVO.getSerialNumber() );
        deviceJob.setIsAdvance( deviceJobVO.getIsAdvance() );
        deviceJob.setJobType( deviceJobVO.getJobType() );
        deviceJob.setProductId( deviceJobVO.getProductId() );
        deviceJob.setProductName( deviceJobVO.getProductName() );
        deviceJob.setSceneId( deviceJobVO.getSceneId() );
        deviceJob.setAlertId( deviceJobVO.getAlertId() );
        deviceJob.setJobId( deviceJobVO.getJobId() );
        deviceJob.setJobName( deviceJobVO.getJobName() );
        deviceJob.setJobGroup( deviceJobVO.getJobGroup() );
        deviceJob.setDeviceId( deviceJobVO.getDeviceId() );
        deviceJob.setDeviceName( deviceJobVO.getDeviceName() );
        deviceJob.setActions( deviceJobVO.getActions() );
        deviceJob.setCronExpression( deviceJobVO.getCronExpression() );
        deviceJob.setMisfirePolicy( deviceJobVO.getMisfirePolicy() );
        deviceJob.setConcurrent( deviceJobVO.getConcurrent() );
        deviceJob.setStatus( deviceJobVO.getStatus() );

        return deviceJob;
    }

    @Override
    public List<DeviceJobVO> convertDeviceJobVOList(List<DeviceJob> deviceJobList) {
        if ( deviceJobList == null ) {
            return null;
        }

        List<DeviceJobVO> list = new ArrayList<DeviceJobVO>( deviceJobList.size() );
        for ( DeviceJob deviceJob : deviceJobList ) {
            list.add( convertDeviceJobVO( deviceJob ) );
        }

        return list;
    }

    @Override
    public List<DeviceJob> convertDeviceJobList(List<DeviceJobVO> deviceJobVOList) {
        if ( deviceJobVOList == null ) {
            return null;
        }

        List<DeviceJob> list = new ArrayList<DeviceJob>( deviceJobVOList.size() );
        for ( DeviceJobVO deviceJobVO : deviceJobVOList ) {
            list.add( convertDeviceJob( deviceJobVO ) );
        }

        return list;
    }
}
