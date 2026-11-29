package com.heytap.baselib.database.annotation.parse;

import android.text.TextUtils;
import androidx.view.e;
import com.heytap.baselib.database.annotation.DbEntity;
import com.heytap.baselib.database.annotation.DbFiled;
import com.heytap.baselib.database.annotation.Index;
import com.heytap.baselib.database.annotation.parse.result.DbColumnParseResult;
import com.heytap.baselib.database.annotation.parse.result.DbTableParseResult;
import com.heytap.baselib.database.utils.SqlHelper;
import com.heytap.baselib.utils.TLog;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.TypeCastException;
import kotlin.d;
import kotlin.jvm.internal.j;
import kotlin.text.o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\u0018\u0000 32\u00020\u0001:\u00013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\f\u0010\u0012\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\f\u0010\u0015\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0014J)\u0010\u0019\u001a\u0004\u0018\u00010\u00182\f\u0010\u0015\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u001d2\f\u0010\u0012\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010#\u001a\u00020\"2\u0010\u0010!\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040 H\u0016¢\u0006\u0004\b#\u0010$J\u0015\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000e0 H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010 H\u0016¢\u0006\u0004\b'\u0010&J\u001f\u0010(\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010 2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b(\u0010)J\u001d\u0010*\u001a\u0004\u0018\u00010\u000e2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b*\u0010\u0014J)\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b\u0018\u00010+2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b,\u0010-R$\u0010/\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0004\u0012\u00020\u00060.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R0\u00102\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b010.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00100¨\u00064"}, d2 = {"Lcom/heytap/baselib/database/annotation/parse/DbAnnotationParser;", "Lcom/heytap/baselib/database/annotation/parse/IDbAnnotationParser;", "<init>", "()V", "Ljava/lang/Class;", "clazz", "Lcom/heytap/baselib/database/annotation/parse/result/DbTableParseResult;", "initClassAnnotations", "(Ljava/lang/Class;)Lcom/heytap/baselib/database/annotation/parse/result/DbTableParseResult;", "Ljava/lang/reflect/Field;", "field", "Lcom/heytap/baselib/database/annotation/parse/result/DbColumnParseResult;", "initClassField", "(Ljava/lang/reflect/Field;)Lcom/heytap/baselib/database/annotation/parse/result/DbColumnParseResult;", "", "fieldName", "changeFieldName2DbName", "(Ljava/lang/String;)Ljava/lang/String;", "dbClass", "getCreateTableSql", "(Ljava/lang/Class;)Ljava/lang/String;", "columnType", "getColumnType", "defaultValue", "", "getColumnDefaultValue", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;", "", "oldVersion", "", "getNewColumnSql", "(Ljava/lang/Class;I)Ljava/util/List;", "", "dbEntityClasses", "Lkotlin/n;", "initDbConfig", "([Ljava/lang/Class;)V", "getCreateSql", "()[Ljava/lang/String;", "getCreateIndicesSql", "getUpdateSql", "(I)[Ljava/lang/String;", "getDbTableName", "", "getDbColumnMap", "(Ljava/lang/Class;)Ljava/util/Map;", "Ljava/util/HashMap;", "mDbTableMap", "Ljava/util/HashMap;", "", "mDbColumnMap", "Companion", "TapDatabase"}, k = 1, mv = {1, 4, 0})
public final class DbAnnotationParser implements IDbAnnotationParser {
    private static final String TAG = "DbAnnotationParser";
    private final HashMap<Class<?>, DbTableParseResult> mDbTableMap = new HashMap<>();
    private final HashMap<Class<?>, Map<String, DbColumnParseResult>> mDbColumnMap = new HashMap<>();

    private final String changeFieldName2DbName(String fieldName) {
        StringBuilder sb2 = new StringBuilder();
        int length = fieldName.length();
        for (int i9 = 0; i9 < length; i9++) {
            char cCharAt = fieldName.charAt(i9);
            if (Character.isUpperCase(cCharAt)) {
                sb2.append("_");
                sb2.append(Character.toLowerCase(cCharAt));
            } else {
                sb2.append(cCharAt);
            }
        }
        String string = sb2.toString();
        j.c(string, "sb.toString()");
        return string;
    }

