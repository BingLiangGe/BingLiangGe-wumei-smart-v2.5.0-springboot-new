package com.fastbee.iot.convert;

import com.fastbee.iot.domain.SimulateLog;
import com.fastbee.iot.model.vo.SimulateLogVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:21+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class SimulateLogConvertImpl implements SimulateLogConvert {

    @Override
    public SimulateLogVO convertSimulateLogVO(SimulateLog simulateLog) {
        if ( simulateLog == null ) {
            return null;
        }

        SimulateLogVO simulateLogVO = new SimulateLogVO();

        simulateLogVO.setLogId( simulateLog.getLogId() );
        simulateLogVO.setSendData( simulateLog.getSendData() );
        simulateLogVO.setCallbackData( simulateLog.getCallbackData() );
        simulateLogVO.setDeviceId( simulateLog.getDeviceId() );
        simulateLogVO.setDeviceName( simulateLog.getDeviceName() );
        simulateLogVO.setSerialNumber( simulateLog.getSerialNumber() );
        simulateLogVO.setCreateBy( simulateLog.getCreateBy() );
        simulateLogVO.setCreateTime( simulateLog.getCreateTime() );
        simulateLogVO.setRemark( simulateLog.getRemark() );

        return simulateLogVO;
    }

    @Override
    public SimulateLog convertSimulateLog(SimulateLogVO simulateLogVO) {
        if ( simulateLogVO == null ) {
            return null;
        }

        SimulateLog simulateLog = new SimulateLog();

        simulateLog.setLogId( simulateLogVO.getLogId() );
        simulateLog.setSendData( simulateLogVO.getSendData() );
        simulateLog.setCallbackData( simulateLogVO.getCallbackData() );
        simulateLog.setDeviceId( simulateLogVO.getDeviceId() );
        simulateLog.setDeviceName( simulateLogVO.getDeviceName() );
        simulateLog.setSerialNumber( simulateLogVO.getSerialNumber() );
        simulateLog.setCreateBy( simulateLogVO.getCreateBy() );
        simulateLog.setCreateTime( simulateLogVO.getCreateTime() );
        simulateLog.setRemark( simulateLogVO.getRemark() );

        return simulateLog;
    }

    @Override
    public List<SimulateLogVO> convertSimulateLogVOList(List<SimulateLog> simulateLogList) {
        if ( simulateLogList == null ) {
            return null;
        }

        List<SimulateLogVO> list = new ArrayList<SimulateLogVO>( simulateLogList.size() );
        for ( SimulateLog simulateLog : simulateLogList ) {
            list.add( convertSimulateLogVO( simulateLog ) );
        }

        return list;
    }

    @Override
    public List<SimulateLog> convertSimulateLogList(List<SimulateLogVO> simulateLogVOList) {
        if ( simulateLogVOList == null ) {
            return null;
        }

        List<SimulateLog> list = new ArrayList<SimulateLog>( simulateLogVOList.size() );
        for ( SimulateLogVO simulateLogVO : simulateLogVOList ) {
            list.add( convertSimulateLog( simulateLogVO ) );
        }

        return list;
    }
}
