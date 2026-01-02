package com.fastbee.iot.convert;

import com.fastbee.iot.domain.ProductAuthorize;
import com.fastbee.iot.model.vo.ProductAuthorizeVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:22+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class ProductAuthorizeConvertImpl implements ProductAuthorizeConvert {

    @Override
    public ProductAuthorizeVO convertProductAuthorizeVO(ProductAuthorize productAuthorize) {
        if ( productAuthorize == null ) {
            return null;
        }

        ProductAuthorizeVO productAuthorizeVO = new ProductAuthorizeVO();

        productAuthorizeVO.setAuthorizeId( productAuthorize.getAuthorizeId() );
        productAuthorizeVO.setAuthorizeCode( productAuthorize.getAuthorizeCode() );
        productAuthorizeVO.setProductId( productAuthorize.getProductId() );
        productAuthorizeVO.setDeviceId( productAuthorize.getDeviceId() );
        productAuthorizeVO.setSerialNumber( productAuthorize.getSerialNumber() );
        productAuthorizeVO.setUserId( productAuthorize.getUserId() );
        productAuthorizeVO.setUserName( productAuthorize.getUserName() );
        productAuthorizeVO.setStatus( productAuthorize.getStatus() );
        productAuthorizeVO.setDelFlag( productAuthorize.getDelFlag() );
        productAuthorizeVO.setCreateBy( productAuthorize.getCreateBy() );
        productAuthorizeVO.setCreateTime( productAuthorize.getCreateTime() );
        productAuthorizeVO.setUpdateBy( productAuthorize.getUpdateBy() );
        productAuthorizeVO.setUpdateTime( productAuthorize.getUpdateTime() );
        productAuthorizeVO.setRemark( productAuthorize.getRemark() );

        return productAuthorizeVO;
    }

    @Override
    public ProductAuthorize convertProductAuthorize(ProductAuthorizeVO productAuthorizeDTO) {
        if ( productAuthorizeDTO == null ) {
            return null;
        }

        ProductAuthorize productAuthorize = new ProductAuthorize();

        productAuthorize.setCreateBy( productAuthorizeDTO.getCreateBy() );
        productAuthorize.setCreateTime( productAuthorizeDTO.getCreateTime() );
        productAuthorize.setUpdateBy( productAuthorizeDTO.getUpdateBy() );
        productAuthorize.setUpdateTime( productAuthorizeDTO.getUpdateTime() );
        productAuthorize.setRemark( productAuthorizeDTO.getRemark() );
        productAuthorize.setAuthorizeId( productAuthorizeDTO.getAuthorizeId() );
        productAuthorize.setAuthorizeCode( productAuthorizeDTO.getAuthorizeCode() );
        productAuthorize.setProductId( productAuthorizeDTO.getProductId() );
        productAuthorize.setDeviceId( productAuthorizeDTO.getDeviceId() );
        productAuthorize.setSerialNumber( productAuthorizeDTO.getSerialNumber() );
        productAuthorize.setUserId( productAuthorizeDTO.getUserId() );
        productAuthorize.setUserName( productAuthorizeDTO.getUserName() );
        productAuthorize.setStatus( productAuthorizeDTO.getStatus() );
        productAuthorize.setDelFlag( productAuthorizeDTO.getDelFlag() );

        return productAuthorize;
    }

    @Override
    public List<ProductAuthorizeVO> convertProductAuthorizeVOList(List<ProductAuthorize> productAuthorizeList) {
        if ( productAuthorizeList == null ) {
            return null;
        }

        List<ProductAuthorizeVO> list = new ArrayList<ProductAuthorizeVO>( productAuthorizeList.size() );
        for ( ProductAuthorize productAuthorize : productAuthorizeList ) {
            list.add( convertProductAuthorizeVO( productAuthorize ) );
        }

        return list;
    }

    @Override
    public List<ProductAuthorize> convertProductAuthorizeList(List<ProductAuthorizeVO> productAuthorizeDTOList) {
        if ( productAuthorizeDTOList == null ) {
            return null;
        }

        List<ProductAuthorize> list = new ArrayList<ProductAuthorize>( productAuthorizeDTOList.size() );
        for ( ProductAuthorizeVO productAuthorizeVO : productAuthorizeDTOList ) {
            list.add( convertProductAuthorize( productAuthorizeVO ) );
        }

        return list;
    }
}
