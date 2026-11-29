package androidx.preference;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f1969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f1970b = 0;
    public SharedPreferences c = null;
    public SharedPreferences.Editor d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1971e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f1972f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PreferenceScreen f1973g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f1974h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f1975i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f1976j;

    public z(Context context) {
        this.f1969a = context;
        this.f1972f = context.getPackageName() + "_preferences";
    }

    public final SharedPreferences.Editor a() {
        if (!this.f1971e) {
            return b().edit();
        }
        if (this.d == null) {
            this.d = b().edit();
        }
        return this.d;
    }

    public final SharedPreferences b() {
        if (this.c == null) {
            this.c = this.f1969a.getSharedPreferences(this.f1972f, 0);
        }
        return this.c;
    }
}
