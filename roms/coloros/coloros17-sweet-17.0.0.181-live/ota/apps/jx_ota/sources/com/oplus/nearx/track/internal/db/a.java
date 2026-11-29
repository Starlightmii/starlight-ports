package com.oplus.nearx.track.internal.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f7921a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7922b = true;
    public long c = 0;

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ArrayList next() {
        SQLiteDatabase sQLiteDatabaseJ;
        this.f7921a.clear();
        synchronized (b.f7923a) {
            Cursor cursorQuery = null;
            try {
                try {
                    sQLiteDatabaseJ = c.j();
                    try {
                        sQLiteDatabaseJ.beginTransaction();
                        cursorQuery = sQLiteDatabaseJ.query("table_exception_cache", null, "_id >=?", new String[]{String.valueOf(this.c)}, null, null, "_id asc", String.valueOf(20));
                        if (cursorQuery != null && cursorQuery.moveToFirst()) {
                            do {
                                this.f7921a.add(ExceptionEntity.convertCursor(cursorQuery));
                            } while (cursorQuery.moveToNext());
                        }
                        sQLiteDatabaseJ.setTransactionSuccessful();
                        b.a(cursorQuery);
                    } catch (Exception unused) {
                        b.a(cursorQuery);
                    } catch (Throwable th) {
                        th = th;
                        b.a(cursorQuery);
                        b.c(sQLiteDatabaseJ);
                        throw th;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            } catch (Exception unused2) {
                sQLiteDatabaseJ = null;
            } catch (Throwable th3) {
                th = th3;
                sQLiteDatabaseJ = null;
            }
            b.c(sQLiteDatabaseJ);
        }
        int size = this.f7921a.size();
        if (size > 0) {
            this.c = ((ExceptionEntity) this.f7921a.get(size - 1))._id + 1;
        }
        this.f7922b = size >= 20;
        return this.f7921a;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f7922b;
    }

    @Override // java.util.Iterator
    public final void remove() {
        synchronized (b.f7923a) {
            SQLiteDatabase sQLiteDatabaseJ = null;
            try {
                try {
                    sQLiteDatabaseJ = c.j();
                    sQLiteDatabaseJ.beginTransaction();
                    Iterator it = this.f7921a.iterator();
                    while (it.hasNext()) {
                        sQLiteDatabaseJ.delete("table_exception_cache", "_id =?", new String[]{String.valueOf(((ExceptionEntity) it.next())._id)});
                    }
                    sQLiteDatabaseJ.setTransactionSuccessful();
                } catch (Exception unused) {
                } finally {
                    b.c(sQLiteDatabaseJ);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
