package com.fastbee.iot.convert;

import com.fastbee.iot.domain.SceneDevice;
import com.fastbee.iot.model.vo.SceneDeviceVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:21+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class SceneDeviceConvertImpl implements SceneDeviceConvert {

    @Override
    public SceneDeviceVO convertSceneDeviceVO(SceneDevice sceneDevice) {
        if ( sceneDevice == null ) {
            return null;
        }

        SceneDeviceVO sceneDeviceVO = new SceneDeviceVO();

        sceneDeviceVO.setSceneDeviceId( sceneDevice.getSceneDeviceId() );
        sceneDeviceVO.setSerialNumber( sceneDevice.getSerialNumber() );
        sceneDeviceVO.setProductId( sceneDevice.getProductId() );
        sceneDeviceVO.setProductName( sceneDevice.getProductName() );
        sceneDeviceVO.setSource( sceneDevice.getSource() );
        sceneDeviceVO.setSceneId( sceneDevice.getSceneId() );
        sceneDeviceVO.setScriptId( sceneDevice.getScriptId() );
        sceneDeviceVO.setType( sceneDevice.getType() );

        return sceneDeviceVO;
    }

    @Override
    public SceneDevice convertSceneDevice(SceneDeviceVO sceneDeviceVO) {
        if ( sceneDeviceVO == null ) {
            return null;
        }

        SceneDevice sceneDevice = new SceneDevice();

        sceneDevice.setSceneDeviceId( sceneDeviceVO.getSceneDeviceId() );
        sceneDevice.setSerialNumber( sceneDeviceVO.getSerialNumber() );
        sceneDevice.setProductId( sceneDeviceVO.getProductId() );
        sceneDevice.setProductName( sceneDeviceVO.getProductName() );
        sceneDevice.setSource( sceneDeviceVO.getSource() );
        sceneDevice.setSceneId( sceneDeviceVO.getSceneId() );
        sceneDevice.setScriptId( sceneDeviceVO.getScriptId() );
        sceneDevice.setType( sceneDeviceVO.getType() );

        return sceneDevice;
    }

    @Override
    public List<SceneDeviceVO> convertSceneDeviceVOList(List<SceneDevice> sceneDeviceList) {
        if ( sceneDeviceList == null ) {
            return null;
        }

        List<SceneDeviceVO> list = new ArrayList<SceneDeviceVO>( sceneDeviceList.size() );
        for ( SceneDevice sceneDevice : sceneDeviceList ) {
            list.add( convertSceneDeviceVO( sceneDevice ) );
        }

        return list;
    }

    @Override
    public List<SceneDevice> convertSceneDeviceList(List<SceneDeviceVO> sceneDeviceVOList) {
        if ( sceneDeviceVOList == null ) {
            return null;
        }

        List<SceneDevice> list = new ArrayList<SceneDevice>( sceneDeviceVOList.size() );
        for ( SceneDeviceVO sceneDeviceVO : sceneDeviceVOList ) {
            list.add( convertSceneDevice( sceneDeviceVO ) );
        }

        return list;
    }
}
