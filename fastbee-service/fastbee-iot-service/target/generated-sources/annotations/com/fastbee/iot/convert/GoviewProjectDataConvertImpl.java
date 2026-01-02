package com.fastbee.iot.convert;

import com.fastbee.iot.domain.GoviewProjectData;
import com.fastbee.iot.model.vo.GoviewProjectDataVO;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:21+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class GoviewProjectDataConvertImpl implements GoviewProjectDataConvert {

    @Override
    public GoviewProjectDataVO convertGoviewProjectDataVO(GoviewProjectData goviewProjectData) {
        if ( goviewProjectData == null ) {
            return null;
        }

        GoviewProjectDataVO goviewProjectDataVO = new GoviewProjectDataVO();

        goviewProjectDataVO.setId( goviewProjectData.getId() );
        goviewProjectDataVO.setProjectId( goviewProjectData.getProjectId() );
        byte[] content = goviewProjectData.getContent();
        if ( content != null ) {
            goviewProjectDataVO.setContent( Arrays.copyOf( content, content.length ) );
        }
        goviewProjectDataVO.setCreateTime( goviewProjectData.getCreateTime() );
        goviewProjectDataVO.setCreateBy( goviewProjectData.getCreateBy() );
        goviewProjectDataVO.setUpdateTime( goviewProjectData.getUpdateTime() );

        return goviewProjectDataVO;
    }

    @Override
    public GoviewProjectData convertGoviewProjectData(GoviewProjectDataVO goviewProjectDataVO) {
        if ( goviewProjectDataVO == null ) {
            return null;
        }

        GoviewProjectData goviewProjectData = new GoviewProjectData();

        goviewProjectData.setId( goviewProjectDataVO.getId() );
        goviewProjectData.setProjectId( goviewProjectDataVO.getProjectId() );
        byte[] content = goviewProjectDataVO.getContent();
        if ( content != null ) {
            goviewProjectData.setContent( Arrays.copyOf( content, content.length ) );
        }
        goviewProjectData.setCreateTime( goviewProjectDataVO.getCreateTime() );
        goviewProjectData.setCreateBy( goviewProjectDataVO.getCreateBy() );
        goviewProjectData.setUpdateTime( goviewProjectDataVO.getUpdateTime() );

        return goviewProjectData;
    }

    @Override
    public List<GoviewProjectDataVO> convertGoviewProjectDataVOList(List<GoviewProjectData> goviewProjectDataList) {
        if ( goviewProjectDataList == null ) {
            return null;
        }

        List<GoviewProjectDataVO> list = new ArrayList<GoviewProjectDataVO>( goviewProjectDataList.size() );
        for ( GoviewProjectData goviewProjectData : goviewProjectDataList ) {
            list.add( convertGoviewProjectDataVO( goviewProjectData ) );
        }

        return list;
    }

    @Override
    public List<GoviewProjectData> convertGoviewProjectDataList(List<GoviewProjectDataVO> goviewProjectDataVOList) {
        if ( goviewProjectDataVOList == null ) {
            return null;
        }

        List<GoviewProjectData> list = new ArrayList<GoviewProjectData>( goviewProjectDataVOList.size() );
        for ( GoviewProjectDataVO goviewProjectDataVO : goviewProjectDataVOList ) {
            list.add( convertGoviewProjectData( goviewProjectDataVO ) );
        }

        return list;
    }
}
