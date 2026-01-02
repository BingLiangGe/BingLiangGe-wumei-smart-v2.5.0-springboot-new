package com.fastbee.iot.convert;

import com.fastbee.iot.domain.ProductSubGateway;
import com.fastbee.iot.model.gateWay.ProductSubGatewayVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:22+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class ProductSubGatewayConvertImpl implements ProductSubGatewayConvert {

    @Override
    public ProductSubGatewayVO convertProductSubGatewayVO(ProductSubGateway productSubGateway) {
        if ( productSubGateway == null ) {
            return null;
        }

        ProductSubGatewayVO productSubGatewayVO = new ProductSubGatewayVO();

        productSubGatewayVO.setId( productSubGateway.getId() );
        productSubGatewayVO.setGwProductId( productSubGateway.getGwProductId() );
        productSubGatewayVO.setSubProductId( productSubGateway.getSubProductId() );
        productSubGatewayVO.setSlaveId( productSubGateway.getSlaveId() );
        productSubGatewayVO.setRemark( productSubGateway.getRemark() );
        productSubGatewayVO.setCreateTime( productSubGateway.getCreateTime() );

        return productSubGatewayVO;
    }

    @Override
    public List<ProductSubGatewayVO> convertProductSubGatewayVOList(List<ProductSubGateway> ProductSubGatewayList) {
        if ( ProductSubGatewayList == null ) {
            return null;
        }

        List<ProductSubGatewayVO> list = new ArrayList<ProductSubGatewayVO>( ProductSubGatewayList.size() );
        for ( ProductSubGateway productSubGateway : ProductSubGatewayList ) {
            list.add( convertProductSubGatewayVO( productSubGateway ) );
        }

        return list;
    }
}
