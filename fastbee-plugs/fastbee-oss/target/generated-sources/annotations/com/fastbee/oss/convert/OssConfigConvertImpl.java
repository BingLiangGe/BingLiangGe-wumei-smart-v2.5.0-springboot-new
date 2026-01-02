package com.fastbee.oss.convert;

import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fastbee.oss.domain.OssConfig;
import com.fastbee.oss.vo.OssConfigVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T15:36:29+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class OssConfigConvertImpl implements OssConfigConvert {

    @Override
    public OssConfigVO convertOssConfigVO(OssConfig ossConfig) {
        if ( ossConfig == null ) {
            return null;
        }

        OssConfigVO ossConfigVO = new OssConfigVO();

        ossConfigVO.setId( ossConfig.getId() );
        ossConfigVO.setTenantId( ossConfig.getTenantId() );
        ossConfigVO.setTenantName( ossConfig.getTenantName() );
        ossConfigVO.setConfigKey( ossConfig.getConfigKey() );
        ossConfigVO.setAccessKey( ossConfig.getAccessKey() );
        ossConfigVO.setSecretKey( ossConfig.getSecretKey() );
        ossConfigVO.setBucketName( ossConfig.getBucketName() );
        ossConfigVO.setPrefix( ossConfig.getPrefix() );
        ossConfigVO.setEndpoint( ossConfig.getEndpoint() );
        ossConfigVO.setDomainAlias( ossConfig.getDomainAlias() );
        ossConfigVO.setIsHttps( ossConfig.getIsHttps() );
        ossConfigVO.setRegion( ossConfig.getRegion() );
        ossConfigVO.setAccessPolicy( ossConfig.getAccessPolicy() );
        ossConfigVO.setStatus( ossConfig.getStatus() );
        ossConfigVO.setExt1( ossConfig.getExt1() );
        ossConfigVO.setDelFlag( ossConfig.getDelFlag() );
        ossConfigVO.setCreateBy( ossConfig.getCreateBy() );
        ossConfigVO.setCreateTime( ossConfig.getCreateTime() );
        ossConfigVO.setUpdateBy( ossConfig.getUpdateBy() );
        ossConfigVO.setUpdateTime( ossConfig.getUpdateTime() );
        ossConfigVO.setRemark( ossConfig.getRemark() );

        return ossConfigVO;
    }

    @Override
    public OssConfig convertOssConfig(OssConfigVO ossConfigVO) {
        if ( ossConfigVO == null ) {
            return null;
        }

        OssConfig ossConfig = new OssConfig();

        ossConfig.setId( ossConfigVO.getId() );
        ossConfig.setTenantId( ossConfigVO.getTenantId() );
        ossConfig.setTenantName( ossConfigVO.getTenantName() );
        ossConfig.setConfigKey( ossConfigVO.getConfigKey() );
        ossConfig.setAccessKey( ossConfigVO.getAccessKey() );
        ossConfig.setSecretKey( ossConfigVO.getSecretKey() );
        ossConfig.setBucketName( ossConfigVO.getBucketName() );
        ossConfig.setPrefix( ossConfigVO.getPrefix() );
        ossConfig.setEndpoint( ossConfigVO.getEndpoint() );
        ossConfig.setDomainAlias( ossConfigVO.getDomainAlias() );
        ossConfig.setIsHttps( ossConfigVO.getIsHttps() );
        ossConfig.setRegion( ossConfigVO.getRegion() );
        ossConfig.setAccessPolicy( ossConfigVO.getAccessPolicy() );
        ossConfig.setStatus( ossConfigVO.getStatus() );
        ossConfig.setExt1( ossConfigVO.getExt1() );
        ossConfig.setDelFlag( ossConfigVO.getDelFlag() );
        ossConfig.setCreateBy( ossConfigVO.getCreateBy() );
        ossConfig.setCreateTime( ossConfigVO.getCreateTime() );
        ossConfig.setUpdateBy( ossConfigVO.getUpdateBy() );
        ossConfig.setUpdateTime( ossConfigVO.getUpdateTime() );
        ossConfig.setRemark( ossConfigVO.getRemark() );

        return ossConfig;
    }

    @Override
    public List<OssConfigVO> convertOssConfigVOList(List<OssConfig> ossConfigList) {
        if ( ossConfigList == null ) {
            return null;
        }

        List<OssConfigVO> list = new ArrayList<OssConfigVO>( ossConfigList.size() );
        for ( OssConfig ossConfig : ossConfigList ) {
            list.add( convertOssConfigVO( ossConfig ) );
        }

        return list;
    }

    @Override
    public List<OssConfig> convertOssConfigList(List<OssConfigVO> ossConfigVOList) {
        if ( ossConfigVOList == null ) {
            return null;
        }

        List<OssConfig> list = new ArrayList<OssConfig>( ossConfigVOList.size() );
        for ( OssConfigVO ossConfigVO : ossConfigVOList ) {
            list.add( convertOssConfig( ossConfigVO ) );
        }

        return list;
    }

    @Override
    public Page<OssConfigVO> convertOssConfigVOPage(Page<OssConfig> ossConfigPage) {
        if ( ossConfigPage == null ) {
            return null;
        }

        Page<OssConfigVO> page = new Page<OssConfigVO>();

        page.setPages( ossConfigPage.getPages() );
        page.setRecords( convertOssConfigVOList( ossConfigPage.getRecords() ) );
        page.setTotal( ossConfigPage.getTotal() );
        page.setSize( ossConfigPage.getSize() );
        page.setCurrent( ossConfigPage.getCurrent() );
        page.setSearchCount( ossConfigPage.isSearchCount() );
        page.setOptimizeCountSql( ossConfigPage.isOptimizeCountSql() );
        List<OrderItem> list1 = ossConfigPage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( ossConfigPage.getMaxLimit() );
        page.setCountId( ossConfigPage.getCountId() );

        return page;
    }

    @Override
    public Page<OssConfig> convertOssConfigPage(Page<OssConfigVO> ossConfigVOPage) {
        if ( ossConfigVOPage == null ) {
            return null;
        }

        Page<OssConfig> page = new Page<OssConfig>();

        page.setPages( ossConfigVOPage.getPages() );
        page.setRecords( convertOssConfigList( ossConfigVOPage.getRecords() ) );
        page.setTotal( ossConfigVOPage.getTotal() );
        page.setSize( ossConfigVOPage.getSize() );
        page.setCurrent( ossConfigVOPage.getCurrent() );
        page.setSearchCount( ossConfigVOPage.isSearchCount() );
        page.setOptimizeCountSql( ossConfigVOPage.isOptimizeCountSql() );
        List<OrderItem> list1 = ossConfigVOPage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( ossConfigVOPage.getMaxLimit() );
        page.setCountId( ossConfigVOPage.getCountId() );

        return page;
    }
}
