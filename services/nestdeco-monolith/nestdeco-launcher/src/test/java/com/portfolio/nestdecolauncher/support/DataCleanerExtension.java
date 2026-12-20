package com.portfolio.nestdecolauncher.support;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.extension.BeforeEachCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Slf4j
public class DataCleanerExtension implements BeforeEachCallback {
    private static final Set<String> EXCLUDED_TABLES = Set.of("flyway_schema_history");
    private static volatile List<String> tablesToClean;

//    private DataSource dataSource;

    @Override
    public void beforeEach(ExtensionContext context) throws SQLException {
        DataSource dataSource = SpringExtension.getApplicationContext(context)
                .getBean(DataSource.class);

        try(Connection con = dataSource.getConnection()) {
            truncateTables(con, getTablesToClean(con));
        }
    }

    private void truncateTables(Connection con, List<String> tables) throws SQLException {
        if(tables == null) return;

        try(Statement st = con.createStatement()) {
            st.execute("SET FOREIGN_KEY_CHECKS = 0");
            try {
                for(String table : tables) {
                    st.execute("TRUNCATE TABLE `" + table + "`");
                }
            } finally {
                st.execute("SET FOREIGN_KEY_CHECKS = 1");
            }
        }
        log.debug("Truncated tables: {}", tables);
    }

    private List<String> getAllTables(Connection con) throws SQLException {
        String sql = """
                SELECT table_name
                FROM information_schema.tables
                WHERE table_schema = DATABASE()
                AND table_type = 'BASE TABLE'
                """;

        List<String> tables = new ArrayList<>();
        try(Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql)) {
            while(rs.next()) {
                tables.add(rs.getString(1));
            }
        }

        return tables;
    }

    private List<String> getTablesToClean(Connection con) throws SQLException {
        if(tablesToClean == null) {
            tablesToClean = getAllTables(con).stream()
                    .filter(this::isCleanable)
                    .toList();
        }

        return tablesToClean;
    }

    private boolean isCleanable(String table) {
        String name = table.toLowerCase();
        return !EXCLUDED_TABLES.contains(name)
                && !name.endsWith("_seq");
    }
}
