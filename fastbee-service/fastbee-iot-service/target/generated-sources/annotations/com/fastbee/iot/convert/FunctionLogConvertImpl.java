package com.fastbee.iot.convert;

import com.fastbee.iot.domain.FunctionLog;
import com.fastbee.iot.model.vo.FunctionLogVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:22+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class FunctionLogConvertImpl implements FunctionLogConvert {

    @Override
    public FunctionLogVO convertFunctionLogVO(FunctionLog functionLog) {
        if ( functionLog == null ) {
            return null;
        }

        FunctionLogVO functionLogVO = new FunctionLogVO();

        functionLogVO.setId( functionLog.getId() );
        functionLogVO.setIdentify( functionLog.getIdentify() );
        functionLogVO.setFunType( functionLog.getFunType() );
        functionLogVO.setFunValue( functionLog.getFunValue() );
        functionLogVO.setMessageId( functionLog.getMessageId() );
        functionLogVO.setDeviceName( functionLog.getDeviceName() );
        functionLogVO.setSerialNumber( functionLog.getSerialNumber() );
        functionLogVO.setMode( functionLog.getMode() );
        functionLogVO.setUserId( functionLog.getUserId() );
        functionLogVO.setResultMsg( functionLog.getResultMsg() );
        functionLogVO.setResultCode( functionLog.getResultCode() );
        functionLogVO.setCreateBy( functionLog.getCreateBy() );
        functionLogVO.setCreateTime( functionLog.getCreateTime() );
        functionLogVO.setRemark( functionLog.getRemark() );
        functionLogVO.setShowValue( functionLog.getShowValue() );
        functionLogVO.setModelName( functionLog.getModelName() );
        functionLogVO.setReplyTime( functionLog.getReplyTime() );

        return functionLogVO;
    }

    @Override
    public FunctionLog convertFunctionLog(FunctionLogVO functionLogVO) {
        if ( functionLogVO == null ) {
            return null;
        }

        FunctionLog functionLog = new FunctionLog();

        functionLog.setId( functionLogVO.getId() );
        functionLog.setIdentify( functionLogVO.getIdentify() );
        functionLog.setFunType( functionLogVO.getFunType() );
        functionLog.setFunValue( functionLogVO.getFunValue() );
        functionLog.setMessageId( functionLogVO.getMessageId() );
        functionLog.setDeviceName( functionLogVO.getDeviceName() );
        functionLog.setSerialNumber( functionLogVO.getSerialNumber() );
        functionLog.setMode( functionLogVO.getMode() );
        functionLog.setUserId( functionLogVO.getUserId() );
        functionLog.setResultMsg( functionLogVO.getResultMsg() );
        functionLog.setResultCode( functionLogVO.getResultCode() );
        functionLog.setCreateBy( functionLogVO.getCreateBy() );
        functionLog.setCreateTime( functionLogVO.getCreateTime() );
        functionLog.setRemark( functionLogVO.getRemark() );
        functionLog.setShowValue( functionLogVO.getShowValue() );
        functionLog.setModelName( functionLogVO.getModelName() );
        functionLog.setReplyTime( functionLogVO.getReplyTime() );

        return functionLog;
    }

    @Override
    public List<FunctionLogVO> convertFunctionLogVOList(List<FunctionLog> functionLogList) {
        if ( functionLogList == null ) {
            return null;
        }

        List<FunctionLogVO> list = new ArrayList<FunctionLogVO>( functionLogList.size() );
        for ( FunctionLog functionLog : functionLogList ) {
            list.add( convertFunctionLogVO( functionLog ) );
        }

        return list;
    }

    @Override
    public List<FunctionLog> convertFunctionLogList(List<FunctionLogVO> functionLogVOList) {
        if ( functionLogVOList == null ) {
            return null;
        }

        List<FunctionLog> list = new ArrayList<FunctionLog>( functionLogVOList.size() );
        for ( FunctionLogVO functionLogVO : functionLogVOList ) {
            list.add( convertFunctionLog( functionLogVO ) );
        }

        return list;
    }
}