    private final Object getColumnDefaultValue(Class<?> columnType, String defaultValue) {
        Object objM48constructorimpl;
        Object objM48constructorimpl2;
        Object objM48constructorimpl3;
        Object objM48constructorimpl4;
        Object objM48constructorimpl5;
        if (columnType == null || defaultValue == null || defaultValue.length() == 0 || o.h0(defaultValue)) {
            return null;
        }
        Class cls = Integer.TYPE;
        if (j.b(cls, columnType) || j.b(cls, columnType)) {
            try {
                objM48constructorimpl = Result.m48constructorimpl(Integer.valueOf(Integer.parseInt(defaultValue)));
            } catch (Throwable th) {
                objM48constructorimpl = Result.m48constructorimpl(d.a(th));
            }
            if (Result.m53isFailureimpl(objM48constructorimpl)) {
                return null;
            }
            return objM48constructorimpl;
        }
        Class cls2 = Long.TYPE;
        if (j.b(cls2, columnType) || j.b(cls2, columnType)) {
            try {
                objM48constructorimpl2 = Result.m48constructorimpl(Long.valueOf(Long.parseLong(defaultValue)));
            } catch (Throwable th2) {
                objM48constructorimpl2 = Result.m48constructorimpl(d.a(th2));
            }
            if (Result.m53isFailureimpl(objM48constructorimpl2)) {
                return null;
            }
            return objM48constructorimpl2;
        }
        Class cls3 = Double.TYPE;
        if (j.b(cls3, columnType) || j.b(cls3, columnType)) {
            try {
                objM48constructorimpl3 = Result.m48constructorimpl(Double.valueOf(Double.parseDouble(defaultValue)));
            } catch (Throwable th3) {
                objM48constructorimpl3 = Result.m48constructorimpl(d.a(th3));
            }
            if (Result.m53isFailureimpl(objM48constructorimpl3)) {
                return null;
            }
            return objM48constructorimpl3;
        }
        Class cls4 = Float.TYPE;
        if (j.b(cls4, columnType) || j.b(cls4, columnType)) {
            try {
                objM48constructorimpl4 = Result.m48constructorimpl(Float.valueOf(Float.parseFloat(defaultValue)));
            } catch (Throwable th4) {
                objM48constructorimpl4 = Result.m48constructorimpl(d.a(th4));
            }
            if (Result.m53isFailureimpl(objM48constructorimpl4)) {
                return null;
            }
            return objM48constructorimpl4;
        }
        Class cls5 = Boolean.TYPE;
        if (!j.b(cls5, columnType) && !j.b(cls5, columnType)) {
            return defaultValue;
        }
        try {
            objM48constructorimpl5 = Result.m48constructorimpl(Integer.valueOf(Integer.parseInt(defaultValue)));
        } catch (Throwable th5) {
            objM48constructorimpl5 = Result.m48constructorimpl(d.a(th5));
        }
        if (Result.m53isFailureimpl(objM48constructorimpl5)) {
            return null;
        }
        return objM48constructorimpl5;
    }

    private final String getColumnType(Class<?> columnType) {
        if (columnType == null) {
            return null;
        }
        Class cls = Integer.TYPE;
        if (!j.b(cls, columnType) && !j.b(cls, columnType)) {
            Class cls2 = Long.TYPE;
            if (!j.b(cls2, columnType) && !j.b(cls2, columnType)) {
                Class cls3 = Double.TYPE;
                if (!j.b(cls3, columnType) && !j.b(cls3, columnType)) {
                    Class cls4 = Float.TYPE;
                    if (!j.b(cls4, columnType) && !j.b(cls4, columnType)) {
                        if (String.class.equals(columnType)) {
                            return "text";
                        }
                        Class cls5 = Boolean.TYPE;
                        if (j.b(cls5, columnType) || j.b(cls5, columnType)) {
                            return "integer";
                        }
                        if (byte[].class.equals(columnType)) {
                            return "blob";
                        }
                        if (List.class.equals(columnType)) {
                            return "text";
                        }
                        return null;
                    }
                }
                return "real";
            }
        }
        return "integer";
    }

