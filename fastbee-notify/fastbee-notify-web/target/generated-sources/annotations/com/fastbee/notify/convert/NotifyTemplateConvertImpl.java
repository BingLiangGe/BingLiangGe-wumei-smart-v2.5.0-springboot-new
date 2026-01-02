package com.fastbee.notify.convert;

import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fastbee.notify.domain.NotifyTemplate;
import com.fastbee.notify.vo.NotifyTemplateVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:14+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class NotifyTemplateConvertImpl implements NotifyTemplateConvert {

    @Override
    public NotifyTemplateVO convertNotifyTemplateVO(NotifyTemplate notifyTemplate) {
        if ( notifyTemplate == null ) {
            return null;
        }

        NotifyTemplateVO notifyTemplateVO = new NotifyTemplateVO();

        notifyTemplateVO.setId( notifyTemplate.getId() );
        notifyTemplateVO.setName( notifyTemplate.getName() );
        notifyTemplateVO.setServiceCode( notifyTemplate.getServiceCode() );
        notifyTemplateVO.setChannelId( notifyTemplate.getChannelId() );
        notifyTemplateVO.setChannelType( notifyTemplate.getChannelType() );
        notifyTemplateVO.setProvider( notifyTemplate.getProvider() );
        notifyTemplateVO.setMsgParams( notifyTemplate.getMsgParams() );
        notifyTemplateVO.setStatus( notifyTemplate.getStatus() );
        notifyTemplateVO.setCreateBy( notifyTemplate.getCreateBy() );
        notifyTemplateVO.setCreateTime( notifyTemplate.getCreateTime() );
        notifyTemplateVO.setUpdateBy( notifyTemplate.getUpdateBy() );
        notifyTemplateVO.setUpdateTime( notifyTemplate.getUpdateTime() );
        notifyTemplateVO.setDelFlag( notifyTemplate.getDelFlag() );
        notifyTemplateVO.setTenantId( notifyTemplate.getTenantId() );
        notifyTemplateVO.setTenantName( notifyTemplate.getTenantName() );

        return notifyTemplateVO;
    }

    @Override
    public NotifyTemplate convertNotifyTemplate(NotifyTemplateVO notifyTemplateVO) {
        if ( notifyTemplateVO == null ) {
            return null;
        }

        NotifyTemplate notifyTemplate = new NotifyTemplate();

        notifyTemplate.setId( notifyTemplateVO.getId() );
        notifyTemplate.setName( notifyTemplateVO.getName() );
        notifyTemplate.setServiceCode( notifyTemplateVO.getServiceCode() );
        notifyTemplate.setChannelId( notifyTemplateVO.getChannelId() );
        notifyTemplate.setChannelType( notifyTemplateVO.getChannelType() );
        notifyTemplate.setProvider( notifyTemplateVO.getProvider() );
        notifyTemplate.setMsgParams( notifyTemplateVO.getMsgParams() );
        notifyTemplate.setStatus( notifyTemplateVO.getStatus() );
        notifyTemplate.setCreateBy( notifyTemplateVO.getCreateBy() );
        notifyTemplate.setCreateTime( notifyTemplateVO.getCreateTime() );
        notifyTemplate.setUpdateBy( notifyTemplateVO.getUpdateBy() );
        notifyTemplate.setUpdateTime( notifyTemplateVO.getUpdateTime() );
        notifyTemplate.setDelFlag( notifyTemplateVO.getDelFlag() );
        notifyTemplate.setTenantId( notifyTemplateVO.getTenantId() );
        notifyTemplate.setTenantName( notifyTemplateVO.getTenantName() );

        return notifyTemplate;
    }

    @Override
    public List<NotifyTemplateVO> convertNotifyTemplateVOList(List<NotifyTemplate> notifyTemplateList) {
        if ( notifyTemplateList == null ) {
            return null;
        }

        List<NotifyTemplateVO> list = new ArrayList<NotifyTemplateVO>( notifyTemplateList.size() );
        for ( NotifyTemplate notifyTemplate : notifyTemplateList ) {
            list.add( convertNotifyTemplateVO( notifyTemplate ) );
        }

        return list;
    }

    @Override
    public List<NotifyTemplate> convertNotifyTemplateList(List<NotifyTemplateVO> notifyTemplateVOList) {
        if ( notifyTemplateVOList == null ) {
            return null;
        }

        List<NotifyTemplate> list = new ArrayList<NotifyTemplate>( notifyTemplateVOList.size() );
        for ( NotifyTemplateVO notifyTemplateVO : notifyTemplateVOList ) {
            list.add( convertNotifyTemplate( notifyTemplateVO ) );
        }

        return list;
    }

    @Override
    public Page<NotifyTemplateVO> convertNotifyTemplateVOPage(Page<NotifyTemplate> notifyTemplatePage) {
        if ( notifyTemplatePage == null ) {
            return null;
        }

        Page<NotifyTemplateVO> page = new Page<NotifyTemplateVO>();

        page.setPages( notifyTemplatePage.getPages() );
        page.setRecords( convertNotifyTemplateVOList( notifyTemplatePage.getRecords() ) );
        page.setTotal( notifyTemplatePage.getTotal() );
        page.setSize( notifyTemplatePage.getSize() );
        page.setCurrent( notifyTemplatePage.getCurrent() );
        page.setSearchCount( notifyTemplatePage.isSearchCount() );
        page.setOptimizeCountSql( notifyTemplatePage.isOptimizeCountSql() );
        List<OrderItem> list1 = notifyTemplatePage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( notifyTemplatePage.getMaxLimit() );
        page.setCountId( notifyTemplatePage.getCountId() );

        return page;
    }

    @Override
    public Page<NotifyTemplate> convertNotifyTemplatePage(Page<NotifyTemplateVO> notifyTemplateVOPage) {
        if ( notifyTemplateVOPage == null ) {
            return null;
        }

        Page<NotifyTemplate> page = new Page<NotifyTemplate>();

        page.setPages( notifyTemplateVOPage.getPages() );
        page.setRecords( convertNotifyTemplateList( notifyTemplateVOPage.getRecords() ) );
        page.setTotal( notifyTemplateVOPage.getTotal() );
        page.setSize( notifyTemplateVOPage.getSize() );
        page.setCurrent( notifyTemplateVOPage.getCurrent() );
        page.setSearchCount( notifyTemplateVOPage.isSearchCount() );
        page.setOptimizeCountSql( notifyTemplateVOPage.isOptimizeCountSql() );
        List<OrderItem> list1 = notifyTemplateVOPage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( notifyTemplateVOPage.getMaxLimit() );
        page.setCountId( notifyTemplateVOPage.getCountId() );

        return page;
    }
}
