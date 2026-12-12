package model.util;

import org.apache.commons.dbcp2.BasicDataSource;
import org.apache.ibatis.datasource.unpooled.UnpooledDataSourceFactory;

public class DbcpDataSourceFactory extends UnpooledDataSourceFactory {
    public DbcpDataSourceFactory() {
        dataSource = new BasicDataSource();
    }
}
