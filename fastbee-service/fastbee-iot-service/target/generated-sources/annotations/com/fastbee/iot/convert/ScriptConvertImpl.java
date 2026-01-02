package com.fastbee.iot.convert;

import com.fastbee.iot.domain.Script;
import com.fastbee.iot.model.vo.ScriptVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:22+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class ScriptConvertImpl implements ScriptConvert {

    @Override
    public ScriptVO convertScriptVO(Script script) {
        if ( script == null ) {
            return null;
        }

        ScriptVO scriptVO = new ScriptVO();

        scriptVO.setScriptId( script.getScriptId() );
        scriptVO.setUserId( script.getUserId() );
        scriptVO.setUserName( script.getUserName() );
        scriptVO.setSceneId( script.getSceneId() );
        scriptVO.setProductId( script.getProductId() );
        scriptVO.setProductName( script.getProductName() );
        scriptVO.setScriptEvent( script.getScriptEvent() );
        scriptVO.setScriptAction( script.getScriptAction() );
        scriptVO.setScriptPurpose( script.getScriptPurpose() );
        scriptVO.setScriptOrder( script.getScriptOrder() );
        scriptVO.setApplicationName( script.getApplicationName() );
        scriptVO.setScriptName( script.getScriptName() );
        scriptVO.setScriptData( script.getScriptData() );
        scriptVO.setScriptType( script.getScriptType() );
        scriptVO.setScriptLanguage( script.getScriptLanguage() );
        scriptVO.setEnable( script.getEnable() );
        scriptVO.setDelFlag( script.getDelFlag() );
        scriptVO.setCreateBy( script.getCreateBy() );
        scriptVO.setCreateTime( script.getCreateTime() );
        scriptVO.setUpdateBy( script.getUpdateBy() );
        scriptVO.setUpdateTime( script.getUpdateTime() );
        scriptVO.setRemark( script.getRemark() );

        return scriptVO;
    }

    @Override
    public Script convertScript(ScriptVO scriptVO) {
        if ( scriptVO == null ) {
            return null;
        }

        Script script = new Script();

        script.setCreateBy( scriptVO.getCreateBy() );
        script.setCreateTime( scriptVO.getCreateTime() );
        script.setUpdateBy( scriptVO.getUpdateBy() );
        script.setUpdateTime( scriptVO.getUpdateTime() );
        script.setRemark( scriptVO.getRemark() );
        script.setScriptId( scriptVO.getScriptId() );
        script.setUserId( scriptVO.getUserId() );
        script.setUserName( scriptVO.getUserName() );
        script.setSceneId( scriptVO.getSceneId() );
        script.setProductId( scriptVO.getProductId() );
        script.setProductName( scriptVO.getProductName() );
        script.setScriptEvent( scriptVO.getScriptEvent() );
        script.setScriptAction( scriptVO.getScriptAction() );
        script.setScriptPurpose( scriptVO.getScriptPurpose() );
        script.setScriptOrder( scriptVO.getScriptOrder() );
        script.setApplicationName( scriptVO.getApplicationName() );
        script.setScriptName( scriptVO.getScriptName() );
        script.setScriptData( scriptVO.getScriptData() );
        script.setScriptType( scriptVO.getScriptType() );
        script.setScriptLanguage( scriptVO.getScriptLanguage() );
        script.setEnable( scriptVO.getEnable() );
        script.setDelFlag( scriptVO.getDelFlag() );

        return script;
    }

    @Override
    public List<ScriptVO> convertScriptVOList(List<Script> scriptList) {
        if ( scriptList == null ) {
            return null;
        }

        List<ScriptVO> list = new ArrayList<ScriptVO>( scriptList.size() );
        for ( Script script : scriptList ) {
            list.add( convertScriptVO( script ) );
        }

        return list;
    }

    @Override
    public List<Script> convertScriptList(List<ScriptVO> scriptVOList) {
        if ( scriptVOList == null ) {
            return null;
        }

        List<Script> list = new ArrayList<Script>( scriptVOList.size() );
        for ( ScriptVO scriptVO : scriptVOList ) {
            list.add( convertScript( scriptVO ) );
        }

        return list;
    }
}
