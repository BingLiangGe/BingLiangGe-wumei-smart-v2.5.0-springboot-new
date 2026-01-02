package com.fastbee.oauth.convert;

import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fastbee.oauth.domain.OauthClientDetails;
import com.fastbee.oauth.vo.OauthClientDetailsVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:14+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class OauthClientDetailsConvertImpl implements OauthClientDetailsConvert {

    @Override
    public OauthClientDetailsVO convertOauthClientDetailsVO(OauthClientDetails oauthClientDetails) {
        if ( oauthClientDetails == null ) {
            return null;
        }

        OauthClientDetailsVO oauthClientDetailsVO = new OauthClientDetailsVO();

        oauthClientDetailsVO.setId( oauthClientDetails.getId() );
        oauthClientDetailsVO.setClientId( oauthClientDetails.getClientId() );
        oauthClientDetailsVO.setResourceIds( oauthClientDetails.getResourceIds() );
        oauthClientDetailsVO.setClientSecret( oauthClientDetails.getClientSecret() );
        oauthClientDetailsVO.setScope( oauthClientDetails.getScope() );
        oauthClientDetailsVO.setAuthorizedGrantTypes( oauthClientDetails.getAuthorizedGrantTypes() );
        oauthClientDetailsVO.setWebServerRedirectUri( oauthClientDetails.getWebServerRedirectUri() );
        oauthClientDetailsVO.setAuthorities( oauthClientDetails.getAuthorities() );
        oauthClientDetailsVO.setAccessTokenValidity( oauthClientDetails.getAccessTokenValidity() );
        oauthClientDetailsVO.setRefreshTokenValidity( oauthClientDetails.getRefreshTokenValidity() );
        oauthClientDetailsVO.setAdditionalInformation( oauthClientDetails.getAdditionalInformation() );
        oauthClientDetailsVO.setAutoapprove( oauthClientDetails.getAutoapprove() );
        if ( oauthClientDetails.getType() != null ) {
            oauthClientDetailsVO.setType( oauthClientDetails.getType().longValue() );
        }
        if ( oauthClientDetails.getStatus() != null ) {
            oauthClientDetailsVO.setStatus( oauthClientDetails.getStatus().longValue() );
        }
        oauthClientDetailsVO.setIcon( oauthClientDetails.getIcon() );
        oauthClientDetailsVO.setCloudSkillId( oauthClientDetails.getCloudSkillId() );
        oauthClientDetailsVO.setTenantId( oauthClientDetails.getTenantId() );
        oauthClientDetailsVO.setTenantName( oauthClientDetails.getTenantName() );

        return oauthClientDetailsVO;
    }

    @Override
    public OauthClientDetails convertOauthClientDetails(OauthClientDetailsVO oauthClientDetailsVO) {
        if ( oauthClientDetailsVO == null ) {
            return null;
        }

        OauthClientDetails oauthClientDetails = new OauthClientDetails();

        oauthClientDetails.setId( oauthClientDetailsVO.getId() );
        oauthClientDetails.setClientId( oauthClientDetailsVO.getClientId() );
        oauthClientDetails.setResourceIds( oauthClientDetailsVO.getResourceIds() );
        oauthClientDetails.setClientSecret( oauthClientDetailsVO.getClientSecret() );
        oauthClientDetails.setScope( oauthClientDetailsVO.getScope() );
        oauthClientDetails.setAuthorizedGrantTypes( oauthClientDetailsVO.getAuthorizedGrantTypes() );
        oauthClientDetails.setWebServerRedirectUri( oauthClientDetailsVO.getWebServerRedirectUri() );
        oauthClientDetails.setAuthorities( oauthClientDetailsVO.getAuthorities() );
        oauthClientDetails.setAccessTokenValidity( oauthClientDetailsVO.getAccessTokenValidity() );
        oauthClientDetails.setRefreshTokenValidity( oauthClientDetailsVO.getRefreshTokenValidity() );
        oauthClientDetails.setAdditionalInformation( oauthClientDetailsVO.getAdditionalInformation() );
        oauthClientDetails.setAutoapprove( oauthClientDetailsVO.getAutoapprove() );
        if ( oauthClientDetailsVO.getType() != null ) {
            oauthClientDetails.setType( oauthClientDetailsVO.getType().intValue() );
        }
        if ( oauthClientDetailsVO.getStatus() != null ) {
            oauthClientDetails.setStatus( oauthClientDetailsVO.getStatus().intValue() );
        }
        oauthClientDetails.setIcon( oauthClientDetailsVO.getIcon() );
        oauthClientDetails.setCloudSkillId( oauthClientDetailsVO.getCloudSkillId() );
        oauthClientDetails.setTenantId( oauthClientDetailsVO.getTenantId() );
        oauthClientDetails.setTenantName( oauthClientDetailsVO.getTenantName() );

        return oauthClientDetails;
    }

    @Override
    public List<OauthClientDetailsVO> convertOauthClientDetailsVOList(List<OauthClientDetails> oauthClientDetailsList) {
        if ( oauthClientDetailsList == null ) {
            return null;
        }

        List<OauthClientDetailsVO> list = new ArrayList<OauthClientDetailsVO>( oauthClientDetailsList.size() );
        for ( OauthClientDetails oauthClientDetails : oauthClientDetailsList ) {
            list.add( convertOauthClientDetailsVO( oauthClientDetails ) );
        }

        return list;
    }

    @Override
    public List<OauthClientDetails> convertOauthClientDetailsList(List<OauthClientDetailsVO> oauthClientDetailsVOList) {
        if ( oauthClientDetailsVOList == null ) {
            return null;
        }

        List<OauthClientDetails> list = new ArrayList<OauthClientDetails>( oauthClientDetailsVOList.size() );
        for ( OauthClientDetailsVO oauthClientDetailsVO : oauthClientDetailsVOList ) {
            list.add( convertOauthClientDetails( oauthClientDetailsVO ) );
        }

        return list;
    }

    @Override
    public Page<OauthClientDetailsVO> convertOauthClientDetailsVOPage(Page<OauthClientDetails> oauthClientDetailsPage) {
        if ( oauthClientDetailsPage == null ) {
            return null;
        }

        Page<OauthClientDetailsVO> page = new Page<OauthClientDetailsVO>();

        page.setPages( oauthClientDetailsPage.getPages() );
        page.setRecords( convertOauthClientDetailsVOList( oauthClientDetailsPage.getRecords() ) );
        page.setTotal( oauthClientDetailsPage.getTotal() );
        page.setSize( oauthClientDetailsPage.getSize() );
        page.setCurrent( oauthClientDetailsPage.getCurrent() );
        page.setSearchCount( oauthClientDetailsPage.isSearchCount() );
        page.setOptimizeCountSql( oauthClientDetailsPage.isOptimizeCountSql() );
        List<OrderItem> list1 = oauthClientDetailsPage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( oauthClientDetailsPage.getMaxLimit() );
        page.setCountId( oauthClientDetailsPage.getCountId() );

        return page;
    }

    @Override
    public Page<OauthClientDetails> convertOauthClientDetailsPage(Page<OauthClientDetailsVO> oauthClientDetailsVOPage) {
        if ( oauthClientDetailsVOPage == null ) {
            return null;
        }

        Page<OauthClientDetails> page = new Page<OauthClientDetails>();

        page.setPages( oauthClientDetailsVOPage.getPages() );
        page.setRecords( convertOauthClientDetailsList( oauthClientDetailsVOPage.getRecords() ) );
        page.setTotal( oauthClientDetailsVOPage.getTotal() );
        page.setSize( oauthClientDetailsVOPage.getSize() );
        page.setCurrent( oauthClientDetailsVOPage.getCurrent() );
        page.setSearchCount( oauthClientDetailsVOPage.isSearchCount() );
        page.setOptimizeCountSql( oauthClientDetailsVOPage.isOptimizeCountSql() );
        List<OrderItem> list1 = oauthClientDetailsVOPage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( oauthClientDetailsVOPage.getMaxLimit() );
        page.setCountId( oauthClientDetailsVOPage.getCountId() );

        return page;
    }
}
