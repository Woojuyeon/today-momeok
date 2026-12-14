package model.util;

import java.io.IOException;
import java.io.Reader;
import java.sql.SQLException;
import java.util.function.Function;

import org.apache.ibatis.exceptions.PersistenceException;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

public final class MyBatisSessions {
    private static final SqlSessionFactory FACTORY = buildFactory();

    private MyBatisSessions() {
    }

    public static <M, T> T read(Class<M> mapperType, Function<M, T> query) {
        try (SqlSession session = FACTORY.openSession()) {
            return query.apply(session.getMapper(mapperType));
        }
    }

    public static <M, T> T write(Class<M> mapperType, Function<M, T> operation) {
        return writeSession(session -> operation.apply(session.getMapper(mapperType)));
    }

    public static <T> T writeSession(Function<SqlSession, T> operation) {
        try (SqlSession session = FACTORY.openSession()) {
            T result = operation.apply(session);
            session.commit();
            return result;
        }
    }

    public static SQLException toSQLException(PersistenceException exception) {
        for (Throwable cause = exception.getCause(); cause != null; cause = cause.getCause()) {
            if (cause instanceof SQLException sqlException) {
                return sqlException;
            }
        }
        return new SQLException(exception);
    }

    private static SqlSessionFactory buildFactory() {
        try (Reader config = Resources.getResourceAsReader("mybatis-config.xml")) {
            return new SqlSessionFactoryBuilder().build(config);
        } catch (IOException e) {
            throw new IllegalStateException("Could not load MyBatis configuration.", e);
        }
    }
}
