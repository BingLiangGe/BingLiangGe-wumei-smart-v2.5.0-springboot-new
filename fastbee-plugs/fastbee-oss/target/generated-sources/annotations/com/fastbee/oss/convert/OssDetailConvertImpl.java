package com.fastbee.oss.convert;

import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fastbee.oss.domain.OssDetail;
import com.fastbee.oss.vo.OssDetailVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T15:36:29+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class OssDetailConvertImpl implements OssDetailConvert {

    @Override
    public OssDetailVO convertOssDetailVO(OssDetail ossDetail) {
        if ( ossDetail == null ) {
            return null;
        }

        OssDetailVO ossDetailVO = new OssDetailVO();

        ossDetailVO.setId( ossDetail.getId() );
        ossDetailVO.setTenantId( ossDetail.getTenantId() );
        ossDetailVO.setTenantName( ossDetail.getTenantName() );
        ossDetailVO.setFileName( ossDetail.getFileName() );
        ossDetailVO.setOriginalName( ossDetail.getOriginalName() );
        ossDetailVO.setFileSuffix( ossDetail.getFileSuffix() );
        ossDetailVO.setUrl( ossDetail.getUrl() );
        ossDetailVO.setService( ossDetail.getService() );
        ossDetailVO.setDelFlag( ossDetail.getDelFlag() );
        ossDetailVO.setCreateBy( ossDetail.getCreateBy() );
        ossDetailVO.setCreateTime( ossDetail.getCreateTime() );
        ossDetailVO.setUpdateBy( ossDetail.getUpdateBy() );
        ossDetailVO.setUpdateTime( ossDetail.getUpdateTime() );
        ossDetailVO.setRemark( ossDetail.getRemark() );

        return ossDetailVO;
    }

    @Override
    public OssDetail convertOssDetail(OssDetailVO ossDetailVO) {
        if ( ossDetailVO == null ) {
            return null;
        }

        OssDetail.OssDetailBuilder ossDetail = OssDetail.builder();

        ossDetail.id( ossDetailVO.getId() );
        ossDetail.tenantId( ossDetailVO.getTenantId() );
        ossDetail.tenantName( ossDetailVO.getTenantName() );
        ossDetail.fileName( ossDetailVO.getFileName() );
        ossDetail.originalName( ossDetailVO.getOriginalName() );
        ossDetail.fileSuffix( ossDetailVO.getFileSuffix() );
        ossDetail.url( ossDetailVO.getUrl() );
        ossDetail.service( ossDetailVO.getService() );
        ossDetail.delFlag( ossDetailVO.getDelFlag() );
        ossDetail.createBy( ossDetailVO.getCreateBy() );
        ossDetail.createTime( ossDetailVO.getCreateTime() );
        ossDetail.updateBy( ossDetailVO.getUpdateBy() );
        ossDetail.updateTime( ossDetailVO.getUpdateTime() );
        ossDetail.remark( ossDetailVO.getRemark() );

        return ossDetail.build();
    }

    @Override
    public List<OssDetailVO> convertOssDetailVOList(List<OssDetail> ossDetailList) {
        if ( ossDetailList == null ) {
            return null;
        }

        List<OssDetailVO> list = new ArrayList<OssDetailVO>( ossDetailList.size() );
        for ( OssDetail ossDetail : ossDetailList ) {
            list.add( convertOssDetailVO( ossDetail ) );
        }

        return list;
    }

    @Override
    public List<OssDetail> convertOssDetailList(List<OssDetailVO> ossDetailVOList) {
        if ( ossDetailVOList == null ) {
            return null;
        }

        List<OssDetail> list = new ArrayList<OssDetail>( ossDetailVOList.size() );
        for ( OssDetailVO ossDetailVO : ossDetailVOList ) {
            list.add( convertOssDetail( ossDetailVO ) );
        }

        return list;
    }

    @Override
    public Page<OssDetailVO> convertOssDetailVOPage(Page<OssDetail> ossDetailPage) {
        if ( ossDetailPage == null ) {
            return null;
        }

        Page<OssDetailVO> page = new Page<OssDetailVO>();

        page.setPages( ossDetailPage.getPages() );
        page.setRecords( convertOssDetailVOList( ossDetailPage.getRecords() ) );
        page.setTotal( ossDetailPage.getTotal() );
        page.setSize( ossDetailPage.getSize() );
        page.setCurrent( ossDetailPage.getCurrent() );
        page.setSearchCount( ossDetailPage.isSearchCount() );
        page.setOptimizeCountSql( ossDetailPage.isOptimizeCountSql() );
        List<OrderItem> list1 = ossDetailPage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( ossDetailPage.getMaxLimit() );
        page.setCountId( ossDetailPage.getCountId() );

        return page;
    }

    @Override
    public Page<OssDetail> convertOssDetailPage(Page<OssDetailVO> ossDetailVOPage) {
        if ( ossDetailVOPage == null ) {
            return null;
        }

        Page<OssDetail> page = new Page<OssDetail>();

        page.setPages( ossDetailVOPage.getPages() );
        page.setRecords( convertOssDetailList( ossDetailVOPage.getRecords() ) );
        page.setTotal( ossDetailVOPage.getTotal() );
        page.setSize( ossDetailVOPage.getSize() );
        page.setCurrent( ossDetailVOPage.getCurrent() );
        page.setSearchCount( ossDetailVOPage.isSearchCount() );
        page.setOptimizeCountSql( ossDetailVOPage.isOptimizeCountSql() );
        List<OrderItem> list1 = ossDetailVOPage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( ossDetailVOPage.getMaxLimit() );
        page.setCountId( ossDetailVOPage.getCountId() );

        return page;
    }
}
