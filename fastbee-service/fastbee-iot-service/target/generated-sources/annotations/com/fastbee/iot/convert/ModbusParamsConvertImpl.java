package com.fastbee.iot.convert;

import com.fastbee.iot.domain.ModbusParams;
import com.fastbee.iot.model.vo.ModbusParamsVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:22+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class ModbusParamsConvertImpl implements ModbusParamsConvert {

    @Override
    public ModbusParamsVO convertModbusParamsVO(ModbusParams modbusParams) {
        if ( modbusParams == null ) {
            return null;
        }

        ModbusParamsVO modbusParamsVO = new ModbusParamsVO();

        modbusParamsVO.setId( modbusParams.getId() );
        modbusParamsVO.setProductId( modbusParams.getProductId() );
        modbusParamsVO.setPollType( modbusParams.getPollType() );
        modbusParamsVO.setSlaveId( modbusParams.getSlaveId() );
        modbusParamsVO.setStatusDeter( modbusParams.getStatusDeter() );
        modbusParamsVO.setDeterTimer( modbusParams.getDeterTimer() );
        modbusParamsVO.setPollLength( modbusParams.getPollLength() );
        modbusParamsVO.setCreateBy( modbusParams.getCreateBy() );
        modbusParamsVO.setCreateTime( modbusParams.getCreateTime() );
        modbusParamsVO.setUpdateBy( modbusParams.getUpdateBy() );
        modbusParamsVO.setUpdateTime( modbusParams.getUpdateTime() );
        modbusParamsVO.setRemark( modbusParams.getRemark() );

        return modbusParamsVO;
    }

    @Override
    public ModbusParams convertModbusParams(ModbusParamsVO modbusParamsVO) {
        if ( modbusParamsVO == null ) {
            return null;
        }

        ModbusParams modbusParams = new ModbusParams();

        modbusParams.setCreateBy( modbusParamsVO.getCreateBy() );
        modbusParams.setCreateTime( modbusParamsVO.getCreateTime() );
        modbusParams.setUpdateBy( modbusParamsVO.getUpdateBy() );
        modbusParams.setUpdateTime( modbusParamsVO.getUpdateTime() );
        modbusParams.setRemark( modbusParamsVO.getRemark() );
        modbusParams.setId( modbusParamsVO.getId() );
        modbusParams.setProductId( modbusParamsVO.getProductId() );
        modbusParams.setPollType( modbusParamsVO.getPollType() );
        modbusParams.setSlaveId( modbusParamsVO.getSlaveId() );
        modbusParams.setStatusDeter( modbusParamsVO.getStatusDeter() );
        modbusParams.setDeterTimer( modbusParamsVO.getDeterTimer() );
        modbusParams.setPollLength( modbusParamsVO.getPollLength() );

        return modbusParams;
    }

    @Override
    public List<ModbusParamsVO> convertModbusParamsVOList(List<ModbusParams> modbusParamsList) {
        if ( modbusParamsList == null ) {
            return null;
        }

        List<ModbusParamsVO> list = new ArrayList<ModbusParamsVO>( modbusParamsList.size() );
        for ( ModbusParams modbusParams : modbusParamsList ) {
            list.add( convertModbusParamsVO( modbusParams ) );
        }

        return list;
    }

    @Override
    public List<ModbusParams> convertModbusParamsList(List<ModbusParamsVO> modbusParamsVOList) {
        if ( modbusParamsVOList == null ) {
            return null;
        }

        List<ModbusParams> list = new ArrayList<ModbusParams>( modbusParamsVOList.size() );
        for ( ModbusParamsVO modbusParamsVO : modbusParamsVOList ) {
            list.add( convertModbusParams( modbusParamsVO ) );
        }

        return list;
    }
}
