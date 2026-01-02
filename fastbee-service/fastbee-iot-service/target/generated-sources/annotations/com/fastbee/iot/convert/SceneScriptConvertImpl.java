package com.fastbee.iot.convert;

import com.fastbee.iot.domain.SceneScript;
import com.fastbee.iot.model.vo.SceneScriptVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:22+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class SceneScriptConvertImpl implements SceneScriptConvert {

    @Override
    public SceneScriptVO convertSceneScriptVO(SceneScript sceneScript) {
        if ( sceneScript == null ) {
            return null;
        }

        SceneScriptVO sceneScriptVO = new SceneScriptVO();

        sceneScriptVO.setScriptId( sceneScript.getScriptId() );
        sceneScriptVO.setSceneId( sceneScript.getSceneId() );
        sceneScriptVO.setSource( sceneScript.getSource() );
        sceneScriptVO.setScriptPurpose( sceneScript.getScriptPurpose() );
        sceneScriptVO.setProductId( sceneScript.getProductId() );
        sceneScriptVO.setProductName( sceneScript.getProductName() );
        sceneScriptVO.setId( sceneScript.getId() );
        sceneScriptVO.setName( sceneScript.getName() );
        sceneScriptVO.setValue( sceneScript.getValue() );
        sceneScriptVO.setOperator( sceneScript.getOperator() );
        sceneScriptVO.setType( sceneScript.getType() );
        sceneScriptVO.setDeviceCount( sceneScript.getDeviceCount() );
        sceneScriptVO.setJobId( sceneScript.getJobId() );
        sceneScriptVO.setCronExpression( sceneScript.getCronExpression() );
        sceneScriptVO.setIsAdvance( sceneScript.getIsAdvance() );
        sceneScriptVO.setParentId( sceneScript.getParentId() );
        sceneScriptVO.setParentName( sceneScript.getParentName() );
        sceneScriptVO.setArrayIndex( sceneScript.getArrayIndex() );
        sceneScriptVO.setArrayIndexName( sceneScript.getArrayIndexName() );
        sceneScriptVO.setCreateBy( sceneScript.getCreateBy() );
        sceneScriptVO.setCreateTime( sceneScript.getCreateTime() );

        return sceneScriptVO;
    }

    @Override
    public SceneScript convertSceneScript(SceneScriptVO sceneScriptVO) {
        if ( sceneScriptVO == null ) {
            return null;
        }

        SceneScript sceneScript = new SceneScript();

        sceneScript.setScriptId( sceneScriptVO.getScriptId() );
        sceneScript.setSceneId( sceneScriptVO.getSceneId() );
        sceneScript.setSource( sceneScriptVO.getSource() );
        sceneScript.setScriptPurpose( sceneScriptVO.getScriptPurpose() );
        sceneScript.setProductId( sceneScriptVO.getProductId() );
        sceneScript.setProductName( sceneScriptVO.getProductName() );
        sceneScript.setId( sceneScriptVO.getId() );
        sceneScript.setName( sceneScriptVO.getName() );
        sceneScript.setValue( sceneScriptVO.getValue() );
        sceneScript.setOperator( sceneScriptVO.getOperator() );
        sceneScript.setType( sceneScriptVO.getType() );
        sceneScript.setDeviceCount( sceneScriptVO.getDeviceCount() );
        sceneScript.setJobId( sceneScriptVO.getJobId() );
        sceneScript.setCronExpression( sceneScriptVO.getCronExpression() );
        sceneScript.setIsAdvance( sceneScriptVO.getIsAdvance() );
        sceneScript.setParentId( sceneScriptVO.getParentId() );
        sceneScript.setParentName( sceneScriptVO.getParentName() );
        sceneScript.setArrayIndex( sceneScriptVO.getArrayIndex() );
        sceneScript.setArrayIndexName( sceneScriptVO.getArrayIndexName() );
        sceneScript.setCreateBy( sceneScriptVO.getCreateBy() );
        sceneScript.setCreateTime( sceneScriptVO.getCreateTime() );

        return sceneScript;
    }

    @Override
    public List<SceneScriptVO> convertSceneScriptVOList(List<SceneScript> sceneScriptList) {
        if ( sceneScriptList == null ) {
            return null;
        }

        List<SceneScriptVO> list = new ArrayList<SceneScriptVO>( sceneScriptList.size() );
        for ( SceneScript sceneScript : sceneScriptList ) {
            list.add( convertSceneScriptVO( sceneScript ) );
        }

        return list;
    }

    @Override
    public List<SceneScript> convertSceneScriptList(List<SceneScriptVO> sceneScriptVOList) {
        if ( sceneScriptVOList == null ) {
            return null;
        }

        List<SceneScript> list = new ArrayList<SceneScript>( sceneScriptVOList.size() );
        for ( SceneScriptVO sceneScriptVO : sceneScriptVOList ) {
            list.add( convertSceneScript( sceneScriptVO ) );
        }

        return list;
    }
}
