package com.heytap.baselib.database;

import android.content.ContentValues;
import com.heytap.baselib.database.param.QueryParam;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001:\u00010J3\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H&¢\u0006\u0004\b\b\u0010\tJ+\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u00032\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005H&¢\u0006\u0004\b\u000b\u0010\tJ\u001b\u0010\r\u001a\u00020\f2\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005H&¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\r\u001a\u00020\f2\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0004\b\r\u0010\u0011J-\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00152\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005H&¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001c\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005H&¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u000fH&¢\u0006\u0004\b \u0010!J3\u0010\"\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u001e\u001a\u00020\u000f2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H&¢\u0006\u0004\b\"\u0010#J\u001f\u0010$\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00072\u0006\u0010\u001e\u001a\u00020\u000fH&¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020&H&¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020*H&¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u001fH&¢\u0006\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/heytap/baselib/database/ITapDatabase;", "", "T", "Lcom/heytap/baselib/database/param/QueryParam;", "queryParam", "Ljava/lang/Class;", "classType", "", "query", "(Lcom/heytap/baselib/database/param/QueryParam;Ljava/lang/Class;)Ljava/util/List;", "Landroid/content/ContentValues;", "queryContent", "", "queryDataCount", "(Ljava/lang/Class;)I", "", "whereClause", "(Ljava/lang/Class;Ljava/lang/String;)I", "entityList", "Lcom/heytap/baselib/database/ITapDatabase$InsertType;", "insertType", "", "", "insert", "(Ljava/util/List;Lcom/heytap/baselib/database/ITapDatabase$InsertType;)[Ljava/lang/Long;", "values", "update", "(Landroid/content/ContentValues;Ljava/lang/String;Ljava/lang/Class;)I", "delete", "(Ljava/lang/String;Ljava/lang/Class;)I", "sql", "Lkotlin/n;", "execSql", "(Ljava/lang/String;)V", "rawQuery", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/util/List;", "rawQueryContent", "(Ljava/lang/String;)Ljava/util/List;", "Lcom/heytap/baselib/database/IDbTransactionCallback;", "callback", "doTransaction", "(Lcom/heytap/baselib/database/IDbTransactionCallback;)V", "Lcom/heytap/baselib/database/DbQueueExecutor;", "queueExecutor", "doInQueue", "(Lcom/heytap/baselib/database/DbQueueExecutor;)V", "close", "()V", "InsertType", "TapDatabase"}, k = 1, mv = {1, 4, 0})
public interface ITapDatabase {

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/heytap/baselib/database/ITapDatabase$InsertType;", "", "(Ljava/lang/String;I)V", "TYPE_INSERT_IGNORE_ON_CONFLICT", "TYPE_INSERT_REPLACE_ON_CONFLICT", "TapDatabase"}, k = 1, mv = {1, 1, 16})
    public enum InsertType {
        TYPE_INSERT_IGNORE_ON_CONFLICT,
        TYPE_INSERT_REPLACE_ON_CONFLICT
    }

    void close();

    int delete(String whereClause, Class<?> classType);

    void doInQueue(DbQueueExecutor queueExecutor);

    void doTransaction(IDbTransactionCallback callback);

    void execSql(String sql);

    Long[] insert(List<? extends Object> entityList, InsertType insertType);

    <T> List<T> query(QueryParam queryParam, Class<T> classType);

    List<ContentValues> queryContent(QueryParam queryParam, Class<?> classType);

    int queryDataCount(Class<?> classType);

    int queryDataCount(Class<?> classType, String whereClause);

    <T> List<T> rawQuery(String sql, Class<T> classType);

    List<ContentValues> rawQueryContent(String sql);

    int update(ContentValues values, String whereClause, Class<?> classType);
}
