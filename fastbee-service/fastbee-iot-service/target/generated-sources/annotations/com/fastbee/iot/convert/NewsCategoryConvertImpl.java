package com.fastbee.iot.convert;

import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fastbee.iot.domain.NewsCategory;
import com.fastbee.iot.model.vo.NewsCategoryVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:22+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class NewsCategoryConvertImpl implements NewsCategoryConvert {

    @Override
    public NewsCategoryVO convertNewsCategoryVO(NewsCategory newsCategory) {
        if ( newsCategory == null ) {
            return null;
        }

        NewsCategoryVO newsCategoryVO = new NewsCategoryVO();

        newsCategoryVO.setCategoryId( newsCategory.getCategoryId() );
        newsCategoryVO.setCategoryName( newsCategory.getCategoryName() );
        newsCategoryVO.setOrderNum( newsCategory.getOrderNum() );
        newsCategoryVO.setDelFlag( newsCategory.getDelFlag() );
        newsCategoryVO.setCreateBy( newsCategory.getCreateBy() );
        newsCategoryVO.setCreateTime( newsCategory.getCreateTime() );
        newsCategoryVO.setUpdateBy( newsCategory.getUpdateBy() );
        newsCategoryVO.setUpdateTime( newsCategory.getUpdateTime() );
        newsCategoryVO.setRemark( newsCategory.getRemark() );

        return newsCategoryVO;
    }

    @Override
    public NewsCategory convertNewsCategory(NewsCategoryVO newsCategoryVO) {
        if ( newsCategoryVO == null ) {
            return null;
        }

        NewsCategory newsCategory = new NewsCategory();

        newsCategory.setCreateBy( newsCategoryVO.getCreateBy() );
        newsCategory.setCreateTime( newsCategoryVO.getCreateTime() );
        newsCategory.setUpdateBy( newsCategoryVO.getUpdateBy() );
        newsCategory.setUpdateTime( newsCategoryVO.getUpdateTime() );
        newsCategory.setRemark( newsCategoryVO.getRemark() );
        newsCategory.setCategoryId( newsCategoryVO.getCategoryId() );
        newsCategory.setCategoryName( newsCategoryVO.getCategoryName() );
        newsCategory.setOrderNum( newsCategoryVO.getOrderNum() );
        newsCategory.setDelFlag( newsCategoryVO.getDelFlag() );

        return newsCategory;
    }

    @Override
    public List<NewsCategoryVO> convertNewsCategoryVOList(List<NewsCategory> newsCategoryList) {
        if ( newsCategoryList == null ) {
            return null;
        }

        List<NewsCategoryVO> list = new ArrayList<NewsCategoryVO>( newsCategoryList.size() );
        for ( NewsCategory newsCategory : newsCategoryList ) {
            list.add( convertNewsCategoryVO( newsCategory ) );
        }

        return list;
    }

    @Override
    public List<NewsCategory> convertNewsCategoryList(List<NewsCategoryVO> newsCategoryVOList) {
        if ( newsCategoryVOList == null ) {
            return null;
        }

        List<NewsCategory> list = new ArrayList<NewsCategory>( newsCategoryVOList.size() );
        for ( NewsCategoryVO newsCategoryVO : newsCategoryVOList ) {
            list.add( convertNewsCategory( newsCategoryVO ) );
        }

        return list;
    }

    @Override
    public Page<NewsCategoryVO> convertNewsCategoryVOPage(Page<NewsCategory> newsCategoryPage) {
        if ( newsCategoryPage == null ) {
            return null;
        }

        Page<NewsCategoryVO> page = new Page<NewsCategoryVO>();

        page.setPages( newsCategoryPage.getPages() );
        page.setRecords( convertNewsCategoryVOList( newsCategoryPage.getRecords() ) );
        page.setTotal( newsCategoryPage.getTotal() );
        page.setSize( newsCategoryPage.getSize() );
        page.setCurrent( newsCategoryPage.getCurrent() );
        page.setSearchCount( newsCategoryPage.isSearchCount() );
        page.setOptimizeCountSql( newsCategoryPage.isOptimizeCountSql() );
        List<OrderItem> list1 = newsCategoryPage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( newsCategoryPage.getMaxLimit() );
        page.setCountId( newsCategoryPage.getCountId() );

        return page;
    }

    @Override
    public Page<NewsCategory> convertNewsCategoryPage(Page<NewsCategoryVO> newsCategoryVOPage) {
        if ( newsCategoryVOPage == null ) {
            return null;
        }

        Page<NewsCategory> page = new Page<NewsCategory>();

        page.setPages( newsCategoryVOPage.getPages() );
        page.setRecords( convertNewsCategoryList( newsCategoryVOPage.getRecords() ) );
        page.setTotal( newsCategoryVOPage.getTotal() );
        page.setSize( newsCategoryVOPage.getSize() );
        page.setCurrent( newsCategoryVOPage.getCurrent() );
        page.setSearchCount( newsCategoryVOPage.isSearchCount() );
        page.setOptimizeCountSql( newsCategoryVOPage.isOptimizeCountSql() );
        List<OrderItem> list1 = newsCategoryVOPage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( newsCategoryVOPage.getMaxLimit() );
        page.setCountId( newsCategoryVOPage.getCountId() );

        return page;
    }
}
