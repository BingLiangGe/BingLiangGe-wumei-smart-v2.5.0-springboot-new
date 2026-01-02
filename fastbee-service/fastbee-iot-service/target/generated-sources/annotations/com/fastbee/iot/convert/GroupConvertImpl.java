package com.fastbee.iot.convert;

import com.fastbee.iot.domain.Group;
import com.fastbee.iot.model.vo.GroupVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:21+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class GroupConvertImpl implements GroupConvert {

    @Override
    public GroupVO convertGroupVO(Group group) {
        if ( group == null ) {
            return null;
        }

        GroupVO groupVO = new GroupVO();

        groupVO.setGroupId( group.getGroupId() );
        groupVO.setGroupName( group.getGroupName() );
        groupVO.setGroupOrder( group.getGroupOrder() );
        groupVO.setUserId( group.getUserId() );
        groupVO.setUserName( group.getUserName() );
        groupVO.setDelFlag( group.getDelFlag() );
        groupVO.setCreateBy( group.getCreateBy() );
        groupVO.setCreateTime( group.getCreateTime() );
        groupVO.setUpdateBy( group.getUpdateBy() );
        groupVO.setUpdateTime( group.getUpdateTime() );
        groupVO.setRemark( group.getRemark() );

        return groupVO;
    }

    @Override
    public Group convertGroup(GroupVO groupVO) {
        if ( groupVO == null ) {
            return null;
        }

        Group group = new Group();

        group.setCreateBy( groupVO.getCreateBy() );
        group.setCreateTime( groupVO.getCreateTime() );
        group.setUpdateBy( groupVO.getUpdateBy() );
        group.setUpdateTime( groupVO.getUpdateTime() );
        group.setRemark( groupVO.getRemark() );
        group.setGroupId( groupVO.getGroupId() );
        group.setGroupName( groupVO.getGroupName() );
        group.setGroupOrder( groupVO.getGroupOrder() );
        group.setUserId( groupVO.getUserId() );
        group.setUserName( groupVO.getUserName() );
        group.setDelFlag( groupVO.getDelFlag() );

        return group;
    }

    @Override
    public List<GroupVO> convertGroupVOList(List<Group> groupList) {
        if ( groupList == null ) {
            return null;
        }

        List<GroupVO> list = new ArrayList<GroupVO>( groupList.size() );
        for ( Group group : groupList ) {
            list.add( convertGroupVO( group ) );
        }

        return list;
    }

    @Override
    public List<Group> convertGroupList(List<GroupVO> groupVOList) {
        if ( groupVOList == null ) {
            return null;
        }

        List<Group> list = new ArrayList<Group>( groupVOList.size() );
        for ( GroupVO groupVO : groupVOList ) {
            list.add( convertGroup( groupVO ) );
        }

        return list;
    }
}
