package com.heytap.baselib.database.annotation.parse;

import com.heytap.baselib.database.annotation.parse.result.DbColumnParseResult;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H&¢\u0006\u0004\b\u0006\u0010\u0005J!\u0010\n\u001a\u00020\t2\u0010\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0002H&¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u0007H&¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u0007H&¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/heytap/baselib/database/annotation/parse/IDbAnnotationParser;", "", "", "", "getCreateSql", "()[Ljava/lang/String;", "getCreateIndicesSql", "Ljava/lang/Class;", "dbEntityClasses", "Lkotlin/n;", "initDbConfig", "([Ljava/lang/Class;)V", "", "oldVersion", "getUpdateSql", "(I)[Ljava/lang/String;", "clazz", "getDbTableName", "(Ljava/lang/Class;)Ljava/lang/String;", "", "Lcom/heytap/baselib/database/annotation/parse/result/DbColumnParseResult;", "getDbColumnMap", "(Ljava/lang/Class;)Ljava/util/Map;", "TapDatabase"}, k = 1, mv = {1, 4, 0})
public interface IDbAnnotationParser {
    String[] getCreateIndicesSql();

    String[] getCreateSql();

    Map<String, DbColumnParseResult> getDbColumnMap(Class<?> clazz);

    String getDbTableName(Class<?> clazz);

    String[] getUpdateSql(int oldVersion);

    void initDbConfig(Class<?>[] dbEntityClasses);
}
