package com.fastbee.iot.convert;

import com.fastbee.iot.domain.Category;
import com.fastbee.iot.model.vo.CategoryVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:22+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class CategoryConvertImpl implements CategoryConvert {

    @Override
    public CategoryVO convertCategoryVO(Category category) {
        if ( category == null ) {
            return null;
        }

        CategoryVO categoryVO = new CategoryVO();

        categoryVO.setCategoryId( category.getCategoryId() );
        categoryVO.setCategoryName( category.getCategoryName() );
        categoryVO.setTenantId( category.getTenantId() );
        categoryVO.setTenantName( category.getTenantName() );
        categoryVO.setIsSys( category.getIsSys() );
        categoryVO.setParentId( category.getParentId() );
        categoryVO.setOrderNum( category.getOrderNum() );
        categoryVO.setDelFlag( category.getDelFlag() );
        categoryVO.setCreateBy( category.getCreateBy() );
        categoryVO.setCreateTime( category.getCreateTime() );
        categoryVO.setUpdateBy( category.getUpdateBy() );
        categoryVO.setUpdateTime( category.getUpdateTime() );
        categoryVO.setRemark( category.getRemark() );

        return categoryVO;
    }

    @Override
    public Category convertCategory(CategoryVO categoryVO) {
        if ( categoryVO == null ) {
            return null;
        }

        Category category = new Category();

        category.setCategoryId( categoryVO.getCategoryId() );
        category.setCategoryName( categoryVO.getCategoryName() );
        category.setTenantId( categoryVO.getTenantId() );
        category.setTenantName( categoryVO.getTenantName() );
        category.setIsSys( categoryVO.getIsSys() );
        category.setParentId( categoryVO.getParentId() );
        category.setOrderNum( categoryVO.getOrderNum() );
        category.setDelFlag( categoryVO.getDelFlag() );
        category.setCreateBy( categoryVO.getCreateBy() );
        category.setCreateTime( categoryVO.getCreateTime() );
        category.setUpdateBy( categoryVO.getUpdateBy() );
        category.setUpdateTime( categoryVO.getUpdateTime() );
        category.setRemark( categoryVO.getRemark() );

        return category;
    }

    @Override
    public List<CategoryVO> convertCategoryVOList(List<Category> categoryList) {
        if ( categoryList == null ) {
            return null;
        }

        List<CategoryVO> list = new ArrayList<CategoryVO>( categoryList.size() );
        for ( Category category : categoryList ) {
            list.add( convertCategoryVO( category ) );
        }

        return list;
    }

    @Override
    public List<Category> convertCategoryList(List<CategoryVO> categoryVOList) {
        if ( categoryVOList == null ) {
            return null;
        }

        List<Category> list = new ArrayList<Category>( categoryVOList.size() );
        for ( CategoryVO categoryVO : categoryVOList ) {
            list.add( convertCategory( categoryVO ) );
        }

        return list;
    }
}
