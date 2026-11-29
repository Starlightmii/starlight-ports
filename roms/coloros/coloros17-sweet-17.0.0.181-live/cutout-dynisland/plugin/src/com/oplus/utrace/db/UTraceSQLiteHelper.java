package com.oplus.utrace.db;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.utrace.lib.SpanType;
import com.oplus.utrace.lib.UTraceRecordV2;
import com.oplus.utrace.utils.Logs;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class UTraceSQLiteHelper extends SQLiteOpenHelper {
    private static final int CURRENT_VERSION = 2;
    public static final Companion Companion = new Companion(null);

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int updateType(int i, int i2) {
            if (i == UTraceRecordV2.Status.START.getValue()) {
                return i2 == UTraceRecordV2.StatusError.ERROR.getValue() ? UTraceRecordV2.RecordType.ERROR.getValue() : UTraceRecordV2.RecordType.START.getValue();
            }
            if (i != UTraceRecordV2.Status.END_COMPLETE.getValue() && i != UTraceRecordV2.Status.END_RETURN.getValue() && i != UTraceRecordV2.Status.END_GO_AHEAD.getValue()) {
                return UTraceRecordV2.RecordType.NONE.getValue();
            }
            return UTraceRecordV2.RecordType.END.getValue();
        }

        private Companion() {
        }
    }

    public /* synthetic */ UTraceSQLiteHelper(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, (i2 & 4) != 0 ? null : cursorFactory, (i2 & 8) != 0 ? 2 : i);
    }

    private final void createTable(SQLiteDatabase sQLiteDatabase, String str, String str2) {
        Object objA;
        Logs.INSTANCE.i("UTrace.Lib.SQLiteHelper", "createTable() table=" + str2);
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.execSQL(str);
                objA = Unit.a;
            } catch (Throwable th) {
                objA = b.a(th);
            }
        } else {
            objA = null;
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Logs.INSTANCE.w("UTrace.Lib.SQLiteHelper", "createTable table=" + str2 + " exception=" + thA);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0075 A[Catch: all -> 0x00ed, TryCatch #2 {all -> 0x00ed, blocks: (B:4:0x0066, B:6:0x006b, B:8:0x0070, B:10:0x0075, B:12:0x007a, B:14:0x007f, B:16:0x0084, B:18:0x0089, B:26:0x00e1, B:30:0x00e9, B:31:0x00ec, B:28:0x00e7, B:20:0x009b, B:22:0x00a1, B:25:0x00df), top: B:43:0x0066, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:12:0x007a A[Catch: all -> 0x00ed, TryCatch #2 {all -> 0x00ed, blocks: (B:4:0x0066, B:6:0x006b, B:8:0x0070, B:10:0x0075, B:12:0x007a, B:14:0x007f, B:16:0x0084, B:18:0x0089, B:26:0x00e1, B:30:0x00e9, B:31:0x00ec, B:28:0x00e7, B:20:0x009b, B:22:0x00a1, B:25:0x00df), top: B:43:0x0066, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:14:0x007f A[Catch: all -> 0x00ed, TryCatch #2 {all -> 0x00ed, blocks: (B:4:0x0066, B:6:0x006b, B:8:0x0070, B:10:0x0075, B:12:0x007a, B:14:0x007f, B:16:0x0084, B:18:0x0089, B:26:0x00e1, B:30:0x00e9, B:31:0x00ec, B:28:0x00e7, B:20:0x009b, B:22:0x00a1, B:25:0x00df), top: B:43:0x0066, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0084 A[Catch: all -> 0x00ed, TryCatch #2 {all -> 0x00ed, blocks: (B:4:0x0066, B:6:0x006b, B:8:0x0070, B:10:0x0075, B:12:0x007a, B:14:0x007f, B:16:0x0084, B:18:0x0089, B:26:0x00e1, B:30:0x00e9, B:31:0x00ec, B:28:0x00e7, B:20:0x009b, B:22:0x00a1, B:25:0x00df), top: B:43:0x0066, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:6:0x006b A[Catch: all -> 0x00ed, TryCatch #2 {all -> 0x00ed, blocks: (B:4:0x0066, B:6:0x006b, B:8:0x0070, B:10:0x0075, B:12:0x007a, B:14:0x007f, B:16:0x0084, B:18:0x0089, B:26:0x00e1, B:30:0x00e9, B:31:0x00ec, B:28:0x00e7, B:20:0x009b, B:22:0x00a1, B:25:0x00df), top: B:43:0x0066, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0070 A[Catch: all -> 0x00ed, TryCatch #2 {all -> 0x00ed, blocks: (B:4:0x0066, B:6:0x006b, B:8:0x0070, B:10:0x0075, B:12:0x007a, B:14:0x007f, B:16:0x0084, B:18:0x0089, B:26:0x00e1, B:30:0x00e9, B:31:0x00ec, B:28:0x00e7, B:20:0x009b, B:22:0x00a1, B:25:0x00df), top: B:43:0x0066, inners: #0, #1 }] */
    private final void upgrade2(SQLiteDatabase sQLiteDatabase) {
        Object objA;
        Cursor cursorQuery;
        String str = "alter table trace add column type integer DEFAULT " + UTraceRecordV2.RecordType.NONE.getValue();
        String str2 = "alter table trace add column spanType integer DEFAULT " + SpanType.CodeSpans.getValue();
        StringBuilder sb = new StringBuilder("update trace set statusCode=-3 where hasError=");
        UTraceRecordV2.StatusError statusError = UTraceRecordV2.StatusError.ERROR;
        sb.append(statusError.getValue());
        sb.append(" and trim(info)!=''");
        String string = sb.toString();
        String str3 = "update trace set statusCode=-1 where hasError=" + statusError.getValue() + " and trim(info)=''";
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.execSQL("create table traceConfig(traceId varchar(30) primary key,tags varchar(200),flags varchar(200))");
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.execSQL("alter table trace add column statusCode integer DEFAULT 0");
                }
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.execSQL(str);
                }
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.execSQL(str2);
                }
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.execSQL("alter table trace add column tags varchar(200) DEFAULT ''");
                }
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.execSQL(string);
                }
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.execSQL(str3);
                }
                if (sQLiteDatabase != null || (cursorQuery = sQLiteDatabase.query(UTraceSQLiteHelperKt.TRACE_TABLE_NAME, new String[]{"traceId", "status", UTraceSQLiteHelperKt.COL_HAS_ERROR}, null, null, null, null, null)) == null) {
                    objA = null;
                } else {
                    while (cursorQuery.moveToNext()) {
                        try {
                            String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("traceId"));
                            sQLiteDatabase.execSQL("update trace set type=" + Companion.updateType(cursorQuery.getInt(cursorQuery.getColumnIndex("status")), cursorQuery.getInt(cursorQuery.getColumnIndex(UTraceSQLiteHelperKt.COL_HAS_ERROR))) + " where traceId=" + string2);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                AbstractC0423o8.g(cursorQuery, th);
                                throw th2;
                            }
                        }
                    }
                    Unit unit = Unit.a;
                    cursorQuery.close();
                    objA = Unit.a;
                }
            } catch (Throwable th3) {
                objA = b.a(th3);
            }
        } else {
            if (sQLiteDatabase != null) {
                sQLiteDatabase.execSQL("alter table trace add column statusCode integer DEFAULT 0");
            }
            if (sQLiteDatabase != null) {
                sQLiteDatabase.execSQL(str);
            }
            if (sQLiteDatabase != null) {
                sQLiteDatabase.execSQL(str2);
            }
            if (sQLiteDatabase != null) {
                sQLiteDatabase.execSQL("alter table trace add column tags varchar(200) DEFAULT ''");
            }
            if (sQLiteDatabase != null) {
                sQLiteDatabase.execSQL(string);
            }
            if (sQLiteDatabase != null) {
                sQLiteDatabase.execSQL(str3);
            }
            if (sQLiteDatabase != null) {
                objA = null;
            } else {
                objA = null;
            }
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Logs.INSTANCE.w("UTrace.Lib.SQLiteHelper", "onUpgrade db exception: " + thA);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        Logs.INSTANCE.d("UTrace.Lib.SQLiteHelper", "onCreate db=" + sQLiteDatabase);
        createTable(sQLiteDatabase, UTraceSQLiteHelperKt.CREATE_TRACE_TABLE, UTraceSQLiteHelperKt.TRACE_TABLE_NAME);
        createTable(sQLiteDatabase, "create table traceConfig(traceId varchar(30) primary key,tags varchar(200),flags varchar(200))", UTraceSQLiteHelperKt.CONFIG_TABLE_NAME);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        Logs.INSTANCE.i("UTrace.Lib.SQLiteHelper", AbstractC0517rj.g(i, i2, "onDowngrade() ", " -> "));
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        Object objA;
        Logs logs = Logs.INSTANCE;
        logs.i("UTrace.Lib.SQLiteHelper", AbstractC0517rj.g(i, i2, "onUpgrade() ", " -> "));
        if (i <= 1 && i2 >= 2) {
            try {
                upgrade2(sQLiteDatabase);
            } catch (Throwable th) {
                objA = b.a(th);
            }
        }
        logs.d("UTrace.Lib.SQLiteHelper", "onUpgrade, success.");
        objA = Unit.a;
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Logs.INSTANCE.w("UTrace.Lib.SQLiteHelper", "onUpgrade exception=" + thA);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UTraceSQLiteHelper(Context context, String name, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        super(context, name, cursorFactory, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
    }
}
