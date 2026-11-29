package w8;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f13531a;

    public c(Context context, String str) {
        SharedPreferences sharedPreferences;
        try {
            sharedPreferences = context.getApplicationContext().getSharedPreferences(str.length() == 0 ? "drs_default_sp" : str, 0);
        } catch (Throwable unused) {
            sharedPreferences = null;
        }
        this.f13531a = sharedPreferences;
    }

    @Override // w8.a
    public final int getInt(String str, int i9) {
        SharedPreferences sharedPreferences = this.f13531a;
        if (sharedPreferences == null) {
            return i9;
        }
        try {
            return sharedPreferences.getInt(str, i9);
        } catch (Throwable unused) {
            return i9;
        }
    }

    @Override // w8.a
    public final void putInt(String str, int i9) {
        SharedPreferences sharedPreferences = this.f13531a;
        if (sharedPreferences == null) {
            return;
        }
        try {
            sharedPreferences.edit().putInt(str, i9).apply();
        } catch (Throwable unused) {
        }
    }
}
