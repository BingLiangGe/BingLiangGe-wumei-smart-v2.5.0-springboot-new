package com.fastbee.iot.convert;

import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fastbee.iot.domain.ThingsModelTemplate;
import com.fastbee.iot.model.vo.ThingsModelTemplateVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:21+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class ThingsModelTemplateConvertImpl implements ThingsModelTemplateConvert {

    @Override
    public ThingsModelTemplateVO convertThingsModelTemplateVO(ThingsModelTemplate thingsModelTemplate) {
        if ( thingsModelTemplate == null ) {
            return null;
        }

        ThingsModelTemplateVO thingsModelTemplateVO = new ThingsModelTemplateVO();

        thingsModelTemplateVO.setPageNum( thingsModelTemplate.getPageNum() );
        thingsModelTemplateVO.setPageSize( thingsModelTemplate.getPageSize() );
        thingsModelTemplateVO.setTemplateId( thingsModelTemplate.getTemplateId() );
        thingsModelTemplateVO.setTemplateName( thingsModelTemplate.getTemplateName() );
        thingsModelTemplateVO.setTenantId( thingsModelTemplate.getTenantId() );
        thingsModelTemplateVO.setTenantName( thingsModelTemplate.getTenantName() );
        thingsModelTemplateVO.setIdentifier( thingsModelTemplate.getIdentifier() );
        thingsModelTemplateVO.setType( thingsModelTemplate.getType() );
        thingsModelTemplateVO.setDatatype( thingsModelTemplate.getDatatype() );
        thingsModelTemplateVO.setSpecs( thingsModelTemplate.getSpecs() );
        thingsModelTemplateVO.setIsSys( thingsModelTemplate.getIsSys() );
        thingsModelTemplateVO.setIsChart( thingsModelTemplate.getIsChart() );
        thingsModelTemplateVO.setIsMonitor( thingsModelTemplate.getIsMonitor() );
        thingsModelTemplateVO.setIsHistory( thingsModelTemplate.getIsHistory() );
        thingsModelTemplateVO.setIsReadonly( thingsModelTemplate.getIsReadonly() );
        thingsModelTemplateVO.setIsSharePerm( thingsModelTemplate.getIsSharePerm() );
        thingsModelTemplateVO.setModelOrder( thingsModelTemplate.getModelOrder() );
        thingsModelTemplateVO.setDelFlag( thingsModelTemplate.getDelFlag() );
        thingsModelTemplateVO.setCreateBy( thingsModelTemplate.getCreateBy() );
        thingsModelTemplateVO.setCreateTime( thingsModelTemplate.getCreateTime() );
        thingsModelTemplateVO.setUpdateBy( thingsModelTemplate.getUpdateBy() );
        thingsModelTemplateVO.setUpdateTime( thingsModelTemplate.getUpdateTime() );
        thingsModelTemplateVO.setRemark( thingsModelTemplate.getRemark() );
        thingsModelTemplateVO.setFormula( thingsModelTemplate.getFormula() );
        thingsModelTemplateVO.setIsApp( thingsModelTemplate.getIsApp() );

        return thingsModelTemplateVO;
    }

    @Override
    public ThingsModelTemplate convertThingsModelTemplate(ThingsModelTemplateVO thingsModelTemplateVO) {
        if ( thingsModelTemplateVO == null ) {
            return null;
        }

        ThingsModelTemplate thingsModelTemplate = new ThingsModelTemplate();

        thingsModelTemplate.setPageNum( thingsModelTemplateVO.getPageNum() );
        thingsModelTemplate.setPageSize( thingsModelTemplateVO.getPageSize() );
        thingsModelTemplate.setCreateBy( thingsModelTemplateVO.getCreateBy() );
        thingsModelTemplate.setCreateTime( thingsModelTemplateVO.getCreateTime() );
        thingsModelTemplate.setUpdateBy( thingsModelTemplateVO.getUpdateBy() );
        thingsModelTemplate.setUpdateTime( thingsModelTemplateVO.getUpdateTime() );
        thingsModelTemplate.setRemark( thingsModelTemplateVO.getRemark() );
        thingsModelTemplate.setTemplateId( thingsModelTemplateVO.getTemplateId() );
        thingsModelTemplate.setTemplateName( thingsModelTemplateVO.getTemplateName() );
        thingsModelTemplate.setTenantId( thingsModelTemplateVO.getTenantId() );
        thingsModelTemplate.setTenantName( thingsModelTemplateVO.getTenantName() );
        thingsModelTemplate.setIdentifier( thingsModelTemplateVO.getIdentifier() );
        thingsModelTemplate.setType( thingsModelTemplateVO.getType() );
        thingsModelTemplate.setDatatype( thingsModelTemplateVO.getDatatype() );
        thingsModelTemplate.setSpecs( thingsModelTemplateVO.getSpecs() );
        thingsModelTemplate.setIsSys( thingsModelTemplateVO.getIsSys() );
        thingsModelTemplate.setIsChart( thingsModelTemplateVO.getIsChart() );
        thingsModelTemplate.setIsMonitor( thingsModelTemplateVO.getIsMonitor() );
        thingsModelTemplate.setIsHistory( thingsModelTemplateVO.getIsHistory() );
        thingsModelTemplate.setIsReadonly( thingsModelTemplateVO.getIsReadonly() );
        thingsModelTemplate.setIsSharePerm( thingsModelTemplateVO.getIsSharePerm() );
        thingsModelTemplate.setModelOrder( thingsModelTemplateVO.getModelOrder() );
        thingsModelTemplate.setDelFlag( thingsModelTemplateVO.getDelFlag() );
        thingsModelTemplate.setFormula( thingsModelTemplateVO.getFormula() );
        thingsModelTemplate.setIsApp( thingsModelTemplateVO.getIsApp() );

        return thingsModelTemplate;
    }

    @Override
    public List<ThingsModelTemplateVO> convertThingsModelTemplateVOList(List<ThingsModelTemplate> thingsModelTemplateList) {
        if ( thingsModelTemplateList == null ) {
            return null;
        }

        List<ThingsModelTemplateVO> list = new ArrayList<ThingsModelTemplateVO>( thingsModelTemplateList.size() );
        for ( ThingsModelTemplate thingsModelTemplate : thingsModelTemplateList ) {
            list.add( convertThingsModelTemplateVO( thingsModelTemplate ) );
        }

        return list;
    }

    @Override
    public List<ThingsModelTemplate> convertThingsModelTemplateList(List<ThingsModelTemplateVO> thingsModelTemplateVOList) {
        if ( thingsModelTemplateVOList == null ) {
            return null;
        }

        List<ThingsModelTemplate> list = new ArrayList<ThingsModelTemplate>( thingsModelTemplateVOList.size() );
        for ( ThingsModelTemplateVO thingsModelTemplateVO : thingsModelTemplateVOList ) {
            list.add( convertThingsModelTemplate( thingsModelTemplateVO ) );
        }

        return list;
    }

    @Override
    public Page<ThingsModelTemplateVO> convertThingsModelTemplateVOPage(Page<ThingsModelTemplate> thingsModelTemplatePage) {
        if ( thingsModelTemplatePage == null ) {
            return null;
        }

        Page<ThingsModelTemplateVO> page = new Page<ThingsModelTemplateVO>();

        page.setPages( thingsModelTemplatePage.getPages() );
        page.setRecords( convertThingsModelTemplateVOList( thingsModelTemplatePage.getRecords() ) );
        page.setTotal( thingsModelTemplatePage.getTotal() );
        page.setSize( thingsModelTemplatePage.getSize() );
        page.setCurrent( thingsModelTemplatePage.getCurrent() );
        page.setSearchCount( thingsModelTemplatePage.isSearchCount() );
        page.setOptimizeCountSql( thingsModelTemplatePage.isOptimizeCountSql() );
        List<OrderItem> list1 = thingsModelTemplatePage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( thingsModelTemplatePage.getMaxLimit() );
        page.setCountId( thingsModelTemplatePage.getCountId() );

        return page;
    }
}
