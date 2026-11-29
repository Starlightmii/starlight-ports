package com.oplus.systemui.plugins.r8;

import android.database.sqlite.SQLiteException;
import android.util.Log;
import com.pantanal.server.content.upkmanage.database.SeedlingDatabase_Impl;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes.dex */
public final class Uc {
    public static final String[] l = {"UPDATE", "DELETE", "INSERT"};
    public final HashMap a;
    public final String[] b;
    public final HashMap c;
    public final SeedlingDatabase_Impl d;
    public volatile InterfaceC0159en g;
    public final C0560t6 h;
    public final AtomicBoolean e = new AtomicBoolean(false);
    public volatile boolean f = false;
    public final C0379mk i = new C0379mk();
    public final Object j = new Object();
    public final M2 k = new M2(6, this);

    public Uc(SeedlingDatabase_Impl seedlingDatabase_Impl, HashMap map, HashMap map2, String... strArr) {
        this.d = seedlingDatabase_Impl;
        int length = strArr.length;
        C0560t6 c0560t6 = new C0560t6();
        long[] jArr = new long[length];
        c0560t6.c = jArr;
        boolean[] zArr = new boolean[length];
        c0560t6.d = zArr;
        c0560t6.e = new int[length];
        Arrays.fill(jArr, 0L);
        Arrays.fill(zArr, false);
        this.h = c0560t6;
        this.a = new HashMap();
        this.c = map2;
        Collections.newSetFromMap(new IdentityHashMap());
        int length2 = strArr.length;
        this.b = new String[length2];
        for (int i = 0; i < length2; i++) {
            String str = strArr[i];
            Locale locale = Locale.US;
            String lowerCase = str.toLowerCase(locale);
            this.a.put(lowerCase, Integer.valueOf(i));
            String str2 = (String) map.get(strArr[i]);
            if (str2 != null) {
                this.b[i] = str2.toLowerCase(locale);
            } else {
                this.b[i] = lowerCase;
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            String str3 = (String) entry.getValue();
            Locale locale2 = Locale.US;
            String lowerCase2 = str3.toLowerCase(locale2);
            if (this.a.containsKey(lowerCase2)) {
                String lowerCase3 = ((String) entry.getKey()).toLowerCase(locale2);
                HashMap map3 = this.a;
                map3.put(lowerCase3, (Integer) map3.get(lowerCase2));
            }
        }
    }

    public final boolean a() {
        if (!this.d.isOpen()) {
            return false;
        }
        if (!this.f) {
            this.d.getOpenHelper().x();
        }
        if (this.f) {
            return true;
        }
        Log.e("ROOM", "database is not initialized even though it is open");
        return false;
    }

    public final void b(C0228h8 c0228h8) {
        Tc tc;
        boolean z;
        synchronized (this.i) {
            tc = (Tc) this.i.b(c0228h8);
        }
        if (tc != null) {
            C0560t6 c0560t6 = this.h;
            int[] iArr = tc.a;
            synchronized (c0560t6) {
                try {
                    z = false;
                    for (int i : iArr) {
                        long[] jArr = (long[]) c0560t6.c;
                        long j = jArr[i];
                        jArr[i] = j - 1;
                        if (j == 1) {
                            z = true;
                            c0560t6.b = true;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z) {
                SeedlingDatabase_Impl seedlingDatabase_Impl = this.d;
                if (seedlingDatabase_Impl.isOpen()) {
                    d(seedlingDatabase_Impl.getOpenHelper().x());
                }
            }
        }
    }

    public final void c(InterfaceC0048an interfaceC0048an, int i) {
        interfaceC0048an.g("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i + ", 0)");
        String str = this.b[i];
        StringBuilder sb = new StringBuilder();
        String[] strArr = l;
        for (int i2 = 0; i2 < 3; i2++) {
            String str2 = strArr[i2];
            sb.setLength(0);
            sb.append("CREATE TEMP TRIGGER IF NOT EXISTS ");
            sb.append("`");
            sb.append("room_table_modification_trigger_");
            com.heytap.log.a.z(sb, str, "_", str2, "`");
            com.heytap.log.a.z(sb, " AFTER ", str2, " ON `", str);
            com.heytap.log.a.z(sb, "` BEGIN UPDATE ", "room_table_modification_log", " SET ", "invalidated");
            com.heytap.log.a.z(sb, " = 1", " WHERE ", "table_id", " = ");
            sb.append(i);
            sb.append(" AND ");
            sb.append("invalidated");
            sb.append(" = 0");
            sb.append("; END");
            interfaceC0048an.g(sb.toString());
        }
    }

    public final void d(InterfaceC0048an interfaceC0048an) {
        if (interfaceC0048an.o()) {
            return;
        }
        try {
            Lock closeLock = this.d.getCloseLock();
            closeLock.lock();
            try {
                synchronized (this.j) {
                    try {
                        int[] iArrA = this.h.a();
                        if (iArrA != null) {
                            int length = iArrA.length;
                            if (interfaceC0048an.r()) {
                                interfaceC0048an.u();
                            } else {
                                interfaceC0048an.d();
                            }
                            for (int i = 0; i < length; i++) {
                                try {
                                    int i2 = iArrA[i];
                                    if (i2 == 1) {
                                        c(interfaceC0048an, i);
                                    } else if (i2 == 2) {
                                        String str = this.b[i];
                                        StringBuilder sb = new StringBuilder();
                                        String[] strArr = l;
                                        for (int i3 = 0; i3 < 3; i3++) {
                                            String str2 = strArr[i3];
                                            sb.setLength(0);
                                            sb.append("DROP TRIGGER IF EXISTS ");
                                            sb.append("`");
                                            sb.append("room_table_modification_trigger_");
                                            sb.append(str);
                                            sb.append("_");
                                            sb.append(str2);
                                            sb.append("`");
                                            interfaceC0048an.g(sb.toString());
                                        }
                                    }
                                } catch (Throwable th) {
                                    interfaceC0048an.c();
                                    throw th;
                                }
                            }
                            interfaceC0048an.t();
                            interfaceC0048an.c();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                closeLock.unlock();
            } catch (Throwable th3) {
                closeLock.unlock();
                throw th3;
            }
        } catch (SQLiteException | IllegalStateException e) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e);
        }
    }
}
