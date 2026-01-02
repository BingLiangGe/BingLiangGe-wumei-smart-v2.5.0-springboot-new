package com.fastbee.iot.convert;

import com.fastbee.iot.domain.Firmware;
import com.fastbee.iot.model.vo.FirmwareVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:21+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class FirmwareConvertImpl implements FirmwareConvert {

    @Override
    public FirmwareVO convertFirmwareVO(Firmware firmware) {
        if ( firmware == null ) {
            return null;
        }

        FirmwareVO firmwareVO = new FirmwareVO();

        firmwareVO.setFirmwareId( firmware.getFirmwareId() );
        firmwareVO.setFirmwareName( firmware.getFirmwareName() );
        firmwareVO.setProductId( firmware.getProductId() );
        firmwareVO.setProductName( firmware.getProductName() );
        firmwareVO.setTenantId( firmware.getTenantId() );
        firmwareVO.setTenantName( firmware.getTenantName() );
        firmwareVO.setIsSys( firmware.getIsSys() );
        firmwareVO.setIsLatest( firmware.getIsLatest() );
        firmwareVO.setVersion( firmware.getVersion() );
        firmwareVO.setFilePath( firmware.getFilePath() );
        firmwareVO.setDelFlag( firmware.getDelFlag() );
        firmwareVO.setCreateBy( firmware.getCreateBy() );
        firmwareVO.setCreateTime( firmware.getCreateTime() );
        firmwareVO.setUpdateBy( firmware.getUpdateBy() );
        firmwareVO.setUpdateTime( firmware.getUpdateTime() );
        firmwareVO.setRemark( firmware.getRemark() );

        return firmwareVO;
    }

    @Override
    public Firmware convertFirmware(FirmwareVO firmwareVO) {
        if ( firmwareVO == null ) {
            return null;
        }

        Firmware firmware = new Firmware();

        firmware.setCreateBy( firmwareVO.getCreateBy() );
        firmware.setCreateTime( firmwareVO.getCreateTime() );
        firmware.setUpdateBy( firmwareVO.getUpdateBy() );
        firmware.setUpdateTime( firmwareVO.getUpdateTime() );
        firmware.setRemark( firmwareVO.getRemark() );
        firmware.setFirmwareId( firmwareVO.getFirmwareId() );
        firmware.setFirmwareName( firmwareVO.getFirmwareName() );
        firmware.setProductId( firmwareVO.getProductId() );
        firmware.setProductName( firmwareVO.getProductName() );
        firmware.setTenantId( firmwareVO.getTenantId() );
        firmware.setTenantName( firmwareVO.getTenantName() );
        firmware.setIsSys( firmwareVO.getIsSys() );
        firmware.setIsLatest( firmwareVO.getIsLatest() );
        firmware.setVersion( firmwareVO.getVersion() );
        firmware.setFilePath( firmwareVO.getFilePath() );
        firmware.setDelFlag( firmwareVO.getDelFlag() );

        return firmware;
    }

    @Override
    public List<FirmwareVO> convertFirmwareVOList(List<Firmware> firmwareList) {
        if ( firmwareList == null ) {
            return null;
        }

        List<FirmwareVO> list = new ArrayList<FirmwareVO>( firmwareList.size() );
        for ( Firmware firmware : firmwareList ) {
            list.add( convertFirmwareVO( firmware ) );
        }

        return list;
    }

    @Override
    public List<Firmware> convertFirmwareList(List<FirmwareVO> firmwareVOList) {
        if ( firmwareVOList == null ) {
            return null;
        }

        List<Firmware> list = new ArrayList<Firmware>( firmwareVOList.size() );
        for ( FirmwareVO firmwareVO : firmwareVOList ) {
            list.add( convertFirmware( firmwareVO ) );
        }

        return list;
    }
}
