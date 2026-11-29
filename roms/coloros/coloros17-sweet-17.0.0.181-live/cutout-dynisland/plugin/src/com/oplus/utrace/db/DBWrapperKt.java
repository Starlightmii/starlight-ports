package com.oplus.utrace.db;

import android.database.sqlite.SQLiteDatabase;
import com.oplus.utrace.utils.Logs;
import java.io.File;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class DBWrapperKt {
    private static final String TAG = "UTrace.Lib.DBWrapper";

    public static final String getName(SQLiteDatabase sQLiteDatabase) {
        Object objA;
        Intrinsics.checkNotNullParameter(sQLiteDatabase, "<this>");
        try {
            objA = new File(sQLiteDatabase.getPath()).getName();
        } catch (Throwable th) {
            objA = b.a(th);
        }
        if (objA instanceof Result.Failure) {
            objA = "";
        }
        return (String) objA;
    }

    public static final void withTransaction(SQLiteDatabase sQLiteDatabase, Function1<? super SQLiteDatabase, Unit> block) {
        Object objA;
        Intrinsics.checkNotNullParameter(sQLiteDatabase, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        sQLiteDatabase.beginTransaction();
        try {
            block.invoke(sQLiteDatabase);
            sQLiteDatabase.setTransactionSuccessful();
            objA = Unit.a;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Logs.INSTANCE.w(TAG, "withTransaction() exception=" + thA, thA);
        }
        sQLiteDatabase.endTransaction();
    }
}
