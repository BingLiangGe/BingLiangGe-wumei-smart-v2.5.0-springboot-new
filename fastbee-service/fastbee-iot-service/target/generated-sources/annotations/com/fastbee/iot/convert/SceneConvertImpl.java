package com.fastbee.iot.convert;

import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fastbee.iot.domain.Scene;
import com.fastbee.iot.model.vo.SceneVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:22+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class SceneConvertImpl implements SceneConvert {

    @Override
    public SceneVO convertSceneVO(Scene scene) {
        if ( scene == null ) {
            return null;
        }

        SceneVO sceneVO = new SceneVO();

        sceneVO.setSceneId( scene.getSceneId() );
        sceneVO.setSceneName( scene.getSceneName() );
        sceneVO.setChainName( scene.getChainName() );
        sceneVO.setEnable( scene.getEnable() );
        sceneVO.setUserId( scene.getUserId() );
        sceneVO.setUserName( scene.getUserName() );
        if ( scene.getSilentPeriod() != null ) {
            sceneVO.setSilentPeriod( scene.getSilentPeriod().intValue() );
        }
        sceneVO.setCond( scene.getCond() );
        sceneVO.setExecuteMode( scene.getExecuteMode() );
        sceneVO.setExecuteDelay( scene.getExecuteDelay() );
        sceneVO.setHasAlert( scene.getHasAlert() );
        sceneVO.setApplicationName( scene.getApplicationName() );
        sceneVO.setElData( scene.getElData() );
        sceneVO.setCreateBy( scene.getCreateBy() );
        sceneVO.setCreateTime( scene.getCreateTime() );
        sceneVO.setUpdateBy( scene.getUpdateBy() );
        sceneVO.setUpdateTime( scene.getUpdateTime() );
        sceneVO.setRemark( scene.getRemark() );
        sceneVO.setTerminalUser( scene.getTerminalUser() );
        sceneVO.setCheckDelay( scene.getCheckDelay() );
        sceneVO.setRecoverId( scene.getRecoverId() );

        return sceneVO;
    }

    @Override
    public Scene convertScene(SceneVO sceneVO) {
        if ( sceneVO == null ) {
            return null;
        }

        Scene scene = new Scene();

        scene.setCreateBy( sceneVO.getCreateBy() );
        scene.setCreateTime( sceneVO.getCreateTime() );
        scene.setUpdateBy( sceneVO.getUpdateBy() );
        scene.setUpdateTime( sceneVO.getUpdateTime() );
        scene.setRemark( sceneVO.getRemark() );
        scene.setSceneId( sceneVO.getSceneId() );
        scene.setSceneName( sceneVO.getSceneName() );
        scene.setChainName( sceneVO.getChainName() );
        scene.setEnable( sceneVO.getEnable() );
        scene.setUserId( sceneVO.getUserId() );
        scene.setUserName( sceneVO.getUserName() );
        if ( sceneVO.getSilentPeriod() != null ) {
            scene.setSilentPeriod( sceneVO.getSilentPeriod().longValue() );
        }
        scene.setCond( sceneVO.getCond() );
        scene.setExecuteMode( sceneVO.getExecuteMode() );
        scene.setExecuteDelay( sceneVO.getExecuteDelay() );
        scene.setHasAlert( sceneVO.getHasAlert() );
        scene.setApplicationName( sceneVO.getApplicationName() );
        scene.setElData( sceneVO.getElData() );
        scene.setTerminalUser( sceneVO.getTerminalUser() );
        scene.setCheckDelay( sceneVO.getCheckDelay() );
        scene.setRecoverId( sceneVO.getRecoverId() );

        return scene;
    }

    @Override
    public List<SceneVO> convertSceneVOList(List<Scene> sceneList) {
        if ( sceneList == null ) {
            return null;
        }

        List<SceneVO> list = new ArrayList<SceneVO>( sceneList.size() );
        for ( Scene scene : sceneList ) {
            list.add( convertSceneVO( scene ) );
        }

        return list;
    }

    @Override
    public List<Scene> convertSceneList(List<SceneVO> sceneVOList) {
        if ( sceneVOList == null ) {
            return null;
        }

        List<Scene> list = new ArrayList<Scene>( sceneVOList.size() );
        for ( SceneVO sceneVO : sceneVOList ) {
            list.add( convertScene( sceneVO ) );
        }

        return list;
    }

    @Override
    public Page<SceneVO> convertSceneVOPage(Page<Scene> scenePage) {
        if ( scenePage == null ) {
            return null;
        }

        Page<SceneVO> page = new Page<SceneVO>();

        page.setPages( scenePage.getPages() );
        page.setRecords( convertSceneVOList( scenePage.getRecords() ) );
        page.setTotal( scenePage.getTotal() );
        page.setSize( scenePage.getSize() );
        page.setCurrent( scenePage.getCurrent() );
        page.setSearchCount( scenePage.isSearchCount() );
        page.setOptimizeCountSql( scenePage.isOptimizeCountSql() );
        List<OrderItem> list1 = scenePage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( scenePage.getMaxLimit() );
        page.setCountId( scenePage.getCountId() );

        return page;
    }
}
