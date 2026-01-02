package com.fastbee.iot.convert;

import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fastbee.iot.domain.SocialPlatform;
import com.fastbee.iot.model.vo.SocialPlatformVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:21+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class SocialPlatformConvertImpl implements SocialPlatformConvert {

    @Override
    public SocialPlatformVO convertSocialPlatformVO(SocialPlatform socialPlatform) {
        if ( socialPlatform == null ) {
            return null;
        }

        SocialPlatformVO socialPlatformVO = new SocialPlatformVO();

        socialPlatformVO.setSocialPlatformId( socialPlatform.getSocialPlatformId() );
        socialPlatformVO.setPlatform( socialPlatform.getPlatform() );
        socialPlatformVO.setStatus( socialPlatform.getStatus() );
        socialPlatformVO.setClientId( socialPlatform.getClientId() );
        socialPlatformVO.setSecretKey( socialPlatform.getSecretKey() );
        socialPlatformVO.setRedirectUri( socialPlatform.getRedirectUri() );
        socialPlatformVO.setDelFlag( socialPlatform.getDelFlag() );
        socialPlatformVO.setCreateBy( socialPlatform.getCreateBy() );
        socialPlatformVO.setCreateTime( socialPlatform.getCreateTime() );
        socialPlatformVO.setUpdateTime( socialPlatform.getUpdateTime() );
        socialPlatformVO.setUpdateBy( socialPlatform.getUpdateBy() );
        socialPlatformVO.setRemark( socialPlatform.getRemark() );
        socialPlatformVO.setBindUri( socialPlatform.getBindUri() );
        socialPlatformVO.setRedirectLoginUri( socialPlatform.getRedirectLoginUri() );
        socialPlatformVO.setErrorMsgUri( socialPlatform.getErrorMsgUri() );

        return socialPlatformVO;
    }

    @Override
    public SocialPlatform convertSocialPlatform(SocialPlatformVO socialPlatformVO) {
        if ( socialPlatformVO == null ) {
            return null;
        }

        SocialPlatform socialPlatform = new SocialPlatform();

        socialPlatform.setCreateBy( socialPlatformVO.getCreateBy() );
        socialPlatform.setCreateTime( socialPlatformVO.getCreateTime() );
        socialPlatform.setUpdateBy( socialPlatformVO.getUpdateBy() );
        socialPlatform.setUpdateTime( socialPlatformVO.getUpdateTime() );
        socialPlatform.setRemark( socialPlatformVO.getRemark() );
        socialPlatform.setSocialPlatformId( socialPlatformVO.getSocialPlatformId() );
        socialPlatform.setPlatform( socialPlatformVO.getPlatform() );
        socialPlatform.setStatus( socialPlatformVO.getStatus() );
        socialPlatform.setClientId( socialPlatformVO.getClientId() );
        socialPlatform.setSecretKey( socialPlatformVO.getSecretKey() );
        socialPlatform.setRedirectUri( socialPlatformVO.getRedirectUri() );
        socialPlatform.setDelFlag( socialPlatformVO.getDelFlag() );
        socialPlatform.setBindUri( socialPlatformVO.getBindUri() );
        socialPlatform.setRedirectLoginUri( socialPlatformVO.getRedirectLoginUri() );
        socialPlatform.setErrorMsgUri( socialPlatformVO.getErrorMsgUri() );

        return socialPlatform;
    }

    @Override
    public List<SocialPlatformVO> convertSocialPlatformVOList(List<SocialPlatform> socialPlatformList) {
        if ( socialPlatformList == null ) {
            return null;
        }

        List<SocialPlatformVO> list = new ArrayList<SocialPlatformVO>( socialPlatformList.size() );
        for ( SocialPlatform socialPlatform : socialPlatformList ) {
            list.add( convertSocialPlatformVO( socialPlatform ) );
        }

        return list;
    }

    @Override
    public List<SocialPlatform> convertSocialPlatformList(List<SocialPlatformVO> socialPlatformVOList) {
        if ( socialPlatformVOList == null ) {
            return null;
        }

        List<SocialPlatform> list = new ArrayList<SocialPlatform>( socialPlatformVOList.size() );
        for ( SocialPlatformVO socialPlatformVO : socialPlatformVOList ) {
            list.add( convertSocialPlatform( socialPlatformVO ) );
        }

        return list;
    }

    @Override
    public Page<SocialPlatformVO> convertSocialPlatformPage(Page<SocialPlatform> socialPlatformPage) {
        if ( socialPlatformPage == null ) {
            return null;
        }

        Page<SocialPlatformVO> page = new Page<SocialPlatformVO>();

        page.setPages( socialPlatformPage.getPages() );
        page.setRecords( convertSocialPlatformVOList( socialPlatformPage.getRecords() ) );
        page.setTotal( socialPlatformPage.getTotal() );
        page.setSize( socialPlatformPage.getSize() );
        page.setCurrent( socialPlatformPage.getCurrent() );
        page.setSearchCount( socialPlatformPage.isSearchCount() );
        page.setOptimizeCountSql( socialPlatformPage.isOptimizeCountSql() );
        List<OrderItem> list1 = socialPlatformPage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( socialPlatformPage.getMaxLimit() );
        page.setCountId( socialPlatformPage.getCountId() );

        return page;
    }
}
