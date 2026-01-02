package com.fastbee.iot.convert;

import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fastbee.iot.domain.CommandPreferences;
import com.fastbee.iot.model.vo.CommandPreferencesVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-05T10:02:21+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_442 (Amazon.com Inc.)"
)
public class CommandPreferencesConvertImpl implements CommandPreferencesConvert {

    @Override
    public CommandPreferencesVO convertCommandPreferencesVO(CommandPreferences commandPreferences) {
        if ( commandPreferences == null ) {
            return null;
        }

        CommandPreferencesVO commandPreferencesVO = new CommandPreferencesVO();

        commandPreferencesVO.setId( commandPreferences.getId() );
        commandPreferencesVO.setName( commandPreferences.getName() );
        commandPreferencesVO.setCommand( commandPreferences.getCommand() );
        commandPreferencesVO.setSerialNumber( commandPreferences.getSerialNumber() );

        return commandPreferencesVO;
    }

    @Override
    public CommandPreferences convertCommandPreferences(CommandPreferencesVO commandPreferencesVO) {
        if ( commandPreferencesVO == null ) {
            return null;
        }

        CommandPreferences commandPreferences = new CommandPreferences();

        commandPreferences.setId( commandPreferencesVO.getId() );
        commandPreferences.setName( commandPreferencesVO.getName() );
        commandPreferences.setCommand( commandPreferencesVO.getCommand() );
        commandPreferences.setSerialNumber( commandPreferencesVO.getSerialNumber() );

        return commandPreferences;
    }

    @Override
    public List<CommandPreferencesVO> convertCommandPreferencesVOList(List<CommandPreferences> commandPreferencesList) {
        if ( commandPreferencesList == null ) {
            return null;
        }

        List<CommandPreferencesVO> list = new ArrayList<CommandPreferencesVO>( commandPreferencesList.size() );
        for ( CommandPreferences commandPreferences : commandPreferencesList ) {
            list.add( convertCommandPreferencesVO( commandPreferences ) );
        }

        return list;
    }

    @Override
    public List<CommandPreferences> convertCommandPreferencesList(List<CommandPreferencesVO> commandPreferencesVOList) {
        if ( commandPreferencesVOList == null ) {
            return null;
        }

        List<CommandPreferences> list = new ArrayList<CommandPreferences>( commandPreferencesVOList.size() );
        for ( CommandPreferencesVO commandPreferencesVO : commandPreferencesVOList ) {
            list.add( convertCommandPreferences( commandPreferencesVO ) );
        }

        return list;
    }

    @Override
    public Page<CommandPreferencesVO> convertCommandPreferencesVOPage(Page<CommandPreferences> CommandPreferencesPage) {
        if ( CommandPreferencesPage == null ) {
            return null;
        }

        Page<CommandPreferencesVO> page = new Page<CommandPreferencesVO>();

        page.setPages( CommandPreferencesPage.getPages() );
        page.setRecords( convertCommandPreferencesVOList( CommandPreferencesPage.getRecords() ) );
        page.setTotal( CommandPreferencesPage.getTotal() );
        page.setSize( CommandPreferencesPage.getSize() );
        page.setCurrent( CommandPreferencesPage.getCurrent() );
        page.setSearchCount( CommandPreferencesPage.isSearchCount() );
        page.setOptimizeCountSql( CommandPreferencesPage.isOptimizeCountSql() );
        List<OrderItem> list1 = CommandPreferencesPage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( CommandPreferencesPage.getMaxLimit() );
        page.setCountId( CommandPreferencesPage.getCountId() );

        return page;
    }

    @Override
    public Page<CommandPreferences> convertCommandPreferencesPage(Page<CommandPreferencesVO> CommandPreferencesVOPage) {
        if ( CommandPreferencesVOPage == null ) {
            return null;
        }

        Page<CommandPreferences> page = new Page<CommandPreferences>();

        page.setPages( CommandPreferencesVOPage.getPages() );
        page.setRecords( convertCommandPreferencesList( CommandPreferencesVOPage.getRecords() ) );
        page.setTotal( CommandPreferencesVOPage.getTotal() );
        page.setSize( CommandPreferencesVOPage.getSize() );
        page.setCurrent( CommandPreferencesVOPage.getCurrent() );
        page.setSearchCount( CommandPreferencesVOPage.isSearchCount() );
        page.setOptimizeCountSql( CommandPreferencesVOPage.isOptimizeCountSql() );
        List<OrderItem> list1 = CommandPreferencesVOPage.getOrders();
        if ( list1 != null ) {
            page.setOrders( new ArrayList<OrderItem>( list1 ) );
        }
        page.setMaxLimit( CommandPreferencesVOPage.getMaxLimit() );
        page.setCountId( CommandPreferencesVOPage.getCountId() );

        return page;
    }
}