    private final String getCreateTableSql(Class<?> dbClass) {
        DbTableParseResult dbTableParseResult;
        Map<String, DbColumnParseResult> map;
        if (dbClass != null && (dbTableParseResult = this.mDbTableMap.get(dbClass)) != null) {
            String tableName = dbTableParseResult.getTableName();
            if (!TextUtils.isEmpty(tableName) && (map = this.mDbColumnMap.get(dbClass)) != null) {
                StringBuilder sbV = e.v("create table ", tableName, " ( _id integer primary key autoincrement, ");
                Set<Map.Entry<String, DbColumnParseResult>> setEntrySet = map.entrySet();
                int size = setEntrySet.size();
                int i9 = 0;
                for (Map.Entry<String, DbColumnParseResult> entry : setEntrySet) {
                    i9++;
                    String key = entry.getKey();
                    DbColumnParseResult value = entry.getValue();
                    if (!TextUtils.isEmpty(key)) {
                        String columnName = value.getColumnName();
                        String columnType = getColumnType(value.getColumnType());
                        Object columnDefaultValue = getColumnDefaultValue(value.getColumnType(), value.getDefaultValue());
                        sbV.append(columnName);
                        sbV.append(" ");
                        sbV.append(columnType);
                        if (value.getIsUnique()) {
                            sbV.append(" not null unique");
                        }
                        if (columnDefaultValue != null) {
                            sbV.append(" default ");
                            sbV.append(columnDefaultValue);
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
        }
        return null;
    }

    private final List<String> getNewColumnSql(Class<?> dbClass, int oldVersion) {
        ArrayList arrayList = null;
        if (dbClass == null) {
            return null;
        }
        DbTableParseResult dbTableParseResult = this.mDbTableMap.get(dbClass);
        if (dbTableParseResult != null) {
            String tableName = dbTableParseResult.getTableName();
            if (TextUtils.isEmpty(tableName)) {
                return null;
            }
            Map<String, DbColumnParseResult> map = this.mDbColumnMap.get(dbClass);
            if (map != null) {
                arrayList = new ArrayList();
                for (Map.Entry<String, DbColumnParseResult> entry : map.entrySet()) {
                    String key = entry.getKey();
                    DbColumnParseResult value = entry.getValue();
                    if (!TextUtils.isEmpty(key) && value.getAddedVersion() > oldVersion) {
                        StringBuilder sbV = e.v("alter table ", tableName, " add column ");
                        sbV.append(value.getColumnName());
                        sbV.append(" ");
                        sbV.append(getColumnType(value.getColumnType()));
                        if (value.getIsUnique()) {
                            sbV.append(" not null unique");
                        }
                        Object columnDefaultValue = getColumnDefaultValue(value.getColumnType(), value.getDefaultValue());
                        if (columnDefaultValue != null) {
                            sbV.append(" default ");
                            sbV.append(columnDefaultValue);
                        }
                        arrayList.add(sbV.toString());
                    }
                }
            }
        }
        return arrayList;
    }

    private final DbTableParseResult initClassAnnotations(Class<?> clazz) {
        try {
            DbEntity dbEntity = (DbEntity) clazz.getAnnotation(DbEntity.class);
            if (dbEntity == null) {
                return null;
            }
            DbTableParseResult dbTableParseResult = new DbTableParseResult();
            dbTableParseResult.setAddedVersion(dbEntity.addedVersion());
            dbTableParseResult.setTableName(dbEntity.tableName());
            dbTableParseResult.setIndices(dbEntity.indices());
            return dbTableParseResult;
        } catch (Exception e3) {
            TLog.w$default(TLog.INSTANCE, TAG, null, e3, 2, null);
            return null;
        }
    }

    private final DbColumnParseResult initClassField(Field field) {
        try {
            field.setAccessible(true);
            DbFiled dbFiled = (DbFiled) field.getAnnotation(DbFiled.class);
            if (dbFiled == null) {
                return null;
            }
            DbColumnParseResult dbColumnParseResult = new DbColumnParseResult();
            if (dbFiled.dbColumnName().length() == 0) {
                String name = field.getName();
                j.c(name, "field.name");
                dbColumnParseResult.setColumnName(changeFieldName2DbName(name));
            } else {
                dbColumnParseResult.setColumnName(dbFiled.dbColumnName());
            }
            dbColumnParseResult.setAddedVersion(dbFiled.addedVersion());
            dbColumnParseResult.setColumnType(field.getType());
            dbColumnParseResult.setUnique(dbFiled.isUnique());
            dbColumnParseResult.setDefaultValue(dbFiled.defaultValue());
            return dbColumnParseResult;
        } catch (Exception e3) {
            TLog.w$default(TLog.INSTANCE, TAG, null, e3, 2, null);
            return null;
        }
    }

    @Override // com.heytap.baselib.database.annotation.parse.IDbAnnotationParser
    public String[] getCreateIndicesSql() {
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<Class<?>, DbTableParseResult>> it = this.mDbTableMap.entrySet().iterator();
        while (it.hasNext()) {
            DbTableParseResult value = it.next().getValue();
            String tableName = value.getTableName();
            if (tableName != null) {
                Index[] indices = value.getIndices();
                if (indices.length != 0) {
                    for (Index index : indices) {
                        ArrayList arrayList2 = new ArrayList();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("index_".concat(tableName));
                        for (String str : index.value()) {
                            sb2.append("_" + str);
                            arrayList2.add(str);
                        }
                        SqlHelper.Companion companion = SqlHelper.INSTANCE;
                        String string = sb2.toString();
                        j.c(string, "indexNameBuilder.toString()");
                        String createIndicesSql = companion.getCreateIndicesSql(string, tableName, arrayList2);
                        if (createIndicesSql != null) {
                            arrayList.add(createIndicesSql);
                        }
                    }
                }
            }
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array != null) {
            return (String[]) array;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    @Override // com.heytap.baselib.database.annotation.parse.IDbAnnotationParser
    public String[] getCreateSql() {
        ArrayList arrayList = new ArrayList();
        Set<Map.Entry<Class<?>, DbTableParseResult>> setEntrySet = this.mDbTableMap.entrySet();
        j.c(setEntrySet, "mDbTableMap.entries");
        Iterator<Map.Entry<Class<?>, DbTableParseResult>> it = setEntrySet.iterator();
        while (it.hasNext()) {
            String createTableSql = getCreateTableSql(it.next().getKey());
            if (createTableSql != null) {
                arrayList.add(createTableSql);
            }
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array != null) {
            return (String[]) array;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    @Override // com.heytap.baselib.database.annotation.parse.IDbAnnotationParser
    public Map<String, DbColumnParseResult> getDbColumnMap(Class<?> clazz) {
        j.h(clazz, "clazz");
        return this.mDbColumnMap.get(clazz);
    }

    @Override // com.heytap.baselib.database.annotation.parse.IDbAnnotationParser
    public String getDbTableName(Class<?> clazz) {
        j.h(clazz, "clazz");
        DbTableParseResult dbTableParseResult = this.mDbTableMap.get(clazz);
        if (dbTableParseResult != null) {
            return dbTableParseResult.getTableName();
        }
        return null;
    }

    @Override // com.heytap.baselib.database.annotation.parse.IDbAnnotationParser
    public String[] getUpdateSql(int oldVersion) {
        ArrayList arrayList = new ArrayList();
        Set<Map.Entry<Class<?>, DbTableParseResult>> setEntrySet = this.mDbTableMap.entrySet();
        j.c(setEntrySet, "mDbTableMap.entries");
        for (Map.Entry<Class<?>, DbTableParseResult> entry : setEntrySet) {
            Class<?> key = entry.getKey();
            if (entry.getValue().getAddedVersion() > oldVersion) {
                String createTableSql = getCreateTableSql(key);
                if (createTableSql != null) {
                    arrayList.add(createTableSql);
                }
            } else {
                List<String> newColumnSql = getNewColumnSql(key, oldVersion);
                if (newColumnSql != null && !newColumnSql.isEmpty()) {
                    arrayList.addAll(newColumnSql);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array != null) {
            return (String[]) array;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    @Override // com.heytap.baselib.database.annotation.parse.IDbAnnotationParser
    public void initDbConfig(Class<?>[] dbEntityClasses) {
        DbColumnParseResult dbColumnParseResultInitClassField;
        j.h(dbEntityClasses, "dbEntityClasses");
        for (Class<?> cls : dbEntityClasses) {
            Field[] declaredFields = cls.getDeclaredFields();
            j.c(declaredFields, "dbEntity.declaredFields");
            DbTableParseResult dbTableParseResultInitClassAnnotations = initClassAnnotations(cls);
            if (dbTableParseResultInitClassAnnotations != null) {
                this.mDbTableMap.put(cls, dbTableParseResultInitClassAnnotations);
                for (Field field : declaredFields) {
                    if (field != null && (dbColumnParseResultInitClassField = initClassField(field)) != null) {
                        Map<String, DbColumnParseResult> map = this.mDbColumnMap.get(cls);
                        if (map == null) {
                            map = new HashMap<>();
                            this.mDbColumnMap.put(cls, map);
                        }
                        String name = field.getName();
                        j.c(name, "dbField.name");
                        map.put(name, dbColumnParseResultInitClassField);
                    }
                }
            }
        }
    }
}
