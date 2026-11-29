package w8;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class b implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f13529b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f13530a;

    public b(Context context, String str) {
        this.f13530a = new c(context, str);
    }

    public static b a(Context context, String str) {
        if (str == null) {
            str = "";
        }
        ConcurrentHashMap concurrentHashMap = f13529b;
        b bVar = (b) concurrentHashMap.get(str);
        if (bVar != null) {
            return bVar;
        }
        synchronized (concurrentHashMap) {
            try {
                b bVar2 = (b) concurrentHashMap.get(str);
                if (bVar2 != null) {
                    return bVar2;
                }
                b bVar3 = new b(context, str);
                concurrentHashMap.put(str, bVar3);
                return bVar3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final long b(String str, long j2) {
        SharedPreferences sharedPreferences = this.f13530a.f13531a;
        if (sharedPreferences == null) {
            return j2;
        }
        try {
            return sharedPreferences.getLong(str, j2);
        } catch (Throwable unused) {
            return j2;
        }
    }

    public final String c(String str, String str2) {
        SharedPreferences sharedPreferences = this.f13530a.f13531a;
        if (sharedPreferences == null) {
            return str2;
        }
        try {
            return sharedPreferences.getString(str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    public final String[] d() {
        SharedPreferences sharedPreferences = this.f13530a.f13531a;
        if (sharedPreferences == null) {
            return new String[0];
        }
        try {
            return (String[]) sharedPreferences.getAll().keySet().toArray(new String[0]);
        } catch (Throwable unused) {
            return new String[0];
        }
    }

    public final void e(String str, long j2) {
        SharedPreferences sharedPreferences = this.f13530a.f13531a;
        if (sharedPreferences == null) {
            return;
        }
        try {
            sharedPreferences.edit().putLong(str, j2).apply();
        } catch (Throwable unused) {
        }
    }

    public final void f(String str, String str2) {
        SharedPreferences sharedPreferences = this.f13530a.f13531a;
        if (sharedPreferences == null) {
            return;
        }
        try {
            sharedPreferences.edit().putString(str, str2).apply();
        } catch (Throwable unused) {
        }
    }

    public final void g(String str) {
        SharedPreferences sharedPreferences = this.f13530a.f13531a;
        if (sharedPreferences == null) {
            return;
        }
        try {
            sharedPreferences.edit().remove(str).apply();
        } catch (Throwable unused) {
        }
    }

    @Override // w8.a
    public final int getInt(String str, int i9) {
        return this.f13530a.getInt(str, i9);
    }

    @Override // w8.a
    public final void putInt(String str, int i9) {
        this.f13530a.putInt(str, i9);
    }
}
