package com.oplus.systemui.plugins.r8;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.util.Log;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.fa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class CallableC0174fa implements Callable {
    public final /* synthetic */ HashSet a;
    public final /* synthetic */ Throwable b;
    public final /* synthetic */ C0202ga c;

    public CallableC0174fa(C0202ga c0202ga, HashSet hashSet, Thread thread, Throwable th) {
        this.c = c0202ga;
        this.a = hashSet;
        this.b = th;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0164  */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        C0202ga c0202ga;
        int i;
        SQLiteDatabase sQLiteDatabaseB;
        String string;
        int i2 = 5;
        ArrayList arrayList = new ArrayList();
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            arrayList.add(((C0077bo) it.next()).b);
        }
        Throwable th = this.b;
        HashMap map = new HashMap();
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            Cursor cursor = null;
            if (i3 >= size) {
                ArrayList arrayList2 = new ArrayList(map.values());
                if (!arrayList2.isEmpty()) {
                    synchronized (fr.h) {
                        try {
                            try {
                                sQLiteDatabaseB = C0160eo.b();
                                try {
                                    sQLiteDatabaseB.beginTransaction();
                                    ContentValues contentValues = new ContentValues();
                                    int size2 = arrayList2.size();
                                    Cursor cursorQuery = null;
                                    int i4 = 0;
                                    while (i4 < size2) {
                                        try {
                                            int i5 = i4 + 1;
                                            C0146ea c0146ea = (C0146ea) arrayList2.get(i4);
                                            String[] strArr = {String.valueOf(c0146ea.moduleId), c0146ea.md5};
                                            cursorQuery = sQLiteDatabaseB.query("table_exception_cache", null, "module_id =? AND md5 =? ", strArr, null, null, null);
                                            if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                                                fr.l(contentValues, c0146ea, null);
                                                sQLiteDatabaseB.insert("table_exception_cache", null, contentValues);
                                            } else {
                                                fr.l(contentValues, c0146ea, C0146ea.a(cursorQuery));
                                                sQLiteDatabaseB.update("table_exception_cache", contentValues, "module_id =? AND md5 =? ", strArr);
                                            }
                                            fr.i(cursorQuery);
                                            i4 = i5;
                                        } catch (Exception unused) {
                                            cursor = cursorQuery;
                                            fr.i(cursor);
                                            fr.q(sQLiteDatabaseB);
                                            c0202ga = this.c;
                                            i = c0202ga.f + 1;
                                            c0202ga.f = i;
                                            if (i >= 5) {
                                                c0202ga.f = 0;
                                                c0202ga.e.postDelayed(new M2(i2, c0202ga), 0L);
                                            }
                                            return Boolean.TRUE;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            cursor = cursorQuery;
                                            fr.i(cursor);
                                            fr.q(sQLiteDatabaseB);
                                            throw th;
                                        }
                                    }
                                    sQLiteDatabaseB.setTransactionSuccessful();
                                    fr.i(cursorQuery);
                                } catch (Exception unused2) {
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            } catch (Throwable th4) {
                                throw th4;
                            }
                        } catch (Exception unused3) {
                            sQLiteDatabaseB = null;
                        } catch (Throwable th5) {
                            th = th5;
                            sQLiteDatabaseB = null;
                        }
                        fr.q(sQLiteDatabaseB);
                    }
                }
                c0202ga = this.c;
                i = c0202ga.f + 1;
                c0202ga.f = i;
                if (i >= 5) {
                    c0202ga.f = 0;
                    c0202ga.e.postDelayed(new M2(i2, c0202ga), 0L);
                }
                return Boolean.TRUE;
            }
            Object obj = arrayList.get(i3);
            i3++;
            C0258ia c0258ia = (C0258ia) obj;
            c0258ia.getClass();
            c0258ia.b = Log.getStackTraceString(th);
            String stackTraceString = Log.getStackTraceString(th);
            if (TextUtils.isEmpty(stackTraceString) ? false : stackTraceString.contains("com.oplus.log")) {
                C0146ea c0146ea2 = new C0146ea();
                c0146ea2.moduleId = c0258ia.a;
                try {
                    throw null;
                } catch (Exception unused4) {
                    c0146ea2.moduleVersion = "1.1.4.0";
                    String str = c0258ia.b;
                    c0146ea2.exception = str;
                    char[] cArr = Lf.a;
                    if (TextUtils.isEmpty(str)) {
                        string = "";
                    } else {
                        byte[] bytes = str.getBytes();
                        MessageDigest messageDigest = Lf.b;
                        messageDigest.update(bytes);
                        byte[] bArrDigest = messageDigest.digest();
                        StringBuffer stringBuffer = new StringBuffer(bArrDigest.length * 2);
                        for (byte b : bArrDigest) {
                            char[] cArr2 = Lf.a;
                            char c = cArr2[(b & 240) >> 4];
                            char c2 = cArr2[b & 15];
                            stringBuffer.append(c);
                            stringBuffer.append(c2);
                        }
                        string = stringBuffer.toString();
                    }
                    c0146ea2.md5 = string;
                    c0146ea2.eventTime = System.currentTimeMillis();
                    long j = c0146ea2.moduleId;
                    if (!map.containsKey(Long.valueOf(j))) {
                        map.put(Long.valueOf(j), c0146ea2);
                    }
                }
            }
        }
    }
}
