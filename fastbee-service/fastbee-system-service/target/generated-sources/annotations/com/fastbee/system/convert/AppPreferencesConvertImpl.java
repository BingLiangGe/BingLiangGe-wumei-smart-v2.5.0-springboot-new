package com.fastbee.system.convert;

import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fastbee.system.domain.AppPreferences;
import com.fastbee.system.domain.vo.AppPreferencesVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T15:36:29+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class AppPreferencesConvertImpl implements AppPreferencesConvert {

    @Override
    public AppPreferencesVO convertAppPreferencesVO(AppPreferences appPreferences) {
        if ( appPreferences == null ) {
            return null;
        }

        AppPreferencesVO appPreferencesVO = new AppPreferencesVO();

        appPreferencesVO.setId( appPreferences.getId() );
        appPreferencesVO.setUserId( appPreferences.getUserId() );
        appPreferencesVO.setLanguage( appPreferences.getLanguage() );
        appPreferencesVO.setTimeZone( appPreferences.getTimeZone() );
        appPreferencesVO.setCreateBy( appPreferences.getCreateBy() );
        appPreferencesVO.setCreateTime( appPreferences.getCreateTime() );
        appPreferencesVO.setUpdateBy( appPreferences.getUpdateBy() );
        appPreferencesVO.setUpdateTime( appPreferences.getUpdateTime() );
        appPreferencesVO.setRemark( appPreferences.getRemark() );

        return appPreferencesVO;
    }

    @Override
    public AppPreferences convertAppPreferences(AppPreferencesVO appPreferencesVO) {
        if ( appPreferencesVO == null ) {
            return null;
        }

        AppPreferences appPreferences = new AppPreferences();

        appPreferences.setCreateBy( appPreferencesVO.getCreateBy() );
        appPreferences.setCreateTime( appPreferencesVO.getCreateTime() );
        appPreferences.setUpdateBy( appPreferencesVO.getUpdateBy() );
        appPreferences.setUpdateTime( appPreferencesVO.getUpdateTime() );
        appPreferences.setRemark( appPreferencesVO.getRemark() );
        appPreferences.setId( appPreferencesVO.getId() );
        appPreferences.setUserId( appPreferencesVO.getUserId() );
        appPreferences.setLanguage( appPreferencesVO.getLanguage() );
        appPreferences.setTimeZone( appPreferencesVO.getTimeZone() );

        return appPreferences;
    }

    @Override
    public List<AppPreferencesVO> convertAppPreferencesVOList(List<AppPreferences> appPreferencesList) {
        if ( appPreferencesList == null ) {
            return null;
        }

        List<AppPreferencesVO> list = new ArrayList<AppPreferencesVO>( appPreferencesList.size() );
        for ( AppPreferences appPreferences : appPreferencesList ) {
            list.add( convertAppPreferencesVO( appPreferences ) );
        }

        return list;
    }

    @Override
    public List<AppPreferences> convertAppPreferencesList(List<AppPreferencesVO> appPreferencesVOList) {
        if ( appPreferencesVOList == null ) {
            return null;
        }

        List<AppPreferences> list = new ArrayList<AppPreferences>( appPreferencesVOList.size() );
        for ( AppPreferencesVO appPreferencesVO : appPreferencesVOList ) {
            list.add( convertAppPreferences( appPreferencesVO ) );
        }

        return list;
    }

    @Override
    public Page<AppPreferencesVO> convertAppPreferencesVOPage(Page<AppPreferences> appPreferencesPage) {
        if ( appPreferencesPage == null ) {
            return null;
        }

        Page<AppPreferencesVO> page = new Page<AppPreferencesVO>();

        page.setPages( appPreferencesPage.getPages() );
        page.setRecords( convertAppPreferencesVOList( appPreferencesPage.getRecords() ) );
        page.setTotal( appPreferencesPage.getTotal() );
        page.setSize( appPreferencesPage.getSize() );
        page.setCurrent( appPreferencesPage.getCurrent() );
        page.setSearchCount( appPreferencesPage.isSearchCount() );
        page.setOptimizeCountSql( appPreferencesPage.isOptimizeCountSql() );
        List<OrderItem> list1 = appPreferencesPage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( appPreferencesPage.getMaxLimit() );
        page.setCountId( appPreferencesPage.getCountId() );

        return page;
    }

    @Override
    public Page<AppPreferences> convertAppPreferencesPage(Page<AppPreferencesVO> appPreferencesVOPage) {
        if ( appPreferencesVOPage == null ) {
            return null;
        }

        Page<AppPreferences> page = new Page<AppPreferences>();

        page.setPages( appPreferencesVOPage.getPages() );
        page.setRecords( convertAppPreferencesList( appPreferencesVOPage.getRecords() ) );
        page.setTotal( appPreferencesVOPage.getTotal() );
        page.setSize( appPreferencesVOPage.getSize() );
        page.setCurrent( appPreferencesVOPage.getCurrent() );
        page.setSearchCount( appPreferencesVOPage.isSearchCount() );
        page.setOptimizeCountSql( appPreferencesVOPage.isOptimizeCountSql() );
        List<OrderItem> list1 = appPreferencesVOPage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( appPreferencesVOPage.getMaxLimit() );
        page.setCountId( appPreferencesVOPage.getCountId() );

        return page;
    }
}
