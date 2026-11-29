package com.heytap.baselib.database;

import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.os.Looper;
import com.heytap.backup.sdk.common.plugin.BRPluginConfig;
import com.heytap.baselib.database.annotation.parse.DbAnnotationParser;
import com.heytap.baselib.database.annotation.parse.IDbAnnotationParser;
import com.heytap.baselib.database.param.QueryParam;
import com.heytap.baselib.database.utils.SQLiteDowngradeException;
import com.heytap.baselib.utils.TLog;
import j0.b;
import j0.c;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import k0.e;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import sf.a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000 A2\u00020\u0001:\u0003BACB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ3\u0010\u0015\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0014\"\u0004\b\u0000\u0010\u000f2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00142\u0006\u0010\u0011\u001a\u00020\u00102\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0016J\u001b\u0010\u001a\u001a\u00020\u00192\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0012H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001a\u001a\u00020\u00192\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u00122\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001a\u0010\u001eJ-\u0010%\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u00142\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b%\u0010&J-\u0010(\u001a\u00020\u00192\u0006\u0010'\u001a\u00020\u00172\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0012H\u0016¢\u0006\u0004\b(\u0010)J%\u0010*\u001a\u00020\u00192\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0012H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u001cH\u0016¢\u0006\u0004\b-\u0010.J3\u0010/\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0014\"\u0004\b\u0000\u0010\u000f2\u0006\u0010,\u001a\u00020\u001c2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0016¢\u0006\u0004\b/\u00100J\u001f\u00101\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00142\u0006\u0010,\u001a\u00020\u001cH\u0016¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u00020\b2\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\bH\u0016¢\u0006\u0004\b7\u0010\nR\u0014\u00109\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0017\u0010<\u001a\u00020;8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010@¨\u0006D"}, d2 = {"Lcom/heytap/baselib/database/TapDatabase;", "Lcom/heytap/baselib/database/ITapDatabase;", "Landroid/content/Context;", "context", "Lcom/heytap/baselib/database/DbConfig;", "dbConfig", "<init>", "(Landroid/content/Context;Lcom/heytap/baselib/database/DbConfig;)V", "Lkotlin/n;", "checkMainIO", "()V", "Lcom/heytap/baselib/database/DbQueueExecutor;", "queueExecutor", "doInQueue", "(Lcom/heytap/baselib/database/DbQueueExecutor;)V", "T", "Lcom/heytap/baselib/database/param/QueryParam;", "queryParam", "Ljava/lang/Class;", "classType", "", "query", "(Lcom/heytap/baselib/database/param/QueryParam;Ljava/lang/Class;)Ljava/util/List;", "Landroid/content/ContentValues;", "queryContent", "", "queryDataCount", "(Ljava/lang/Class;)I", "", "whereClause", "(Ljava/lang/Class;Ljava/lang/String;)I", "", "entityList", "Lcom/heytap/baselib/database/ITapDatabase$InsertType;", "insertType", "", "", "insert", "(Ljava/util/List;Lcom/heytap/baselib/database/ITapDatabase$InsertType;)[Ljava/lang/Long;", "values", "update", "(Landroid/content/ContentValues;Ljava/lang/String;Ljava/lang/Class;)I", "delete", "(Ljava/lang/String;Ljava/lang/Class;)I", "sql", "execSql", "(Ljava/lang/String;)V", "rawQuery", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/util/List;", "rawQueryContent", "(Ljava/lang/String;)Ljava/util/List;", "Lcom/heytap/baselib/database/IDbTransactionCallback;", "callback", "doTransaction", "(Lcom/heytap/baselib/database/IDbTransactionCallback;)V", "close", "Lcom/heytap/baselib/database/annotation/parse/IDbAnnotationParser;", "mParser", "Lcom/heytap/baselib/database/annotation/parse/IDbAnnotationParser;", "Lj0/c;", "mDbHelper", "Lj0/c;", "getMDbHelper", "()Landroid/arch/persistence/db/SupportSQLiteOpenHelper;", "Lcom/heytap/baselib/database/DbConfig;", "Companion", "Callback", "TransactionDb", "TapDatabase"}, k = 1, mv = {1, 4, 0})
public class TapDatabase implements ITapDatabase {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy sExecutor$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (a) new a() { // from class: com.heytap.baselib.database.TapDatabase$Companion$sExecutor$2
        @Override // sf.a
        /* JADX INFO: renamed from: invoke */
        public final ExecutorService mo43invoke() {
            return Executors.newSingleThreadExecutor();
        }
    });
    private DbConfig dbConfig;
    private final c mDbHelper;
    private final IDbAnnotationParser mParser;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0096\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u000f\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/heytap/baselib/database/TapDatabase$Callback;", "Lj0/b;", "", BRPluginConfig.VERSION, "<init>", "(Lcom/heytap/baselib/database/TapDatabase;I)V", "Lj0/a;", "db", "Lkotlin/n;", "onCreate", "(Lj0/a;)V", "oldVersion", "newVersion", "onUpgrade", "(Lj0/a;II)V", "onDowngrade", "TapDatabase"}, k = 1, mv = {1, 4, 0})
    public class Callback extends b {
        public Callback(int i9) {
            super(i9);
        }

        public void onCreate(j0.a db2) {
            j.h(db2, "db");
            String[] createSql = TapDatabase.this.mParser.getCreateSql();
            if (createSql != null) {
                for (String str : createSql) {
                    try {
                        ((k0.b) db2).f10581a.execSQL(str);
                    } catch (Exception e3) {
                        TLog.w$default(TLog.INSTANCE, null, null, e3, 3, null);
                    }
                }
            }
            String[] createIndicesSql = TapDatabase.this.mParser.getCreateIndicesSql();
            if (createIndicesSql != null) {
                for (String str2 : createIndicesSql) {
                    try {
                        ((k0.b) db2).f10581a.execSQL(str2);
                    } catch (Exception e10) {
                        TLog.w$default(TLog.INSTANCE, null, null, e10, 3, null);
                    }
                }
            }
        }

        public void onDowngrade(j0.a db2, int oldVersion, int newVersion) {
            TapDatabase.this.dbConfig.getMDowngradeCallback().onDowngrade(db2, oldVersion, newVersion);
        }

        public void onUpgrade(j0.a db2, int oldVersion, int newVersion) {
            String[] updateSql;
            j.h(db2, "db");
            if (oldVersion < newVersion && (updateSql = TapDatabase.this.mParser.getUpdateSql(oldVersion)) != null) {
                for (String str : updateSql) {
                    try {
                        ((k0.b) db2).f10581a.execSQL(str);
                    } catch (Exception e3) {
                        TLog.w$default(TLog.INSTANCE, null, null, e3, 3, null);
                    }
                }
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/heytap/baselib/database/TapDatabase$Companion;", "", "()V", "sExecutor", "Ljava/util/concurrent/ExecutorService;", "getSExecutor", "()Ljava/util/concurrent/ExecutorService;", "sExecutor$delegate", "Lkotlin/Lazy;", "TapDatabase"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        public final ExecutorService getSExecutor() {
            return (ExecutorService) TapDatabase.sExecutor$delegate.getValue();
        }

        public /* synthetic */ Companion(f fVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ3\u0010\u0013\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0012\"\u0004\b\u0000\u0010\r2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J\u001b\u0010\u0018\u001a\u00020\u00172\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u0018\u001a\u00020\u00172\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00102\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u0018\u0010\u001cJ-\u0010#\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00122\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b#\u0010$J-\u0010&\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u00152\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0016¢\u0006\u0004\b&\u0010'J%\u0010(\u001a\u00020\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\n2\u0006\u0010*\u001a\u00020\u001aH\u0016¢\u0006\u0004\b+\u0010,J3\u0010-\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0012\"\u0004\b\u0000\u0010\r2\u0006\u0010*\u001a\u00020\u001a2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0016¢\u0006\u0004\b-\u0010.J\u001f\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00122\u0006\u0010*\u001a\u00020\u001aH\u0016¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020\n2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\nH\u0016¢\u0006\u0004\b5\u00106R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00107R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00108¨\u00069"}, d2 = {"Lcom/heytap/baselib/database/TapDatabase$TransactionDb;", "Lcom/heytap/baselib/database/ITapDatabase;", "Lj0/a;", "mDb", "Lcom/heytap/baselib/database/annotation/parse/IDbAnnotationParser;", "mParser", "<init>", "(Lcom/heytap/baselib/database/TapDatabase;Landroid/arch/persistence/db/SupportSQLiteDatabase;Lcom/heytap/baselib/database/annotation/parse/IDbAnnotationParser;)V", "Lcom/heytap/baselib/database/DbQueueExecutor;", "queueExecutor", "Lkotlin/n;", "doInQueue", "(Lcom/heytap/baselib/database/DbQueueExecutor;)V", "T", "Lcom/heytap/baselib/database/param/QueryParam;", "queryParam", "Ljava/lang/Class;", "classType", "", "query", "(Lcom/heytap/baselib/database/param/QueryParam;Ljava/lang/Class;)Ljava/util/List;", "Landroid/content/ContentValues;", "queryContent", "", "queryDataCount", "(Ljava/lang/Class;)I", "", "whereClause", "(Ljava/lang/Class;Ljava/lang/String;)I", "", "entityList", "Lcom/heytap/baselib/database/ITapDatabase$InsertType;", "insertType", "", "", "insert", "(Ljava/util/List;Lcom/heytap/baselib/database/ITapDatabase$InsertType;)[Ljava/lang/Long;", "values", "update", "(Landroid/content/ContentValues;Ljava/lang/String;Ljava/lang/Class;)I", "delete", "(Ljava/lang/String;Ljava/lang/Class;)I", "sql", "execSql", "(Ljava/lang/String;)V", "rawQuery", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/util/List;", "rawQueryContent", "(Ljava/lang/String;)Ljava/util/List;", "Lcom/heytap/baselib/database/IDbTransactionCallback;", "callback", "doTransaction", "(Lcom/heytap/baselib/database/IDbTransactionCallback;)V", "close", "()V", "Lj0/a;", "Lcom/heytap/baselib/database/annotation/parse/IDbAnnotationParser;", "TapDatabase"}, k = 1, mv = {1, 4, 0})
    public final class TransactionDb implements ITapDatabase {
        private final j0.a mDb;
        private final IDbAnnotationParser mParser;
        final /* synthetic */ TapDatabase this$0;

        public TransactionDb(TapDatabase tapDatabase, j0.a mDb, IDbAnnotationParser mParser) {
            j.h(mDb, "mDb");
            j.h(mParser, "mParser");
            this.this$0 = tapDatabase;
            this.mDb = mDb;
            this.mParser = mParser;
        }

        @Override // com.heytap.baselib.database.ITapDatabase
        public void close() {
            throw new UnsupportedOperationException("Do not call this method in transaction!");
        }

        @Override // com.heytap.baselib.database.ITapDatabase
        public int delete(String whereClause, Class<?> classType) {
            j.h(classType, "classType");
            return DbInjector.INSTANCE.deleteEntity(this.mParser, classType, this.mDb, whereClause);
        }

        @Override // com.heytap.baselib.database.ITapDatabase
        public void doInQueue(DbQueueExecutor queueExecutor) {
            j.h(queueExecutor, "queueExecutor");
            throw new UnsupportedOperationException("Do not call this method in transaction!");
        }

        @Override // com.heytap.baselib.database.ITapDatabase
        public void doTransaction(IDbTransactionCallback callback) {
            j.h(callback, "callback");
            throw new UnsupportedOperationException("Do not call this method in transaction!");
        }

        @Override // com.heytap.baselib.database.ITapDatabase
        public void execSql(String sql) {
            j.h(sql, "sql");
            try {
                ((k0.b) this.mDb).f10581a.execSQL(sql);
            } catch (Exception e3) {
                TLog.w$default(TLog.INSTANCE, null, null, e3, 3, null);
            }
        }

        @Override // com.heytap.baselib.database.ITapDatabase
        public Long[] insert(List<? extends Object> entityList, ITapDatabase.InsertType insertType) {
            j.h(entityList, "entityList");
            j.h(insertType, "insertType");
            return DbInjector.INSTANCE.insertEntity(this.mParser, this.mDb, entityList, insertType);
        }

        @Override // com.heytap.baselib.database.ITapDatabase
        public <T> List<T> query(QueryParam queryParam, Class<T> classType) {
            j.h(queryParam, "queryParam");
            j.h(classType, "classType");
            return DbInjector.INSTANCE.getEntity(this.mParser, classType, this.mDb, queryParam);
        }

        @Override // com.heytap.baselib.database.ITapDatabase
        public List<ContentValues> queryContent(QueryParam queryParam, Class<?> classType) {
            j.h(queryParam, "queryParam");
            j.h(classType, "classType");
            return DbInjector.INSTANCE.getContent(this.mParser, classType, this.mDb, queryParam);
        }

        @Override // com.heytap.baselib.database.ITapDatabase
        public int queryDataCount(Class<?> classType) {
            j.h(classType, "classType");
            return DbInjector.INSTANCE.queryDataCount(this.mParser, classType, this.mDb);
        }

        @Override // com.heytap.baselib.database.ITapDatabase
        public <T> List<T> rawQuery(String sql, Class<T> classType) {
            j.h(sql, "sql");
            j.h(classType, "classType");
            return DbInjector.INSTANCE.getEntity(this.mParser, classType, this.mDb, sql);
        }

        @Override // com.heytap.baselib.database.ITapDatabase
        public List<ContentValues> rawQueryContent(String sql) {
            j.h(sql, "sql");
            return DbInjector.INSTANCE.getContent(this.mDb, sql);
        }

        @Override // com.heytap.baselib.database.ITapDatabase
        public int update(ContentValues values, String whereClause, Class<?> classType) {
            j.h(values, "values");
            j.h(classType, "classType");
            return DbInjector.INSTANCE.updateEntity(this.mParser, this.mDb, values, classType, whereClause);
        }

        @Override // com.heytap.baselib.database.ITapDatabase
        public int queryDataCount(Class<?> classType, String whereClause) {
            j.h(classType, "classType");
            return DbInjector.INSTANCE.queryDataCount(this.mParser, classType, whereClause, this.mDb);
        }
    }

    public TapDatabase(Context context, DbConfig dbConfig) {
        j.h(context, "context");
        j.h(dbConfig, "dbConfig");
        this.dbConfig = dbConfig;
        DbAnnotationParser dbAnnotationParser = new DbAnnotationParser();
        this.mParser = dbAnnotationParser;
        context = context instanceof Activity ? ((Activity) context).getApplicationContext() : context;
        dbAnnotationParser.initDbConfig(this.dbConfig.getDbTableClasses());
        String dbName = this.dbConfig.getDbName();
        Callback callback = new Callback(this.dbConfig.getDbVersion());
        if (context == null) {
            throw new IllegalArgumentException("Must set a non-null context to create the configuration.");
        }
        this.mDbHelper = new e(context, dbName, callback);
    }

    private final void checkMainIO() {
        if (this.dbConfig.getMainIOCheck() && j.b(Looper.getMainLooper(), Looper.myLooper())) {
            throw new RuntimeException("should not run sqlite on main thread");
        }
    }

    @Override // com.heytap.baselib.database.ITapDatabase
    public void close() throws IOException {
        this.mDbHelper.close();
    }

    @Override // com.heytap.baselib.database.ITapDatabase
    public int delete(String whereClause, Class<?> classType) throws Exception {
        j.h(classType, "classType");
        checkMainIO();
        try {
            j0.a db2 = ((e) this.mDbHelper).a().c();
            DbInjector dbInjector = DbInjector.INSTANCE;
            IDbAnnotationParser iDbAnnotationParser = this.mParser;
            j.c(db2, "db");
            dbInjector.deleteEntity(iDbAnnotationParser, classType, db2, whereClause);
            return 0;
        } catch (Exception e3) {
            if (e3 instanceof SQLiteDowngradeException) {
                throw e3;
            }
            TLog.w$default(TLog.INSTANCE, null, null, e3, 3, null);
            return 0;
        }
    }

    @Override // com.heytap.baselib.database.ITapDatabase
    public void doInQueue(final DbQueueExecutor queueExecutor) {
        j.h(queueExecutor, "queueExecutor");
        INSTANCE.getSExecutor().submit(new Runnable() { // from class: com.heytap.baselib.database.TapDatabase.doInQueue.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    queueExecutor.onExecute(TapDatabase.this);
                } catch (Exception e3) {
                    TLog.w$default(TLog.INSTANCE, null, null, e3, 3, null);
                }
            }
        });
    }

    @Override // com.heytap.baselib.database.ITapDatabase
    public void doTransaction(IDbTransactionCallback callback) {
        j.h(callback, "callback");
        j0.a aVarC = null;
        try {
            try {
                aVarC = ((e) this.mDbHelper).a().c();
                if (aVarC != null) {
                    ((k0.b) aVarC).f10581a.beginTransaction();
                    if (callback.onTransaction(new TransactionDb(this, aVarC, this.mParser))) {
                        ((k0.b) aVarC).f10581a.setTransactionSuccessful();
                    }
                }
                if (aVarC == null) {
                    return;
                }
            } catch (Exception e3) {
                if (e3 instanceof SQLiteDowngradeException) {
                    throw e3;
                }
                TLog.w$default(TLog.INSTANCE, null, null, e3, 3, null);
                if (aVarC == null) {
                    return;
                }
            }
            TapDatabaseKt.endTransactionSafety(aVarC);
        } catch (Throwable th) {
            if (aVarC != null) {
                TapDatabaseKt.endTransactionSafety(aVarC);
            }
            throw th;
        }
    }

    @Override // com.heytap.baselib.database.ITapDatabase
    public void execSql(String sql) throws Exception {
        j.h(sql, "sql");
        checkMainIO();
        try {
            ((k0.b) ((e) this.mDbHelper).a().c()).f10581a.execSQL(sql);
        } catch (Exception e3) {
            if (e3 instanceof SQLiteDowngradeException) {
                throw e3;
            }
            TLog.w$default(TLog.INSTANCE, null, null, e3, 3, null);
        }
    }

    public final c getMDbHelper() {
        return this.mDbHelper;
    }

    @Override // com.heytap.baselib.database.ITapDatabase
    public Long[] insert(List<? extends Object> entityList, ITapDatabase.InsertType insertType) throws Exception {
        j.h(entityList, "entityList");
        j.h(insertType, "insertType");
        checkMainIO();
        try {
            j0.a db2 = ((e) this.mDbHelper).a().c();
            DbInjector dbInjector = DbInjector.INSTANCE;
            IDbAnnotationParser iDbAnnotationParser = this.mParser;
            j.c(db2, "db");
            return dbInjector.insertEntity(iDbAnnotationParser, db2, entityList, insertType);
        } catch (Exception e3) {
            if (e3 instanceof SQLiteDowngradeException) {
                throw e3;
            }
            TLog.w$default(TLog.INSTANCE, null, null, e3, 3, null);
            return null;
        }
    }

    @Override // com.heytap.baselib.database.ITapDatabase
    public <T> List<T> query(QueryParam queryParam, Class<T> classType) throws Exception {
        j.h(queryParam, "queryParam");
        j.h(classType, "classType");
        checkMainIO();
        try {
            j0.a db2 = ((e) this.mDbHelper).b();
            DbInjector dbInjector = DbInjector.INSTANCE;
            IDbAnnotationParser iDbAnnotationParser = this.mParser;
            j.c(db2, "db");
            return dbInjector.getEntity(iDbAnnotationParser, classType, db2, queryParam);
        } catch (Exception e3) {
            if (e3 instanceof SQLiteDowngradeException) {
                throw e3;
            }
            TLog.w$default(TLog.INSTANCE, null, null, e3, 3, null);
            return null;
        }
    }

    @Override // com.heytap.baselib.database.ITapDatabase
    public List<ContentValues> queryContent(QueryParam queryParam, Class<?> classType) throws Exception {
        j.h(queryParam, "queryParam");
        j.h(classType, "classType");
        checkMainIO();
        try {
            j0.a db2 = ((e) this.mDbHelper).b();
            DbInjector dbInjector = DbInjector.INSTANCE;
            IDbAnnotationParser iDbAnnotationParser = this.mParser;
            j.c(db2, "db");
            return dbInjector.getContent(iDbAnnotationParser, classType, db2, queryParam);
        } catch (Exception e3) {
            if (e3 instanceof SQLiteDowngradeException) {
                throw e3;
            }
            TLog.w$default(TLog.INSTANCE, null, null, e3, 3, null);
            return null;
        }
    }

    @Override // com.heytap.baselib.database.ITapDatabase
    public int queryDataCount(Class<?> classType) throws Exception {
        j.h(classType, "classType");
        checkMainIO();
        try {
            j0.a db2 = ((e) this.mDbHelper).b();
            DbInjector dbInjector = DbInjector.INSTANCE;
            IDbAnnotationParser iDbAnnotationParser = this.mParser;
            j.c(db2, "db");
            return dbInjector.queryDataCount(iDbAnnotationParser, classType, db2);
        } catch (Exception e3) {
            if (e3 instanceof SQLiteDowngradeException) {
                throw e3;
            }
            TLog.w$default(TLog.INSTANCE, null, null, e3, 3, null);
            return 0;
        }
    }

    @Override // com.heytap.baselib.database.ITapDatabase
    public <T> List<T> rawQuery(String sql, Class<T> classType) throws Exception {
        j.h(sql, "sql");
        j.h(classType, "classType");
        checkMainIO();
        try {
            j0.a db2 = ((e) this.mDbHelper).b();
            DbInjector dbInjector = DbInjector.INSTANCE;
            IDbAnnotationParser iDbAnnotationParser = this.mParser;
            j.c(db2, "db");
            return dbInjector.getEntity(iDbAnnotationParser, classType, db2, sql);
        } catch (Exception e3) {
            if (e3 instanceof SQLiteDowngradeException) {
                throw e3;
            }
            TLog.w$default(TLog.INSTANCE, null, null, e3, 3, null);
            return null;
        }
    }

    @Override // com.heytap.baselib.database.ITapDatabase
    public List<ContentValues> rawQueryContent(String sql) throws Exception {
        j.h(sql, "sql");
        checkMainIO();
        try {
            j0.a db2 = ((e) this.mDbHelper).b();
            DbInjector dbInjector = DbInjector.INSTANCE;
            j.c(db2, "db");
            return dbInjector.getContent(db2, sql);
        } catch (Exception e3) {
            if (e3 instanceof SQLiteDowngradeException) {
                throw e3;
            }
            TLog.w$default(TLog.INSTANCE, null, null, e3, 3, null);
            return null;
        }
    }

    @Override // com.heytap.baselib.database.ITapDatabase
    public int update(ContentValues values, String whereClause, Class<?> classType) throws Exception {
        j.h(values, "values");
        j.h(classType, "classType");
        checkMainIO();
        try {
            j0.a db2 = ((e) this.mDbHelper).a().c();
            DbInjector dbInjector = DbInjector.INSTANCE;
            IDbAnnotationParser iDbAnnotationParser = this.mParser;
            j.c(db2, "db");
            dbInjector.updateEntity(iDbAnnotationParser, db2, values, classType, whereClause);
            return 0;
        } catch (Exception e3) {
            if (e3 instanceof SQLiteDowngradeException) {
                throw e3;
            }
            TLog.w$default(TLog.INSTANCE, null, null, e3, 3, null);
            return 0;
        }
    }

    @Override // com.heytap.baselib.database.ITapDatabase
    public int queryDataCount(Class<?> classType, String whereClause) throws Exception {
        j.h(classType, "classType");
        checkMainIO();
        try {
            j0.a db2 = ((e) this.mDbHelper).b();
            DbInjector dbInjector = DbInjector.INSTANCE;
            IDbAnnotationParser iDbAnnotationParser = this.mParser;
            j.c(db2, "db");
            return dbInjector.queryDataCount(iDbAnnotationParser, classType, whereClause, db2);
        } catch (Exception e3) {
            if (!(e3 instanceof SQLiteDowngradeException)) {
                TLog.w$default(TLog.INSTANCE, null, null, e3, 3, null);
                return 0;
            }
            throw e3;
        }
    }
}
