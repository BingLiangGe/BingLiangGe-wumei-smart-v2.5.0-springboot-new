package com.fastbee.iot.convert;

import com.fastbee.iot.domain.SocialUser;
import com.fastbee.iot.model.vo.SocialUserVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:21+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class SocialUserConvertImpl implements SocialUserConvert {

    @Override
    public SocialUserVO convertSocialUserVO(SocialUser socialUser) {
        if ( socialUser == null ) {
            return null;
        }

        SocialUserVO socialUserVO = new SocialUserVO();

        socialUserVO.setSocialUserId( socialUser.getSocialUserId() );
        socialUserVO.setUuid( socialUser.getUuid() );
        socialUserVO.setSource( socialUser.getSource() );
        socialUserVO.setAccessToken( socialUser.getAccessToken() );
        socialUserVO.setExpireIn( socialUser.getExpireIn() );
        socialUserVO.setRefreshToken( socialUser.getRefreshToken() );
        socialUserVO.setOpenId( socialUser.getOpenId() );
        socialUserVO.setUid( socialUser.getUid() );
        socialUserVO.setAccessCode( socialUser.getAccessCode() );
        socialUserVO.setUnionId( socialUser.getUnionId() );
        socialUserVO.setScope( socialUser.getScope() );
        socialUserVO.setTokenType( socialUser.getTokenType() );
        socialUserVO.setIdToken( socialUser.getIdToken() );
        socialUserVO.setMacAlgorithm( socialUser.getMacAlgorithm() );
        socialUserVO.setMacKey( socialUser.getMacKey() );
        socialUserVO.setCode( socialUser.getCode() );
        socialUserVO.setOauthToken( socialUser.getOauthToken() );
        socialUserVO.setOauthTokenSecret( socialUser.getOauthTokenSecret() );
        socialUserVO.setCreateTime( socialUser.getCreateTime() );
        socialUserVO.setCreateBy( socialUser.getCreateBy() );
        socialUserVO.setUpdateTime( socialUser.getUpdateTime() );
        socialUserVO.setUpdateBy( socialUser.getUpdateBy() );
        socialUserVO.setDelFlag( socialUser.getDelFlag() );
        socialUserVO.setStatus( socialUser.getStatus() );
        socialUserVO.setSysUserId( socialUser.getSysUserId() );
        socialUserVO.setUsername( socialUser.getUsername() );
        socialUserVO.setNickname( socialUser.getNickname() );
        socialUserVO.setAvatar( socialUser.getAvatar() );
        socialUserVO.setGender( socialUser.getGender() );
        socialUserVO.setSourceClient( socialUser.getSourceClient() );

        return socialUserVO;
    }

    @Override
    public SocialUser convertSocialUser(SocialUserVO socialUserVO) {
        if ( socialUserVO == null ) {
            return null;
        }

        SocialUser socialUser = new SocialUser();

        socialUser.setSocialUserId( socialUserVO.getSocialUserId() );
        socialUser.setUuid( socialUserVO.getUuid() );
        socialUser.setSource( socialUserVO.getSource() );
        socialUser.setAccessToken( socialUserVO.getAccessToken() );
        socialUser.setExpireIn( socialUserVO.getExpireIn() );
        socialUser.setRefreshToken( socialUserVO.getRefreshToken() );
        socialUser.setOpenId( socialUserVO.getOpenId() );
        socialUser.setUid( socialUserVO.getUid() );
        socialUser.setAccessCode( socialUserVO.getAccessCode() );
        socialUser.setUnionId( socialUserVO.getUnionId() );
        socialUser.setScope( socialUserVO.getScope() );
        socialUser.setTokenType( socialUserVO.getTokenType() );
        socialUser.setIdToken( socialUserVO.getIdToken() );
        socialUser.setMacAlgorithm( socialUserVO.getMacAlgorithm() );
        socialUser.setMacKey( socialUserVO.getMacKey() );
        socialUser.setCode( socialUserVO.getCode() );
        socialUser.setOauthToken( socialUserVO.getOauthToken() );
        socialUser.setOauthTokenSecret( socialUserVO.getOauthTokenSecret() );
        socialUser.setCreateTime( socialUserVO.getCreateTime() );
        socialUser.setCreateBy( socialUserVO.getCreateBy() );
        socialUser.setUpdateTime( socialUserVO.getUpdateTime() );
        socialUser.setUpdateBy( socialUserVO.getUpdateBy() );
        socialUser.setDelFlag( socialUserVO.getDelFlag() );
        socialUser.setStatus( socialUserVO.getStatus() );
        socialUser.setSysUserId( socialUserVO.getSysUserId() );
        socialUser.setUsername( socialUserVO.getUsername() );
        socialUser.setNickname( socialUserVO.getNickname() );
        socialUser.setAvatar( socialUserVO.getAvatar() );
        socialUser.setGender( socialUserVO.getGender() );
        socialUser.setSourceClient( socialUserVO.getSourceClient() );

        return socialUser;
    }

    @Override
    public List<SocialUserVO> convertSocialUserVOList(List<SocialUser> socialUserList) {
        if ( socialUserList == null ) {
            return null;
        }

        List<SocialUserVO> list = new ArrayList<SocialUserVO>( socialUserList.size() );
        for ( SocialUser socialUser : socialUserList ) {
            list.add( convertSocialUserVO( socialUser ) );
        }

        return list;
    }

    @Override
    public List<SocialUser> convertSocialUserList(List<SocialUserVO> socialUserVOList) {
        if ( socialUserVOList == null ) {
            return null;
        }

        List<SocialUser> list = new ArrayList<SocialUser>( socialUserVOList.size() );
        for ( SocialUserVO socialUserVO : socialUserVOList ) {
            list.add( convertSocialUser( socialUserVO ) );
        }

        return list;
    }
}
