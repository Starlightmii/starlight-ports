package com.heytap.baselib.database.utils;

import androidx.view.e;
import com.heytap.baselib.database.annotation.parse.result.DbColumnParseResult;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.o;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/heytap/baselib/database/utils/SqlHelper;", "", "()V", "Companion", "TapDatabase"}, k = 1, mv = {1, 1, 16})
public final class SqlHelper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00042\f\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0006H\u0002J(\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000bJ(\u0010\f\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00042\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eJ\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u000f¨\u0006\u0012"}, d2 = {"Lcom/heytap/baselib/database/utils/SqlHelper$Companion;", "", "()V", "getColumnType", "", "columnType", "Ljava/lang/Class;", "getCreateIndicesSql", "indexName", "tableName", "indexColumnList", "", "getCreateTableSql", "columnMap", "", "Lcom/heytap/baselib/database/annotation/parse/result/DbColumnParseResult;", "getNewColumnSql", "column", "TapDatabase"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        private final String getColumnType(Class<?> columnType) {
            if (columnType == null) {
                return null;
            }
            Class cls = Integer.TYPE;
            String str = "integer";
            if (!columnType.equals(cls) && !columnType.equals(cls)) {
                Class cls2 = Long.TYPE;
                if (!columnType.equals(cls2) && !columnType.equals(cls2)) {
                    Class cls3 = Boolean.TYPE;
                    if (!columnType.equals(cls3) && !columnType.equals(cls3)) {
                        Class cls4 = Double.TYPE;
                        str = "real";
                        if (!columnType.equals(cls4) && !columnType.equals(cls4)) {
                            Class cls5 = Float.TYPE;
                            if (!columnType.equals(cls5) && !columnType.equals(cls5)) {
                                if (columnType.equals(byte[].class)) {
                                    return "blob";
                                }
                                if (columnType.equals(String.class) || columnType.equals(List.class)) {
                                    return "text";
                                }
                                return null;
                            }
                        }
                    }
                }
            }
            return str;
        }

        public final String getCreateIndicesSql(String indexName, String tableName, List<String> indexColumnList) {
            j.h(indexName, "indexName");
            j.h(tableName, "tableName");
            if (tableName.length() == 0) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("CREATE INDEX IF NOT EXISTS " + indexName + " ON " + tableName);
            List<String> list = indexColumnList;
            if (list != null && !list.isEmpty()) {
                sb2.append("(");
                int i9 = 0;
                for (Object obj : indexColumnList) {
                    int i10 = i9 + 1;
                    if (i9 < 0) {
                        o.t0();
                        throw null;
                    }
                    String str = (String) obj;
                    if (i9 == 0) {
                        sb2.append(str);
                    } else {
                        sb2.append(", " + str);
                    }
                    i9 = i10;
                }
                sb2.append(")");
            }
            return sb2.toString();
        }

        public final String getCreateTableSql(String tableName, Map<String, DbColumnParseResult> columnMap) {
            if (tableName == null || tableName.length() == 0 || columnMap == null) {
                return null;
            }
            StringBuilder sbV = e.v("create table ", tableName, " ( _id integer primary key autoincrement, ");
            int size = columnMap.size();
            int i9 = 0;
            for (Map.Entry<String, DbColumnParseResult> entry : columnMap.entrySet()) {
                String key = entry.getKey();
                DbColumnParseResult value = entry.getValue();
                i9++;
                if (key.length() != 0) {
                    String columnName = value.getColumnName();
                    String columnType = SqlHelper.INSTANCE.getColumnType(value.getColumnType());
                    sbV.append(columnName);
                    sbV.append(" ");
                    sbV.append(columnType);
                    if (value.getIsUnique()) {
                        sbV.append(" not null unique");
                    }
                    if (i9 == size) {
                        sbV.append(")");
                    } else {
                        sbV.append(", ");
                    }
                }
            }
            return sbV.toString();
        }

        public final String getNewColumnSql(String tableName, DbColumnParseResult column) {
            j.h(tableName, "tableName");
            j.h(column, "column");
            if (tableName.length() == 0) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("ALTER TABLE ".concat(tableName));
            sb2.append(" ADD COLUMN " + column.getColumnName());
            sb2.append(" " + SqlHelper.INSTANCE.getColumnType(column.getColumnType()));
            if (column.getIsUnique()) {
                sb2.append(" NOT NULL UNIQUE");
            }
            return sb2.toString();
        }

        public /* synthetic */ Companion(f fVar) {
            this();
        }
    }
}
