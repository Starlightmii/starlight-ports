package com.oplus.drs.core.db.service;

import android.database.Cursor;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f7419b;

    public /* synthetic */ f(i iVar, int i9) {
        this.f7418a = i9;
        this.f7419b = iVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f7418a) {
            case 0:
                return this.f7419b.f7424a.e();
            default:
                String string = null;
                Cursor cursorRawQuery = ((com.oplus.nearx.track.internal.db.c) this.f7419b.c.f13533a).getReadableDatabase().rawQuery("SELECT headerJson FROM header_index ORDER BY _id DESC LIMIT 1", null);
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        string = cursorRawQuery.getString(0);
                        break;
                    }
                    return string;
                } finally {
                    cursorRawQuery.close();
                }
        }
    }
}
