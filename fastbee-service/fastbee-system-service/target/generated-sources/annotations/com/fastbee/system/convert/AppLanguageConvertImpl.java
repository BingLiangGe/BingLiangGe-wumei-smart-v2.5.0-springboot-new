package com.fastbee.system.convert;

import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fastbee.system.domain.AppLanguage;
import com.fastbee.system.domain.vo.AppLanguageVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T15:36:29+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class AppLanguageConvertImpl implements AppLanguageConvert {

    @Override
    public AppLanguageVO convertAppLanguageVO(AppLanguage appLanguage) {
        if ( appLanguage == null ) {
            return null;
        }

        AppLanguageVO appLanguageVO = new AppLanguageVO();

        appLanguageVO.setId( appLanguage.getId() );
        appLanguageVO.setLanguage( appLanguage.getLanguage() );
        appLanguageVO.setCountry( appLanguage.getCountry() );
        appLanguageVO.setTimeZone( appLanguage.getTimeZone() );
        appLanguageVO.setCreateBy( appLanguage.getCreateBy() );
        appLanguageVO.setCreateTime( appLanguage.getCreateTime() );
        appLanguageVO.setLangName( appLanguage.getLangName() );

        return appLanguageVO;
    }

    @Override
    public AppLanguage convertAppLanguage(AppLanguageVO appLanguageVO) {
        if ( appLanguageVO == null ) {
            return null;
        }

        AppLanguage appLanguage = new AppLanguage();

        appLanguage.setId( appLanguageVO.getId() );
        appLanguage.setLanguage( appLanguageVO.getLanguage() );
        appLanguage.setCountry( appLanguageVO.getCountry() );
        appLanguage.setTimeZone( appLanguageVO.getTimeZone() );
        appLanguage.setCreateBy( appLanguageVO.getCreateBy() );
        appLanguage.setCreateTime( appLanguageVO.getCreateTime() );
        appLanguage.setLangName( appLanguageVO.getLangName() );

        return appLanguage;
    }

    @Override
    public List<AppLanguageVO> convertAppLanguageVOList(List<AppLanguage> appLanguageList) {
        if ( appLanguageList == null ) {
            return null;
        }

        List<AppLanguageVO> list = new ArrayList<AppLanguageVO>( appLanguageList.size() );
        for ( AppLanguage appLanguage : appLanguageList ) {
            list.add( convertAppLanguageVO( appLanguage ) );
        }

        return list;
    }

    @Override
    public List<AppLanguage> convertAppLanguageList(List<AppLanguageVO> appLanguageVOList) {
        if ( appLanguageVOList == null ) {
            return null;
        }

        List<AppLanguage> list = new ArrayList<AppLanguage>( appLanguageVOList.size() );
        for ( AppLanguageVO appLanguageVO : appLanguageVOList ) {
            list.add( convertAppLanguage( appLanguageVO ) );
        }

        return list;
    }

    @Override
    public Page<AppLanguageVO> convertAppLanguageVOPage(Page<AppLanguage> appLanguagePage) {
        if ( appLanguagePage == null ) {
            return null;
        }

        Page<AppLanguageVO> page = new Page<AppLanguageVO>();

        page.setPages( appLanguagePage.getPages() );
        page.setRecords( convertAppLanguageVOList( appLanguagePage.getRecords() ) );
        page.setTotal( appLanguagePage.getTotal() );
        page.setSize( appLanguagePage.getSize() );
        page.setCurrent( appLanguagePage.getCurrent() );
        page.setSearchCount( appLanguagePage.isSearchCount() );
        page.setOptimizeCountSql( appLanguagePage.isOptimizeCountSql() );
        List<OrderItem> list1 = appLanguagePage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( appLanguagePage.getMaxLimit() );
        page.setCountId( appLanguagePage.getCountId() );

        return page;
    }

    @Override
    public Page<AppLanguage> convertAppLanguagePage(Page<AppLanguageVO> appLanguageVOPage) {
        if ( appLanguageVOPage == null ) {
            return null;
        }

        Page<AppLanguage> page = new Page<AppLanguage>();

        page.setPages( appLanguageVOPage.getPages() );
        page.setRecords( convertAppLanguageList( appLanguageVOPage.getRecords() ) );
        page.setTotal( appLanguageVOPage.getTotal() );
        page.setSize( appLanguageVOPage.getSize() );
        page.setCurrent( appLanguageVOPage.getCurrent() );
        page.setSearchCount( appLanguageVOPage.isSearchCount() );
        page.setOptimizeCountSql( appLanguageVOPage.isOptimizeCountSql() );
        List<OrderItem> list1 = appLanguageVOPage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( appLanguageVOPage.getMaxLimit() );
        page.setCountId( appLanguageVOPage.getCountId() );

        return page;
    }
}
