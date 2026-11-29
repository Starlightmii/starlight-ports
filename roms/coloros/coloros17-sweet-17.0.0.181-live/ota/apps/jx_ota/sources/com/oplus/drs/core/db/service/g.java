package com.oplus.drs.core.db.service;

import android.database.Cursor;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f7420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f7421b;

    public g(i iVar, long j2) {
        this.f7421b = iVar;
        this.f7420a = j2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        w9.a aVar = this.f7421b.c;
        long j2 = this.f7420a;
        String string = null;
        if (j2 <= 0) {
            aVar.getClass();
        } else {
            Cursor cursorRawQuery = ((com.oplus.nearx.track.internal.db.c) aVar.f13533a).getReadableDatabase().rawQuery("SELECT headerJson FROM header_index WHERE _id=? LIMIT 1", new String[]{String.valueOf(j2)});
            try {
                string = cursorRawQuery.moveToFirst() ? cursorRawQuery.getString(0) : null;
            } finally {
                cursorRawQuery.close();
            }
        }
        return string;
    }
}
