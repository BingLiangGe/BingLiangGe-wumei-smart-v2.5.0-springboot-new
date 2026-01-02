package com.fastbee.iot.convert;

import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fastbee.iot.domain.SceneModel;
import com.fastbee.iot.model.vo.SceneModelVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:21+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class SceneModelConvertImpl implements SceneModelConvert {

    @Override
    public SceneModelVO convertSceneModelVO(SceneModel sceneModel) {
        if ( sceneModel == null ) {
            return null;
        }

        SceneModelVO sceneModelVO = new SceneModelVO();

        sceneModelVO.setPageNum( sceneModel.getPageNum() );
        sceneModelVO.setPageSize( sceneModel.getPageSize() );
        sceneModelVO.setSceneModelId( sceneModel.getSceneModelId() );
        sceneModelVO.setTenantId( sceneModel.getTenantId() );
        sceneModelVO.setSceneModelName( sceneModel.getSceneModelName() );
        if ( sceneModel.getStatus() != null ) {
            sceneModelVO.setStatus( sceneModel.getStatus().longValue() );
        }
        sceneModelVO.setGuid( sceneModel.getGuid() );
        sceneModelVO.setDesc( sceneModel.getDesc() );
        sceneModelVO.setDelFlag( sceneModel.getDelFlag() );
        sceneModelVO.setCreateBy( sceneModel.getCreateBy() );
        sceneModelVO.setCreateTime( sceneModel.getCreateTime() );
        sceneModelVO.setUpdateBy( sceneModel.getUpdateBy() );
        sceneModelVO.setUpdateTime( sceneModel.getUpdateTime() );
        sceneModelVO.setRemark( sceneModel.getRemark() );
        sceneModelVO.setImgUrl( sceneModel.getImgUrl() );

        return sceneModelVO;
    }

    @Override
    public SceneModel convertSceneModel(SceneModelVO sceneModelVO) {
        if ( sceneModelVO == null ) {
            return null;
        }

        SceneModel sceneModel = new SceneModel();

        sceneModel.setPageNum( sceneModelVO.getPageNum() );
        sceneModel.setPageSize( sceneModelVO.getPageSize() );
        sceneModel.setSceneModelId( sceneModelVO.getSceneModelId() );
        sceneModel.setTenantId( sceneModelVO.getTenantId() );
        sceneModel.setSceneModelName( sceneModelVO.getSceneModelName() );
        if ( sceneModelVO.getStatus() != null ) {
            sceneModel.setStatus( sceneModelVO.getStatus().intValue() );
        }
        sceneModel.setGuid( sceneModelVO.getGuid() );
        sceneModel.setDesc( sceneModelVO.getDesc() );
        sceneModel.setDelFlag( sceneModelVO.getDelFlag() );
        sceneModel.setCreateBy( sceneModelVO.getCreateBy() );
        sceneModel.setCreateTime( sceneModelVO.getCreateTime() );
        sceneModel.setUpdateBy( sceneModelVO.getUpdateBy() );
        sceneModel.setUpdateTime( sceneModelVO.getUpdateTime() );
        sceneModel.setRemark( sceneModelVO.getRemark() );
        sceneModel.setImgUrl( sceneModelVO.getImgUrl() );

        return sceneModel;
    }

    @Override
    public List<SceneModelVO> convertSceneModelVOList(List<SceneModel> sceneModelList) {
        if ( sceneModelList == null ) {
            return null;
        }

        List<SceneModelVO> list = new ArrayList<SceneModelVO>( sceneModelList.size() );
        for ( SceneModel sceneModel : sceneModelList ) {
            list.add( convertSceneModelVO( sceneModel ) );
        }

        return list;
    }

    @Override
    public List<SceneModel> convertSceneModelList(List<SceneModelVO> sceneModelVOList) {
        if ( sceneModelVOList == null ) {
            return null;
        }

        List<SceneModel> list = new ArrayList<SceneModel>( sceneModelVOList.size() );
        for ( SceneModelVO sceneModelVO : sceneModelVOList ) {
            list.add( convertSceneModel( sceneModelVO ) );
        }

        return list;
    }

    @Override
    public Page<SceneModelVO> convertSceneModelVOPage(Page<SceneModel> sceneModelPage) {
        if ( sceneModelPage == null ) {
            return null;
        }

        Page<SceneModelVO> page = new Page<SceneModelVO>();

        page.setPages( sceneModelPage.getPages() );
        page.setRecords( convertSceneModelVOList( sceneModelPage.getRecords() ) );
        page.setTotal( sceneModelPage.getTotal() );
        page.setSize( sceneModelPage.getSize() );
        page.setCurrent( sceneModelPage.getCurrent() );
        page.setSearchCount( sceneModelPage.isSearchCount() );
        page.setOptimizeCountSql( sceneModelPage.isOptimizeCountSql() );
        List<OrderItem> list1 = sceneModelPage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( sceneModelPage.getMaxLimit() );
        page.setCountId( sceneModelPage.getCountId() );

        return page;
    }

    @Override
    public Page<SceneModel> convertSceneModelPage(Page<SceneModelVO> sceneModelVOPage) {
        if ( sceneModelVOPage == null ) {
            return null;
        }

        Page<SceneModel> page = new Page<SceneModel>();

        page.setPages( sceneModelVOPage.getPages() );
        page.setRecords( convertSceneModelList( sceneModelVOPage.getRecords() ) );
        page.setTotal( sceneModelVOPage.getTotal() );
        page.setSize( sceneModelVOPage.getSize() );
        page.setCurrent( sceneModelVOPage.getCurrent() );
        page.setSearchCount( sceneModelVOPage.isSearchCount() );
        page.setOptimizeCountSql( sceneModelVOPage.isOptimizeCountSql() );
        List<OrderItem> list1 = sceneModelVOPage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( sceneModelVOPage.getMaxLimit() );
        page.setCountId( sceneModelVOPage.getCountId() );

        return page;
    }
}
