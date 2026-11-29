package com.oplus.systemui.plugins.r8;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.da, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0119da implements Iterator {
    public final ArrayList b = new ArrayList();
    public boolean c = true;
    public long d = 0;

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ArrayList next() {
        Throwable th;
        SQLiteDatabase sQLiteDatabaseB;
        this.b.clear();
        synchronized (fr.h) {
            Cursor cursorQuery = null;
            try {
                try {
                    sQLiteDatabaseB = C0160eo.b();
                    try {
                        sQLiteDatabaseB.beginTransaction();
                        cursorQuery = sQLiteDatabaseB.query("table_exception_cache", null, "_id >=?", new String[]{String.valueOf(this.d)}, null, null, "_id asc", String.valueOf(20));
                        if (cursorQuery != null && cursorQuery.moveToFirst()) {
                            do {
                                this.b.add(C0146ea.a(cursorQuery));
                            } while (cursorQuery.moveToNext());
                        }
                        sQLiteDatabaseB.setTransactionSuccessful();
                        fr.i(cursorQuery);
                    } catch (Exception unused) {
                        fr.i(cursorQuery);
                    } catch (Throwable th2) {
                        th = th2;
                        fr.i(cursorQuery);
                        fr.q(sQLiteDatabaseB);
                        throw th;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            } catch (Exception unused2) {
                sQLiteDatabaseB = null;
            } catch (Throwable th4) {
                th = th4;
                sQLiteDatabaseB = null;
            }
            fr.q(sQLiteDatabaseB);
        }
        int size = this.b.size();
        if (size > 0) {
            this.d = ((C0146ea) this.b.get(size - 1)).a + 1;
        }
        this.c = size >= 20;
        return this.b;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c;
    }

    @Override // java.util.Iterator
    public final void remove() {
        synchronized (fr.h) {
            SQLiteDatabase sQLiteDatabaseB = null;
            try {
                try {
                    sQLiteDatabaseB = C0160eo.b();
                    sQLiteDatabaseB.beginTransaction();
                    ArrayList arrayList = this.b;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        sQLiteDatabaseB.delete("table_exception_cache", "_id =?", new String[]{String.valueOf(((C0146ea) obj).a)});
                    }
                    sQLiteDatabaseB.setTransactionSuccessful();
                } catch (Exception unused) {
                } finally {
                    fr.q(sQLiteDatabaseB);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
