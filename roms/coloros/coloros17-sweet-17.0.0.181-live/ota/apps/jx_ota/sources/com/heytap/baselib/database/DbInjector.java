package com.heytap.baselib.database;

import aa.g;
import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.view.e;
import com.heytap.backup.sdk.common.utils.Constants;
import com.heytap.baselib.database.annotation.parse.IDbAnnotationParser;
import com.heytap.baselib.database.annotation.parse.result.DbColumnParseResult;
import com.heytap.baselib.database.param.QueryParam;
import com.heytap.baselib.utils.ReflectUtil;
import com.heytap.baselib.utils.TLog;
import com.heytap.mcssdk.mode.Message;
import com.oplus.drs.statistics.data.TrackEvent;
import j0.a;
import j0.d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import k0.b;
import kotlin.KotlinNullPointerException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TypeCastException;
import kotlin.collections.EmptyList;
import kotlin.collections.n;
import kotlin.collections.o;
import kotlin.jvm.internal.j;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\t\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JO\u0010\u0010\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000f\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011JK\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0011J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00122\b\u0010\u001c\u001a\u0004\u0018\u00010\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u001a\u0010\u001eJ1\u0010 \u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u001c\u001a\u0004\u0018\u00010\r2\f\u0010\u001f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0007H\u0002¢\u0006\u0004\b \u0010!J;\u0010%\u001a\u00020\u00172\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u00122\n\u0010#\u001a\u0006\u0012\u0002\b\u00030\u00072\b\u0010$\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b%\u0010&J3\u0010(\u001a\u00020\u00172\u0006\u0010\u0006\u001a\u00020\u00052\n\u0010'\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010$\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b(\u0010)JE\u0010\u0010\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000f\"\u0004\b\u0000\u0010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010*\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0010\u0010+JA\u0010\u0010\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000f\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010,J1\u0010-\u001a\u00020\u0017\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b-\u0010.J;\u0010-\u001a\u00020\u0017\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\b\u0010$\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b-\u0010/J;\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000f2\u0006\u0010\u0006\u001a\u00020\u00052\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010*\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0013\u0010+J%\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0013\u00100J9\u00106\u001a\n\u0012\u0004\u0012\u000205\u0018\u0001042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\n\u00101\u001a\u0006\u0012\u0002\b\u00030\u000f2\u0006\u00103\u001a\u000202¢\u0006\u0004\b6\u00107R\u0014\u00108\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b8\u00109¨\u0006:"}, d2 = {"Lcom/heytap/baselib/database/DbInjector;", "", "<init>", "()V", "T", "Lcom/heytap/baselib/database/annotation/parse/IDbAnnotationParser;", "parser", "Ljava/lang/Class;", Message.TYPE, "Lj0/a;", "db", "Lcom/heytap/baselib/database/param/QueryParam;", "queryParam", "", "sql", "", "getEntity", "(Lcom/heytap/baselib/database/annotation/parse/IDbAnnotationParser;Ljava/lang/Class;Lj0/a;Lcom/heytap/baselib/database/param/QueryParam;Ljava/lang/String;)Ljava/util/List;", "Landroid/content/ContentValues;", "getContent", TrackEvent.CONTENT_VALUES, "Landroid/database/Cursor;", "cursor", "", "index", "Lkotlin/n;", "insertValueIntoContentValues", "(Landroid/content/ContentValues;Landroid/database/Cursor;I)V", "columnName", "value", "(Landroid/content/ContentValues;Ljava/lang/String;Ljava/lang/Object;)V", "columnType", "getValueFromCursor", "(Landroid/database/Cursor;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "values", "classType", "whereClause", "updateEntity", "(Lcom/heytap/baselib/database/annotation/parse/IDbAnnotationParser;Lj0/a;Landroid/content/ContentValues;Ljava/lang/Class;Ljava/lang/String;)I", "dbClass", "deleteEntity", "(Lcom/heytap/baselib/database/annotation/parse/IDbAnnotationParser;Ljava/lang/Class;Lj0/a;Ljava/lang/String;)I", "param", "(Lcom/heytap/baselib/database/annotation/parse/IDbAnnotationParser;Ljava/lang/Class;Lj0/a;Lcom/heytap/baselib/database/param/QueryParam;)Ljava/util/List;", "(Lcom/heytap/baselib/database/annotation/parse/IDbAnnotationParser;Ljava/lang/Class;Lj0/a;Ljava/lang/String;)Ljava/util/List;", "queryDataCount", "(Lcom/heytap/baselib/database/annotation/parse/IDbAnnotationParser;Ljava/lang/Class;Lj0/a;)I", "(Lcom/heytap/baselib/database/annotation/parse/IDbAnnotationParser;Ljava/lang/Class;Ljava/lang/String;Lj0/a;)I", "(Lj0/a;Ljava/lang/String;)Ljava/util/List;", "entityList", "Lcom/heytap/baselib/database/ITapDatabase$InsertType;", "insertType", "", "", "insertEntity", "(Lcom/heytap/baselib/database/annotation/parse/IDbAnnotationParser;Landroid/arch/persistence/db/SupportSQLiteDatabase;Ljava/util/List;Lcom/heytap/baselib/database/ITapDatabase$InsertType;)[Ljava/lang/Long;", "TAG", "Ljava/lang/String;", "TapDatabase"}, k = 1, mv = {1, 4, 0})
public final class DbInjector {
    public static final DbInjector INSTANCE = new DbInjector();
    private static final String TAG = "DbInjector";

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ITapDatabase.InsertType.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[ITapDatabase.InsertType.TYPE_INSERT_IGNORE_ON_CONFLICT.ordinal()] = 1;
            iArr[ITapDatabase.InsertType.TYPE_INSERT_REPLACE_ON_CONFLICT.ordinal()] = 2;
        }
    }

    private DbInjector() {
    }

    private final Object getValueFromCursor(Cursor cursor, String columnName, Class<?> columnType) {
        Collection collectionI0;
        try {
            int columnIndex = cursor.getColumnIndex(columnName);
            Class cls = Integer.TYPE;
            if (!j.b(cls, columnType) && !j.b(cls, columnType)) {
                Class cls2 = Long.TYPE;
                if (!j.b(cls2, columnType) && !j.b(cls2, columnType)) {
                    Class cls3 = Double.TYPE;
                    if (!j.b(cls3, columnType) && !j.b(cls3, columnType)) {
                        Class cls4 = Float.TYPE;
                        if (!j.b(cls4, columnType) && !j.b(cls4, columnType)) {
                            if (String.class.equals(columnType)) {
                                return cursor.getString(columnIndex);
                            }
                            Class cls5 = Boolean.TYPE;
                            boolean z10 = true;
                            if (!j.b(cls5, columnType) && !j.b(cls5, columnType)) {
                                if (byte[].class.equals(columnType)) {
                                    return cursor.getBlob(columnIndex);
                                }
                                if (List.class.equals(columnType)) {
                                    String data = cursor.getString(columnIndex);
                                    if (TextUtils.isEmpty(data)) {
                                        return null;
                                    }
                                    j.c(data, "data");
                                    List<String> listSplit = new Regex(Constants.DataMigration.SPLIT_TAG).split(data, 0);
                                    if (!listSplit.isEmpty()) {
                                        ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                                        while (true) {
                                            if (!listIterator.hasPrevious()) {
                                                collectionI0 = EmptyList.INSTANCE;
                                                break;
                                            }
                                            if (listIterator.previous().length() != 0) {
                                                collectionI0 = n.I0(listSplit, listIterator.nextIndex() + 1);
                                                break;
                                            }
                                        }
                                    } else {
                                        collectionI0 = EmptyList.INSTANCE;
                                        break;
                                    }
                                    Object[] array = collectionI0.toArray(new String[0]);
                                    if (array == null) {
                                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                                    }
                                    String[] strArr = (String[]) array;
                                    return o.s0((String[]) Arrays.copyOf(strArr, strArr.length));
                                }
                                return null;
                            }
                            if (cursor.getInt(columnIndex) != 1) {
                                z10 = false;
                            }
                            return Boolean.valueOf(z10);
                        }
                        return Float.valueOf(cursor.getFloat(columnIndex));
                    }
                    return Double.valueOf(cursor.getDouble(columnIndex));
                }
                return Long.valueOf(cursor.getLong(columnIndex));
            }
            return Integer.valueOf(cursor.getInt(columnIndex));
        } catch (Exception e3) {
            TLog.w$default(TLog.INSTANCE, null, null, e3, 3, null);
        }
    }

    private final void insertValueIntoContentValues(ContentValues contentValues, Cursor cursor, int index) {
        int type = cursor.getType(index);
        String columnName = cursor.getColumnName(index);
        if (TextUtils.isEmpty(columnName)) {
            return;
        }
        if (type == 1) {
            contentValues.put(columnName, Long.valueOf(cursor.getLong(index)));
            return;
        }
        if (type == 2) {
            contentValues.put(columnName, Double.valueOf(cursor.getDouble(index)));
        } else if (type == 3) {
            contentValues.put(columnName, cursor.getString(index));
        } else {
            if (type != 4) {
                return;
            }
            contentValues.put(columnName, cursor.getBlob(index));
        }
    }

    public final int deleteEntity(IDbAnnotationParser parser, Class<?> dbClass, a db2, String whereClause) {
        j.h(parser, "parser");
        j.h(dbClass, "dbClass");
        j.h(db2, "db");
        String dbTableName = parser.getDbTableName(dbClass);
        if (TextUtils.isEmpty(dbTableName)) {
            return 0;
        }
        b bVar = (b) db2;
        StringBuilder sb2 = new StringBuilder("DELETE FROM ");
        sb2.append(dbTableName);
        sb2.append(TextUtils.isEmpty(whereClause) ? "" : e.D(" WHERE ", whereClause));
        return bVar.f10581a.compileStatement(sb2.toString()).executeUpdateDelete();
    }

    public final List<ContentValues> getContent(IDbAnnotationParser parser, Class<?> type, a db2, QueryParam param) {
        j.h(parser, "parser");
        j.h(type, "type");
        j.h(db2, "db");
        return getContent(parser, type, db2, param == null ? new QueryParam(false, null, null, null, null, null, null, null, 255, null) : param, null);
    }

    public final <T> List<T> getEntity(IDbAnnotationParser parser, Class<T> type, a db2, QueryParam param) {
        j.h(type, "type");
        j.h(db2, "db");
        if (parser == null) {
            return null;
        }
        return getEntity(parser, type, db2, param == null ? new QueryParam(false, null, null, null, null, null, null, null, 255, null) : param, null);
    }

    public final Long[] insertEntity(IDbAnnotationParser parser, a db2, List<?> entityList, ITapDatabase.InsertType insertType) {
        long jInsertWithOnConflict;
        j.h(parser, "parser");
        j.h(db2, "db");
        j.h(entityList, "entityList");
        j.h(insertType, "insertType");
        if (entityList.isEmpty()) {
            return null;
        }
        int i9 = 0;
        Object obj = entityList.get(0);
        if (obj != null) {
            Class<?> cls = obj.getClass();
            Map<String, DbColumnParseResult> dbColumnMap = parser.getDbColumnMap(cls);
            String dbTableName = parser.getDbTableName(cls);
            if (dbColumnMap != null && !TextUtils.isEmpty(dbTableName)) {
                Set<Map.Entry<String, DbColumnParseResult>> setEntrySet = dbColumnMap.entrySet();
                int size = entityList.size();
                Long[] lArr = new Long[size];
                for (int i10 = 0; i10 < size; i10++) {
                    lArr[i10] = -1L;
                }
                try {
                    for (Object obj2 : entityList) {
                        ContentValues contentValues = new ContentValues();
                        for (Map.Entry<String, DbColumnParseResult> entry : setEntrySet) {
                            if (obj2 != null) {
                                String key = entry.getKey();
                                insertValueIntoContentValues(contentValues, entry.getValue().getColumnName(), ReflectUtil.INSTANCE.getFieldValue(cls, key, obj2));
                            }
                        }
                        int i11 = WhenMappings.$EnumSwitchMapping$0[insertType.ordinal()];
                        if (i11 == 1) {
                            jInsertWithOnConflict = ((b) db2).f10581a.insertWithOnConflict(dbTableName, null, contentValues, 4);
                        } else {
                            if (i11 != 2) {
                                throw new NoWhenBranchMatchedException();
                            }
                            jInsertWithOnConflict = ((b) db2).f10581a.insertWithOnConflict(dbTableName, null, contentValues, 5);
                        }
                        lArr[i9] = Long.valueOf(jInsertWithOnConflict);
                        i9++;
                    }
                } catch (Exception e3) {
                    TLog.w$default(TLog.INSTANCE, null, null, e3, 3, null);
                }
                return lArr;
            }
        }
        return null;
    }

    public final <T> int queryDataCount(IDbAnnotationParser parser, Class<T> type, a db2) {
        j.h(parser, "parser");
        j.h(type, "type");
        j.h(db2, "db");
        String strD = e.D("select count(*) from ", parser.getDbTableName(type));
        Cursor cursorRawQueryWithFactory = null;
        int i9 = -1;
        try {
            cursorRawQueryWithFactory = ((b) db2).f10581a.rawQueryWithFactory(new k0.a(new g(strD, 11, cursorRawQueryWithFactory, false)), strD, b.c, null);
            if (cursorRawQueryWithFactory != null && cursorRawQueryWithFactory.moveToFirst()) {
                i9 = cursorRawQueryWithFactory.getInt(0);
            }
        } catch (Exception e3) {
            TLog.w$default(TLog.INSTANCE, null, null, e3, 3, null);
        } finally {
            if (cursorRawQueryWithFactory != null) {
                cursorRawQueryWithFactory.close();
            }
        }
        return i9;
    }

    public final int updateEntity(IDbAnnotationParser parser, a db2, ContentValues values, Class<?> classType, String whereClause) {
        j.h(parser, "parser");
        j.h(db2, "db");
        j.h(values, "values");
        j.h(classType, "classType");
        String dbTableName = parser.getDbTableName(classType);
        if (TextUtils.isEmpty(dbTableName)) {
            return 0;
        }
        try {
            ((b) db2).a(dbTableName, values, whereClause);
        } catch (Exception e3) {
            TLog.w$default(TLog.INSTANCE, null, null, e3, 3, null);
        }
        return 0;
    }

    public final List<ContentValues> getContent(a db2, String sql) {
        j.h(db2, "db");
        j.h(sql, "sql");
        return getContent(null, null, db2, null, sql);
    }

    public final <T> List<T> getEntity(IDbAnnotationParser parser, Class<T> type, a db2, String sql) {
        j.h(parser, "parser");
        j.h(type, "type");
        j.h(db2, "db");
        j.h(sql, "sql");
        return getEntity(parser, type, db2, null, sql);
    }

    private final List<ContentValues> getContent(IDbAnnotationParser parser, Class<?> type, a db2, QueryParam queryParam, String sql) throws Throwable {
        Exception exc;
        Cursor cursorRawQueryWithFactory;
        String[] strArr = b.c;
        Cursor cursor = null;
        try {
            if (queryParam == null) {
                b bVar = (b) db2;
                bVar.getClass();
                cursorRawQueryWithFactory = bVar.f10581a.rawQueryWithFactory(new k0.a(new g(sql, 11, cursor, false)), sql, strArr, null);
            } else {
                if (parser == null) {
                    KotlinNullPointerException kotlinNullPointerException = new KotlinNullPointerException();
                    j.l(kotlinNullPointerException, j.class.getName());
                    throw kotlinNullPointerException;
                }
                if (type != null) {
                    d dVar = new d(parser.getDbTableName(type));
                    if (queryParam.getIsDistinct()) {
                        dVar.f10260a = true;
                    }
                    dVar.c = queryParam.getColumns();
                    String selection = queryParam.getSelection();
                    String[] selectionArgs = queryParam.getSelectionArgs();
                    dVar.d = selection;
                    dVar.f10262e = selectionArgs;
                    dVar.f10263f = queryParam.getGroupBy();
                    dVar.f10264g = queryParam.getHaving();
                    dVar.f10265h = queryParam.getOrderBy();
                    dVar.c(queryParam.getLimit());
                    g gVarB = dVar.b();
                    b bVar2 = (b) db2;
                    bVar2.getClass();
                    cursorRawQueryWithFactory = bVar2.f10581a.rawQueryWithFactory(new k0.a(gVarB), (String) gVarB.f195b, strArr, null);
                } else {
                    KotlinNullPointerException kotlinNullPointerException2 = new KotlinNullPointerException();
                    j.l(kotlinNullPointerException2, j.class.getName());
                    throw kotlinNullPointerException2;
                }
            }
            if (cursorRawQueryWithFactory != null) {
                try {
                    try {
                        if (cursorRawQueryWithFactory.moveToFirst()) {
                            ArrayList arrayList = new ArrayList();
                            do {
                                ContentValues contentValues = new ContentValues();
                                int columnCount = cursorRawQueryWithFactory.getColumnCount();
                                for (int i9 = 0; i9 < columnCount; i9++) {
                                    insertValueIntoContentValues(contentValues, cursorRawQueryWithFactory, i9);
                                }
                                arrayList.add(contentValues);
                            } while (cursorRawQueryWithFactory.moveToNext());
                            cursorRawQueryWithFactory.close();
                            return arrayList;
                        }
                    } catch (Exception e3) {
                        exc = e3;
                        TLog.w$default(TLog.INSTANCE, null, null, exc, 3, null);
                        if (cursorRawQueryWithFactory != null) {
                            cursorRawQueryWithFactory.close();
                        }
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorRawQueryWithFactory;
                }
                th = th;
                cursor = cursorRawQueryWithFactory;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
            if (cursorRawQueryWithFactory != null) {
                cursorRawQueryWithFactory.close();
            }
            return null;
        } catch (Exception e10) {
            exc = e10;
            cursorRawQueryWithFactory = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x010e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    private final <T> List<T> getEntity(IDbAnnotationParser parser, Class<T> type, a db2, QueryParam queryParam, String sql) throws Throwable {
        Exception exc;
        Cursor cursorRawQueryWithFactory;
        Object valueFromCursor;
        Map<String, DbColumnParseResult> dbColumnMap = parser.getDbColumnMap(type);
        ?? r6 = 0;
        ?? r10 = 0;
        if (dbColumnMap == null) {
            return null;
        }
        String[] strArr = b.c;
        try {
            try {
                if (queryParam == null) {
                    b bVar = (b) db2;
                    bVar.getClass();
                    cursorRawQueryWithFactory = bVar.f10581a.rawQueryWithFactory(new k0.a(new g(sql, 11, r10 == true ? 1 : 0, false)), sql, strArr, null);
                } else {
                    d dVar = new d(parser.getDbTableName(type));
                    if (queryParam.getIsDistinct()) {
                        dVar.f10260a = true;
                    }
                    dVar.c = queryParam.getColumns();
                    String selection = queryParam.getSelection();
                    String[] selectionArgs = queryParam.getSelectionArgs();
                    dVar.d = selection;
                    dVar.f10262e = selectionArgs;
                    dVar.f10263f = queryParam.getGroupBy();
                    dVar.f10264g = queryParam.getHaving();
                    dVar.f10265h = queryParam.getOrderBy();
                    dVar.c(queryParam.getLimit());
                    g gVarB = dVar.b();
                    b bVar2 = (b) db2;
                    bVar2.getClass();
                    cursorRawQueryWithFactory = bVar2.f10581a.rawQueryWithFactory(new k0.a(gVarB), (String) gVarB.f195b, strArr, null);
                }
                if (cursorRawQueryWithFactory != null) {
                    try {
                        if (cursorRawQueryWithFactory.moveToFirst()) {
                            Set<Map.Entry<String, DbColumnParseResult>> setEntrySet = dbColumnMap.entrySet();
                            ArrayList arrayList = new ArrayList();
                            do {
                                ReflectUtil reflectUtil = ReflectUtil.INSTANCE;
                                Object objNewInstance = reflectUtil.newInstance(type);
                                if (objNewInstance != null && (valueFromCursor = getValueFromCursor(cursorRawQueryWithFactory, "_id", Long.TYPE)) != null) {
                                    if (type != null) {
                                        reflectUtil.setFieldValue(type, "_id", objNewInstance, valueFromCursor);
                                        for (Map.Entry<String, DbColumnParseResult> entry : setEntrySet) {
                                            String key = entry.getKey();
                                            DbColumnParseResult value = entry.getValue();
                                            Object valueFromCursor2 = getValueFromCursor(cursorRawQueryWithFactory, value.getColumnName(), value.getColumnType());
                                            if (valueFromCursor2 != null) {
                                                ReflectUtil.INSTANCE.setFieldValue(type, key, objNewInstance, valueFromCursor2);
                                            }
                                        }
                                        arrayList.add(objNewInstance);
                                    } else {
                                        throw new TypeCastException("null cannot be cast to non-null type java.lang.Class<*>");
                                    }
                                }
                            } while (cursorRawQueryWithFactory.moveToNext());
                            cursorRawQueryWithFactory.close();
                            return arrayList;
                        }
                    } catch (Exception e3) {
                        exc = e3;
                        TLog.w$default(TLog.INSTANCE, null, null, exc, 3, null);
                        if (cursorRawQueryWithFactory != null) {
                            cursorRawQueryWithFactory.close();
                        }
                        return null;
                    }
                }
                if (cursorRawQueryWithFactory != null) {
                    cursorRawQueryWithFactory.close();
                }
                return null;
            } catch (Throwable th) {
                th = th;
                r6 = parser;
                if (r6 != 0) {
                    r6.close();
                }
                throw th;
            }
        } catch (Exception e10) {
            exc = e10;
            cursorRawQueryWithFactory = null;
        } catch (Throwable th2) {
            th = th2;
            if (r6 != 0) {
                r6.close();
            }
            throw th;
        }
    }

    private final void insertValueIntoContentValues(ContentValues contentValues, String columnName, Object value) {
        if (value == null) {
            return;
        }
        try {
            if (value instanceof Long) {
                contentValues.put(columnName, (Long) value);
                return;
            }
            if (value instanceof Integer) {
                contentValues.put(columnName, (Integer) value);
                return;
            }
            if (value instanceof Double) {
                contentValues.put(columnName, (Double) value);
                return;
            }
            if (value instanceof Float) {
                contentValues.put(columnName, (Float) value);
                return;
            }
            if (value instanceof String) {
                contentValues.put(columnName, (String) value);
                return;
            }
            if (value instanceof Boolean) {
                contentValues.put(columnName, (Boolean) value);
                return;
            }
            if (value instanceof byte[]) {
                contentValues.put(columnName, (byte[]) value);
                return;
            }
            if (value instanceof List) {
                List list = (List) value;
                StringBuilder sb2 = new StringBuilder();
                int size = list.size();
                Iterator it = list.iterator();
                int i9 = 0;
                while (it.hasNext()) {
                    i9++;
                    sb2.append(it.next());
                    if (i9 < size) {
                        sb2.append(Constants.DataMigration.SPLIT_TAG);
                    }
                }
                contentValues.put(columnName, sb2.toString());
            }
        } catch (Exception e3) {
            TLog.w$default(TLog.INSTANCE, null, null, e3, 3, null);
        }
    }

    public final <T> int queryDataCount(IDbAnnotationParser parser, Class<T> type, String whereClause, a db2) {
        j.h(parser, "parser");
        j.h(type, "type");
        j.h(db2, "db");
        String strF = dc.a.f("select count(*) from ", parser.getDbTableName(type), " where ", whereClause);
        Cursor cursorRawQueryWithFactory = null;
        int i9 = -1;
        try {
            cursorRawQueryWithFactory = ((b) db2).f10581a.rawQueryWithFactory(new k0.a(new g(strF, 11, cursorRawQueryWithFactory, false)), strF, b.c, null);
            if (cursorRawQueryWithFactory != null && cursorRawQueryWithFactory.moveToFirst()) {
                i9 = cursorRawQueryWithFactory.getInt(0);
            }
        } catch (Exception e3) {
            TLog.w$default(TLog.INSTANCE, null, null, e3, 3, null);
        } finally {
            if (cursorRawQueryWithFactory != null) {
                cursorRawQueryWithFactory.close();
            }
        }
        return i9;
    }
}
