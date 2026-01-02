package com.fastbee.iot.convert;

import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fastbee.iot.domain.ModbusJob;
import com.fastbee.iot.model.vo.ModbusJobVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:22+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class ModbusJobConvertImpl implements ModbusJobConvert {

    @Override
    public ModbusJobVO convertModbusJobVO(ModbusJob modbusJob) {
        if ( modbusJob == null ) {
            return null;
        }

        ModbusJobVO modbusJobVO = new ModbusJobVO();

        modbusJobVO.setTaskId( modbusJob.getTaskId() );
        modbusJobVO.setJobName( modbusJob.getJobName() );
        modbusJobVO.setSubDeviceId( modbusJob.getSubDeviceId() );
        modbusJobVO.setSubSerialNumber( modbusJob.getSubSerialNumber() );
        modbusJobVO.setDeviceType( modbusJob.getDeviceType() );
        modbusJobVO.setCommand( modbusJob.getCommand() );
        modbusJobVO.setJobId( modbusJob.getJobId() );
        modbusJobVO.setStatus( modbusJob.getStatus() );
        modbusJobVO.setCreateBy( modbusJob.getCreateBy() );
        modbusJobVO.setCreateTime( modbusJob.getCreateTime() );
        modbusJobVO.setRemark( modbusJob.getRemark() );

        return modbusJobVO;
    }

    @Override
    public ModbusJob convertModbusJob(ModbusJobVO modbusJobVO) {
        if ( modbusJobVO == null ) {
            return null;
        }

        ModbusJob modbusJob = new ModbusJob();

        modbusJob.setTaskId( modbusJobVO.getTaskId() );
        modbusJob.setJobName( modbusJobVO.getJobName() );
        modbusJob.setSubDeviceId( modbusJobVO.getSubDeviceId() );
        modbusJob.setSubSerialNumber( modbusJobVO.getSubSerialNumber() );
        modbusJob.setDeviceType( modbusJobVO.getDeviceType() );
        modbusJob.setCommand( modbusJobVO.getCommand() );
        modbusJob.setJobId( modbusJobVO.getJobId() );
        modbusJob.setStatus( modbusJobVO.getStatus() );
        modbusJob.setCreateBy( modbusJobVO.getCreateBy() );
        modbusJob.setCreateTime( modbusJobVO.getCreateTime() );
        modbusJob.setRemark( modbusJobVO.getRemark() );

        return modbusJob;
    }

    @Override
    public List<ModbusJobVO> convertModbusJobVOList(List<ModbusJob> modbusJobList) {
        if ( modbusJobList == null ) {
            return null;
        }

        List<ModbusJobVO> list = new ArrayList<ModbusJobVO>( modbusJobList.size() );
        for ( ModbusJob modbusJob : modbusJobList ) {
            list.add( convertModbusJobVO( modbusJob ) );
        }

        return list;
    }

    @Override
    public List<ModbusJob> convertModbusJobList(List<ModbusJobVO> modbusJobVOList) {
        if ( modbusJobVOList == null ) {
            return null;
        }

        List<ModbusJob> list = new ArrayList<ModbusJob>( modbusJobVOList.size() );
        for ( ModbusJobVO modbusJobVO : modbusJobVOList ) {
            list.add( convertModbusJob( modbusJobVO ) );
        }

        return list;
    }

    @Override
    public Page<ModbusJobVO> convertModbusJobVOPage(Page<ModbusJob> modbusJobPage) {
        if ( modbusJobPage == null ) {
            return null;
        }

        Page<ModbusJobVO> page = new Page<ModbusJobVO>();

        page.setPages( modbusJobPage.getPages() );
        page.setRecords( convertModbusJobVOList( modbusJobPage.getRecords() ) );
        page.setTotal( modbusJobPage.getTotal() );
        page.setSize( modbusJobPage.getSize() );
        page.setCurrent( modbusJobPage.getCurrent() );
        page.setSearchCount( modbusJobPage.isSearchCount() );
        page.setOptimizeCountSql( modbusJobPage.isOptimizeCountSql() );
        List<OrderItem> list1 = modbusJobPage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( modbusJobPage.getMaxLimit() );
        page.setCountId( modbusJobPage.getCountId() );

        return page;
    }
}
