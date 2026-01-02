package com.fastbee.iot.convert;

import com.fastbee.iot.domain.EventLog;
import com.fastbee.iot.model.vo.EventLogVO;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:21+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class EventLogConvertImpl implements EventLogConvert {

    @Override
    public EventLogVO convertEventLogVO(EventLog eventLog) {
        if ( eventLog == null ) {
            return null;
        }

        EventLogVO eventLogVO = new EventLogVO();

        eventLogVO.setLogId( eventLog.getLogId() );
        eventLogVO.setIdentify( eventLog.getIdentify() );
        eventLogVO.setModelName( eventLog.getModelName() );
        eventLogVO.setLogType( eventLog.getLogType() );
        eventLogVO.setLogValue( eventLog.getLogValue() );
        eventLogVO.setDeviceId( eventLog.getDeviceId() );
        eventLogVO.setDeviceName( eventLog.getDeviceName() );
        eventLogVO.setSerialNumber( eventLog.getSerialNumber() );
        eventLogVO.setIsMonitor( eventLog.getIsMonitor() );
        eventLogVO.setMode( eventLog.getMode() );
        eventLogVO.setUserId( eventLog.getUserId() );
        eventLogVO.setUserName( eventLog.getUserName() );
        eventLogVO.setTenantId( eventLog.getTenantId() );
        eventLogVO.setTenantName( eventLog.getTenantName() );
        eventLogVO.setCreateBy( eventLog.getCreateBy() );
        eventLogVO.setCreateTime( eventLog.getCreateTime() );
        eventLogVO.setRemark( eventLog.getRemark() );
        Map<String, Object> map = eventLog.getParams();
        if ( map != null ) {
            eventLogVO.setParams( new LinkedHashMap<String, Object>( map ) );
        }

        return eventLogVO;
    }

    @Override
    public EventLog convertEventLog(EventLogVO eventLogVO) {
        if ( eventLogVO == null ) {
            return null;
        }

        EventLog eventLog = new EventLog();

        eventLog.setLogId( eventLogVO.getLogId() );
        eventLog.setIdentify( eventLogVO.getIdentify() );
        eventLog.setModelName( eventLogVO.getModelName() );
        eventLog.setLogType( eventLogVO.getLogType() );
        eventLog.setLogValue( eventLogVO.getLogValue() );
        eventLog.setDeviceId( eventLogVO.getDeviceId() );
        eventLog.setDeviceName( eventLogVO.getDeviceName() );
        eventLog.setSerialNumber( eventLogVO.getSerialNumber() );
        eventLog.setIsMonitor( eventLogVO.getIsMonitor() );
        eventLog.setMode( eventLogVO.getMode() );
        eventLog.setUserId( eventLogVO.getUserId() );
        eventLog.setUserName( eventLogVO.getUserName() );
        eventLog.setTenantId( eventLogVO.getTenantId() );
        eventLog.setTenantName( eventLogVO.getTenantName() );
        eventLog.setCreateBy( eventLogVO.getCreateBy() );
        eventLog.setCreateTime( eventLogVO.getCreateTime() );
        eventLog.setRemark( eventLogVO.getRemark() );
        Map<String, Object> map = eventLogVO.getParams();
        if ( map != null ) {
            eventLog.setParams( new LinkedHashMap<String, Object>( map ) );
        }

        return eventLog;
    }

    @Override
    public List<EventLogVO> convertEventLogVOList(List<EventLog> eventLogList) {
        if ( eventLogList == null ) {
            return null;
        }

        List<EventLogVO> list = new ArrayList<EventLogVO>( eventLogList.size() );
        for ( EventLog eventLog : eventLogList ) {
            list.add( convertEventLogVO( eventLog ) );
        }

        return list;
    }

    @Override
    public List<EventLog> convertEventLogList(List<EventLogVO> eventLogVOList) {
        if ( eventLogVOList == null ) {
            return null;
        }

        List<EventLog> list = new ArrayList<EventLog>( eventLogVOList.size() );
        for ( EventLogVO eventLogVO : eventLogVOList ) {
            list.add( convertEventLog( eventLogVO ) );
        }

        return list;
    }
}
