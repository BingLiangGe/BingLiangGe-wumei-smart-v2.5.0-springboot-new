package com.fastbee.iot.convert;

import com.fastbee.iot.domain.GoviewProject;
import com.fastbee.iot.model.vo.GoviewProjectVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:22+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class GoviewProjectConvertImpl implements GoviewProjectConvert {

    @Override
    public GoviewProjectVO convertGoviewProjectVO(GoviewProject goviewProject) {
        if ( goviewProject == null ) {
            return null;
        }

        GoviewProjectVO goviewProjectVO = new GoviewProjectVO();

        goviewProjectVO.setId( goviewProject.getId() );
        goviewProjectVO.setProjectName( goviewProject.getProjectName() );
        goviewProjectVO.setState( goviewProject.getState() );
        goviewProjectVO.setIndexImage( goviewProject.getIndexImage() );
        goviewProjectVO.setDelFlag( goviewProject.getDelFlag() );
        goviewProjectVO.setCreateTime( goviewProject.getCreateTime() );
        goviewProjectVO.setCreateBy( goviewProject.getCreateBy() );
        goviewProjectVO.setUpdateTime( goviewProject.getUpdateTime() );
        goviewProjectVO.setRemarks( goviewProject.getRemarks() );
        goviewProjectVO.setTenantId( goviewProject.getTenantId() );
        goviewProjectVO.setTenantName( goviewProject.getTenantName() );

        return goviewProjectVO;
    }

    @Override
    public GoviewProject convertGoviewProject(GoviewProjectVO goviewProjectVO) {
        if ( goviewProjectVO == null ) {
            return null;
        }

        GoviewProject goviewProject = new GoviewProject();

        goviewProject.setId( goviewProjectVO.getId() );
        goviewProject.setProjectName( goviewProjectVO.getProjectName() );
        goviewProject.setState( goviewProjectVO.getState() );
        goviewProject.setIndexImage( goviewProjectVO.getIndexImage() );
        goviewProject.setDelFlag( goviewProjectVO.getDelFlag() );
        goviewProject.setCreateTime( goviewProjectVO.getCreateTime() );
        goviewProject.setCreateBy( goviewProjectVO.getCreateBy() );
        goviewProject.setUpdateTime( goviewProjectVO.getUpdateTime() );
        goviewProject.setRemarks( goviewProjectVO.getRemarks() );
        goviewProject.setTenantId( goviewProjectVO.getTenantId() );
        goviewProject.setTenantName( goviewProjectVO.getTenantName() );

        return goviewProject;
    }

    @Override
    public List<GoviewProjectVO> convertGoviewProjectVOList(List<GoviewProject> goviewProjectList) {
        if ( goviewProjectList == null ) {
            return null;
        }

        List<GoviewProjectVO> list = new ArrayList<GoviewProjectVO>( goviewProjectList.size() );
        for ( GoviewProject goviewProject : goviewProjectList ) {
            list.add( convertGoviewProjectVO( goviewProject ) );
        }

        return list;
    }

    @Override
    public List<GoviewProject> convertGoviewProjectList(List<GoviewProjectVO> goviewProjectVOList) {
        if ( goviewProjectVOList == null ) {
            return null;
        }

        List<GoviewProject> list = new ArrayList<GoviewProject>( goviewProjectVOList.size() );
        for ( GoviewProjectVO goviewProjectVO : goviewProjectVOList ) {
            list.add( convertGoviewProject( goviewProjectVO ) );
        }

        return list;
    }
}
