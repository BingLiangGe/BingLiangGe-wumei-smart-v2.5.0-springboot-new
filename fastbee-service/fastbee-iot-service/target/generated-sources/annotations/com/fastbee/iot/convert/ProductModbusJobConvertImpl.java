package com.fastbee.iot.convert;

import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fastbee.iot.domain.ProductModbusJob;
import com.fastbee.iot.model.modbus.ProductModbusJobVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:22+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class ProductModbusJobConvertImpl implements ProductModbusJobConvert {

    @Override
    public ProductModbusJobVO convertProductModbusJobVO(ProductModbusJob productModbusJob) {
        if ( productModbusJob == null ) {
            return null;
        }

        ProductModbusJobVO productModbusJobVO = new ProductModbusJobVO();

        productModbusJobVO.setTaskId( productModbusJob.getTaskId() );
        productModbusJobVO.setJobName( productModbusJob.getJobName() );
        productModbusJobVO.setProductId( productModbusJob.getProductId() );
        productModbusJobVO.setCommand( productModbusJob.getCommand() );
        productModbusJobVO.setCreateBy( productModbusJob.getCreateBy() );
        productModbusJobVO.setCreateTime( productModbusJob.getCreateTime() );
        productModbusJobVO.setRemark( productModbusJob.getRemark() );
        productModbusJobVO.setStatus( productModbusJob.getStatus() );

        return productModbusJobVO;
    }

    @Override
    public List<ProductModbusJobVO> convertProductModbusJobVOList(List<ProductModbusJob> ProductModbusJobList) {
        if ( ProductModbusJobList == null ) {
            return null;
        }

        List<ProductModbusJobVO> list = new ArrayList<ProductModbusJobVO>( ProductModbusJobList.size() );
        for ( ProductModbusJob productModbusJob : ProductModbusJobList ) {
            list.add( convertProductModbusJobVO( productModbusJob ) );
        }

        return list;
    }

    @Override
    public Page<ProductModbusJobVO> convertProductModbusJobVOPage(Page<ProductModbusJob> productModbusJobPage) {
        if ( productModbusJobPage == null ) {
            return null;
        }

        Page<ProductModbusJobVO> page = new Page<ProductModbusJobVO>();

        page.setPages( productModbusJobPage.getPages() );
        page.setRecords( convertProductModbusJobVOList( productModbusJobPage.getRecords() ) );
        page.setTotal( productModbusJobPage.getTotal() );
        page.setSize( productModbusJobPage.getSize() );
        page.setCurrent( productModbusJobPage.getCurrent() );
        page.setSearchCount( productModbusJobPage.isSearchCount() );
        page.setOptimizeCountSql( productModbusJobPage.isOptimizeCountSql() );
        List<OrderItem> list1 = productModbusJobPage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( productModbusJobPage.getMaxLimit() );
        page.setCountId( productModbusJobPage.getCountId() );

        return page;
    }
}
