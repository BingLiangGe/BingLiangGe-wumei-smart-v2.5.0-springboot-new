package com.fastbee.iot.convert;

import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fastbee.iot.domain.News;
import com.fastbee.iot.model.vo.NewsVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:22+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class NewsConvertImpl implements NewsConvert {

    @Override
    public NewsVO convertNewsVO(News news) {
        if ( news == null ) {
            return null;
        }

        NewsVO newsVO = new NewsVO();

        newsVO.setNewsId( news.getNewsId() );
        newsVO.setTitle( news.getTitle() );
        newsVO.setContent( news.getContent() );
        newsVO.setImgUrl( news.getImgUrl() );
        newsVO.setIsTop( news.getIsTop() );
        newsVO.setIsBanner( news.getIsBanner() );
        newsVO.setCategoryId( news.getCategoryId() );
        newsVO.setCategoryName( news.getCategoryName() );
        newsVO.setStatus( news.getStatus() );
        newsVO.setAuthor( news.getAuthor() );
        newsVO.setDelFlag( news.getDelFlag() );
        newsVO.setCreateBy( news.getCreateBy() );
        newsVO.setCreateTime( news.getCreateTime() );
        newsVO.setUpdateBy( news.getUpdateBy() );
        newsVO.setUpdateTime( news.getUpdateTime() );
        newsVO.setRemark( news.getRemark() );

        return newsVO;
    }

    @Override
    public News convertNews(NewsVO newsVO) {
        if ( newsVO == null ) {
            return null;
        }

        News news = new News();

        news.setCreateBy( newsVO.getCreateBy() );
        news.setCreateTime( newsVO.getCreateTime() );
        news.setUpdateBy( newsVO.getUpdateBy() );
        news.setUpdateTime( newsVO.getUpdateTime() );
        news.setRemark( newsVO.getRemark() );
        news.setNewsId( newsVO.getNewsId() );
        news.setTitle( newsVO.getTitle() );
        news.setContent( newsVO.getContent() );
        news.setImgUrl( newsVO.getImgUrl() );
        news.setIsTop( newsVO.getIsTop() );
        news.setIsBanner( newsVO.getIsBanner() );
        news.setCategoryId( newsVO.getCategoryId() );
        news.setCategoryName( newsVO.getCategoryName() );
        news.setStatus( newsVO.getStatus() );
        news.setAuthor( newsVO.getAuthor() );
        news.setDelFlag( newsVO.getDelFlag() );

        return news;
    }

    @Override
    public List<NewsVO> convertNewsVOList(List<News> newsList) {
        if ( newsList == null ) {
            return null;
        }

        List<NewsVO> list = new ArrayList<NewsVO>( newsList.size() );
        for ( News news : newsList ) {
            list.add( convertNewsVO( news ) );
        }

        return list;
    }

    @Override
    public List<News> convertNewsList(List<NewsVO> newsVOList) {
        if ( newsVOList == null ) {
            return null;
        }

        List<News> list = new ArrayList<News>( newsVOList.size() );
        for ( NewsVO newsVO : newsVOList ) {
            list.add( convertNews( newsVO ) );
        }

        return list;
    }

    @Override
    public Page<NewsVO> convertNewsVOPage(Page<News> newsPage) {
        if ( newsPage == null ) {
            return null;
        }

        Page<NewsVO> page = new Page<NewsVO>();

        page.setPages( newsPage.getPages() );
        page.setRecords( convertNewsVOList( newsPage.getRecords() ) );
        page.setTotal( newsPage.getTotal() );
        page.setSize( newsPage.getSize() );
        page.setCurrent( newsPage.getCurrent() );
        page.setSearchCount( newsPage.isSearchCount() );
        page.setOptimizeCountSql( newsPage.isOptimizeCountSql() );
        List<OrderItem> list1 = newsPage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( newsPage.getMaxLimit() );
        page.setCountId( newsPage.getCountId() );

        return page;
    }

    @Override
    public Page<News> convertNewsPage(Page<NewsVO> newsVOPage) {
        if ( newsVOPage == null ) {
            return null;
        }

        Page<News> page = new Page<News>();

        page.setPages( newsVOPage.getPages() );
        page.setRecords( convertNewsList( newsVOPage.getRecords() ) );
        page.setTotal( newsVOPage.getTotal() );
        page.setSize( newsVOPage.getSize() );
        page.setCurrent( newsVOPage.getCurrent() );
        page.setSearchCount( newsVOPage.isSearchCount() );
        page.setOptimizeCountSql( newsVOPage.isOptimizeCountSql() );
        List<OrderItem> list1 = newsVOPage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( newsVOPage.getMaxLimit() );
        page.setCountId( newsVOPage.getCountId() );

        return page;
    }
}
