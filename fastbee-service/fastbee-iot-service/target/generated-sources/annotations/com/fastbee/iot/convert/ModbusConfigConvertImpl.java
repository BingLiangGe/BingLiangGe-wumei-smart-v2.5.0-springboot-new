package com.fastbee.iot.convert;

import com.fastbee.iot.domain.ModbusConfig;
import com.fastbee.iot.model.vo.ModbusConfigVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:22+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class ModbusConfigConvertImpl implements ModbusConfigConvert {

    @Override
    public ModbusConfigVO convertModbusConfigVO(ModbusConfig modbusConfig) {
        if ( modbusConfig == null ) {
            return null;
        }

        ModbusConfigVO modbusConfigVO = new ModbusConfigVO();

        modbusConfigVO.setId( modbusConfig.getId() );
        modbusConfigVO.setProductId( modbusConfig.getProductId() );
        modbusConfigVO.setIdentifier( modbusConfig.getIdentifier() );
        modbusConfigVO.setSlave( modbusConfig.getSlave() );
        modbusConfigVO.setAddress( modbusConfig.getAddress() );
        modbusConfigVO.setIsReadonly( modbusConfig.getIsReadonly() );
        modbusConfigVO.setDataType( modbusConfig.getDataType() );
        modbusConfigVO.setQuantity( modbusConfig.getQuantity() );
        modbusConfigVO.setType( modbusConfig.getType() );
        modbusConfigVO.setBitOrder( modbusConfig.getBitOrder() );
        modbusConfigVO.setSort( modbusConfig.getSort() );
        modbusConfigVO.setDelFlag( modbusConfig.getDelFlag() );
        modbusConfigVO.setCreateBy( modbusConfig.getCreateBy() );
        modbusConfigVO.setCreateTime( modbusConfig.getCreateTime() );
        modbusConfigVO.setUpdateBy( modbusConfig.getUpdateBy() );
        modbusConfigVO.setUpdateTime( modbusConfig.getUpdateTime() );
        modbusConfigVO.setRemark( modbusConfig.getRemark() );
        modbusConfigVO.setModbusCode( modbusConfig.getModbusCode() );

        return modbusConfigVO;
    }

    @Override
    public ModbusConfig convertModbusConfig(ModbusConfigVO modbusConfigVO) {
        if ( modbusConfigVO == null ) {
            return null;
        }

        ModbusConfig modbusConfig = new ModbusConfig();

        modbusConfig.setCreateBy( modbusConfigVO.getCreateBy() );
        modbusConfig.setCreateTime( modbusConfigVO.getCreateTime() );
        modbusConfig.setUpdateBy( modbusConfigVO.getUpdateBy() );
        modbusConfig.setUpdateTime( modbusConfigVO.getUpdateTime() );
        modbusConfig.setRemark( modbusConfigVO.getRemark() );
        modbusConfig.setId( modbusConfigVO.getId() );
        modbusConfig.setProductId( modbusConfigVO.getProductId() );
        modbusConfig.setIdentifier( modbusConfigVO.getIdentifier() );
        modbusConfig.setSlave( modbusConfigVO.getSlave() );
        modbusConfig.setAddress( modbusConfigVO.getAddress() );
        modbusConfig.setIsReadonly( modbusConfigVO.getIsReadonly() );
        modbusConfig.setDataType( modbusConfigVO.getDataType() );
        modbusConfig.setQuantity( modbusConfigVO.getQuantity() );
        modbusConfig.setType( modbusConfigVO.getType() );
        modbusConfig.setBitOrder( modbusConfigVO.getBitOrder() );
        modbusConfig.setSort( modbusConfigVO.getSort() );
        modbusConfig.setDelFlag( modbusConfigVO.getDelFlag() );
        modbusConfig.setModbusCode( modbusConfigVO.getModbusCode() );

        return modbusConfig;
    }

    @Override
    public List<ModbusConfigVO> convertModbusConfigVOList(List<ModbusConfig> modbusConfigList) {
        if ( modbusConfigList == null ) {
            return null;
        }

        List<ModbusConfigVO> list = new ArrayList<ModbusConfigVO>( modbusConfigList.size() );
        for ( ModbusConfig modbusConfig : modbusConfigList ) {
            list.add( convertModbusConfigVO( modbusConfig ) );
        }

        return list;
    }

    @Override
    public List<ModbusConfig> convertModbusConfigList(List<ModbusConfigVO> modbusConfigVOList) {
        if ( modbusConfigVOList == null ) {
            return null;
        }

        List<ModbusConfig> list = new ArrayList<ModbusConfig>( modbusConfigVOList.size() );
        for ( ModbusConfigVO modbusConfigVO : modbusConfigVOList ) {
            list.add( convertModbusConfig( modbusConfigVO ) );
        }

        return list;
    }
}
