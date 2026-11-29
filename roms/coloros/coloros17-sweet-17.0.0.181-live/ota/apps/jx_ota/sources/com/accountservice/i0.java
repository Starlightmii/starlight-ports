package com.accountservice;

import android.content.Context;
import android.content.SharedPreferences;
import com.platform.usercenter.common.util.AcLogUtil;

/* JADX INFO: loaded from: classes.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f2997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2998b;
    public final String c;

    public i0(SharedPreferences sp, boolean z10, String fileName) {
        kotlin.jvm.internal.j.g(sp, "sp");
        kotlin.jvm.internal.j.g(fileName, "fileName");
        this.f2997a = sp;
        this.f2998b = z10;
        this.c = fileName;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> T a(String key, T t4) {
        kotlin.jvm.internal.j.g(key, "key");
        try {
            if (t4 instanceof String) {
                return (T) this.f2997a.getString(key, (String) t4);
            }
            if (t4 instanceof Integer) {
                return (T) Integer.valueOf(this.f2997a.getInt(key, ((Number) t4).intValue()));
            }
            if (t4 instanceof Boolean) {
                return (T) Boolean.valueOf(this.f2997a.getBoolean(key, ((Boolean) t4).booleanValue()));
            }
            if (t4 instanceof Float) {
                return (T) Float.valueOf(this.f2997a.getFloat(key, ((Number) t4).floatValue()));
            }
            return t4 instanceof Long ? (T) Long.valueOf(this.f2997a.getLong(key, ((Number) t4).longValue())) : t4;
        } catch (Throwable th) {
            AcLogUtil.e("AcSpUtils", "get error: " + th);
            return t4;
        }
    }

    public final boolean b(String str, Object value) {
        kotlin.jvm.internal.j.g(value, "value");
        try {
            SharedPreferences.Editor editorEdit = this.f2997a.edit();
            if (value instanceof String) {
                editorEdit.putString(str, (String) value);
            } else if (value instanceof Integer) {
                editorEdit.putInt(str, ((Number) value).intValue());
            } else if (value instanceof Boolean) {
                editorEdit.putBoolean(str, ((Boolean) value).booleanValue());
            } else if (value instanceof Float) {
                editorEdit.putFloat(str, ((Number) value).floatValue());
            } else if (value instanceof Long) {
                editorEdit.putLong(str, ((Number) value).longValue());
            } else {
                editorEdit.putString(str, value.toString());
            }
            return editorEdit.commit();
        } catch (Throwable th) {
            AcLogUtil.e("AcSpUtils", "put error: " + th);
            return false;
        }
    }

    public final boolean a(String str) {
        try {
            SharedPreferences.Editor editorEdit = this.f2997a.edit();
            editorEdit.remove(str);
            return editorEdit.commit();
        } catch (Throwable th) {
            AcLogUtil.e("AcSpUtils", "remove error: " + th);
            return false;
        }
    }

    public final boolean a(Context context) {
        try {
            SharedPreferences.Editor editorEdit = this.f2997a.edit();
            editorEdit.clear();
            return editorEdit.commit();
        } catch (Throwable th) {
            AcLogUtil.e("AcSpUtils", "clear error: " + th);
            if (!this.f2998b || context == null) {
                return false;
            }
            return context.getSharedPreferences(this.c, 0).edit().clear().commit();
        }
    }
}
