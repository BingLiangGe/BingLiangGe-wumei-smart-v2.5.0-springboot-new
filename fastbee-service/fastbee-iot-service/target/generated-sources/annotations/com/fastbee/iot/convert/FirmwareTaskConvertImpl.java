package com.fastbee.iot.convert;

import com.fastbee.iot.domain.FirmwareTask;
import com.fastbee.iot.model.FirmwareTaskInput;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:22+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class FirmwareTaskConvertImpl implements FirmwareTaskConvert {

    @Override
    public FirmwareTaskInput convertFirmwareTaskInput(FirmwareTask firmwareTask) {
        if ( firmwareTask == null ) {
            return null;
        }

        FirmwareTaskInput firmwareTaskInput = new FirmwareTaskInput();

        firmwareTaskInput.setCreateTime( firmwareTask.getCreateTime() );
        firmwareTaskInput.setUpdateTime( firmwareTask.getUpdateTime() );
        Map<String, Object> map = firmwareTask.getParams();
        if ( map != null ) {
            firmwareTaskInput.setParams( new LinkedHashMap<String, Object>( map ) );
        }
        firmwareTaskInput.setId( firmwareTask.getId() );
        firmwareTaskInput.setTaskName( firmwareTask.getTaskName() );
        firmwareTaskInput.setFirmwareId( firmwareTask.getFirmwareId() );
        firmwareTaskInput.setUpgradeType( firmwareTask.getUpgradeType() );
        firmwareTaskInput.setTaskDesc( firmwareTask.getTaskDesc() );
        firmwareTaskInput.setDeviceAmount( firmwareTask.getDeviceAmount() );
        firmwareTaskInput.setBookTime( firmwareTask.getBookTime() );

        return firmwareTaskInput;
    }

    @Override
    public List<FirmwareTaskInput> convertFirmwareTaskInputList(List<FirmwareTask> FirmwareTaskList) {
        if ( FirmwareTaskList == null ) {
            return null;
        }

        List<FirmwareTaskInput> list = new ArrayList<FirmwareTaskInput>( FirmwareTaskList.size() );
        for ( FirmwareTask firmwareTask : FirmwareTaskList ) {
            list.add( convertFirmwareTaskInput( firmwareTask ) );
        }

        return list;
    }

    @Override
    public FirmwareTask inputConvertFirmwareTask(FirmwareTaskInput firmwareTaskInput) {
        if ( firmwareTaskInput == null ) {
            return null;
        }

        FirmwareTask firmwareTask = new FirmwareTask();

        Map<String, Object> map = firmwareTaskInput.getParams();
        if ( map != null ) {
            firmwareTask.setParams( new LinkedHashMap<String, Object>( map ) );
        }
        firmwareTask.setId( firmwareTaskInput.getId() );
        firmwareTask.setTaskName( firmwareTaskInput.getTaskName() );
        firmwareTask.setFirmwareId( firmwareTaskInput.getFirmwareId() );
        firmwareTask.setUpgradeType( firmwareTaskInput.getUpgradeType() );
        firmwareTask.setTaskDesc( firmwareTaskInput.getTaskDesc() );
        firmwareTask.setDeviceAmount( firmwareTaskInput.getDeviceAmount() );
        firmwareTask.setUpdateTime( firmwareTaskInput.getUpdateTime() );
        firmwareTask.setCreateTime( firmwareTaskInput.getCreateTime() );
        firmwareTask.setBookTime( firmwareTaskInput.getBookTime() );

        return firmwareTask;
    }
}
