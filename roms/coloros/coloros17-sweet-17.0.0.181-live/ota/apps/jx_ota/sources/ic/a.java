package ic;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.oplus.ota.OTAApplication;
import com.oplus.ota.db.OtaConnectHelper;
import com.oplus.ota.db.SerializableSet;
import java.io.File;
import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.Set;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f9928b;
    public final String c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SharedPreferences f9929e;

    public a(Context context, String str, int i9) {
        this.f9927a = "AbstractSharePref";
        this.f9929e = null;
        this.f9928b = context;
        this.c = str;
        this.d = i9;
        if (OTAApplication.f7928g) {
            return;
        }
        if ("SP_TYPE_PREF".equals(str)) {
            this.f9929e = context.getSharedPreferences("state_info", 0);
        } else if ("SP_TYPE_PREF_PERSISTENT".equals(str)) {
            this.f9929e = context.getSharedPreferences("persistent_info", 0);
        } else if ("SP_TYPE_ENTERPRISE_PREF".equals(str)) {
            this.f9929e = context.getSharedPreferences("enterprise_update_status", 0);
        } else if ("SP_TYPE_PREF_MANAGER".equals(str)) {
            if (i9 == 0) {
                this.f9929e = PreferenceManager.getDefaultSharedPreferences(context);
            } else if (i9 == 1) {
                this.f9929e = context.getSharedPreferences("update_status", 0);
            } else if (i9 == 2) {
                this.f9929e = context.getSharedPreferences("cur_ver", 0);
            } else if (i9 == 3) {
                this.f9929e = context.getSharedPreferences("new_ver", 0);
            } else if (i9 == 4) {
                this.f9929e = context.getSharedPreferences("state_tracker", 0);
            } else if (i9 != 5) {
                this.f9929e = PreferenceManager.getDefaultSharedPreferences(context);
            } else {
                this.f9929e = context.getSharedPreferences("app_feature", 0);
            }
        } else if ("SP_TYPE_RECRUIT ".equals(str)) {
            this.f9929e = context.getSharedPreferences("recruit_info", 0);
        } else {
            l.d("AbstractSharePref", "not support sp type: ".concat(str));
            this.f9929e = PreferenceManager.getDefaultSharedPreferences(context);
        }
        try {
            Field declaredField = this.f9929e.getClass().getDeclaredField("mFile");
            declaredField.setAccessible(true);
            this.f9927a = "AbstractSharePref(" + ((File) declaredField.get(this.f9929e)).getName() + ")";
        } catch (Exception e3) {
            l.d(this.f9927a, e3.getMessage());
            e3.printStackTrace();
        }
    }

    public final boolean a() {
        boolean zCommit;
        if (OTAApplication.f7928g) {
            zCommit = OtaConnectHelper.callRemoveAllToSharedPreference(this.f9928b, this.c, this.d);
        } else {
            zCommit = this.f9929e.edit().clear().commit();
        }
        l.c(this.f9927a, "clear all : " + zCommit);
        return zCommit;
    }

    public final boolean b(String str) {
        return c(str, false);
    }

    public final boolean c(String str, boolean z10) {
        return ((Boolean) l(Boolean.valueOf(z10), str)).booleanValue();
    }

    public final float d(String str) {
        return ((Float) l(Float.valueOf(0.0f), str)).floatValue();
    }

    public final int e(int i9, String str) {
        return ((Integer) l(Integer.valueOf(i9), str)).intValue();
    }

    public final int f(String str) {
        return e(-1, str);
    }

    public final long g(String str, long j2) {
        return ((Long) l(Long.valueOf(j2), str)).longValue();
    }

    public final Object h(Object obj, String str) {
        boolean z10 = OTAApplication.f7928g;
        String str2 = this.f9927a;
        if (z10) {
            obj = OtaConnectHelper.callReadFromSharedPreference(this.f9928b, this.c, this.d, str, obj, true);
        } else {
            boolean z11 = obj instanceof Set;
            SharedPreferences sharedPreferences = this.f9929e;
            if (z11) {
                obj = sharedPreferences.getStringSet(str, (Set) obj);
            } else if (obj instanceof SerializableSet) {
                obj = sharedPreferences.getStringSet(str, ((SerializableSet) obj).getSet());
            } else {
                l.d(str2, "readSP, not support type: " + obj.getClass());
            }
        }
        l.a(1, str2, "read " + str + ":" + obj);
        return obj;
    }

    public final String i(String str) {
        return (String) l("", str);
    }

    public final String j(String str, String str2) {
        return (String) l(str2, str);
    }

    public final Set k(HashSet hashSet) {
        return (Set) h(hashSet, "opexIdSetTemp");
    }

    public final Object l(Object obj, String str) {
        boolean z10 = OTAApplication.f7928g;
        String str2 = this.f9927a;
        if (z10) {
            obj = OtaConnectHelper.callReadFromSharedPreference(this.f9928b, this.c, this.d, str, obj, false);
        } else {
            boolean z11 = obj instanceof Integer;
            SharedPreferences sharedPreferences = this.f9929e;
            if (z11) {
                obj = Integer.valueOf(sharedPreferences.getInt(str, ((Integer) obj).intValue()));
            } else if (obj instanceof Boolean) {
                obj = Boolean.valueOf(sharedPreferences.getBoolean(str, ((Boolean) obj).booleanValue()));
            } else if (obj instanceof String) {
                obj = sharedPreferences.getString(str, (String) obj);
            } else if (obj instanceof Float) {
                obj = Float.valueOf(sharedPreferences.getFloat(str, ((Float) obj).floatValue()));
            } else if (obj instanceof Long) {
                obj = Long.valueOf(sharedPreferences.getLong(str, ((Long) obj).longValue()));
            } else if (obj == null) {
                obj = sharedPreferences.getString(str, null);
            } else {
                l.d(str2, "readSP, not support type: " + obj.getClass());
            }
        }
        l.a(1, str2, "read " + str + ":" + obj);
        return obj;
    }

    public final boolean m(String str) {
        boolean zCommit;
        if (OTAApplication.f7928g) {
            zCommit = OtaConnectHelper.callRemoveKeyToSharedPreference(this.f9928b, this.c, this.d, str);
        } else {
            zCommit = this.f9929e.edit().remove(str).commit();
        }
        l.a(1, this.f9927a, "remove " + str + " ret:" + zCommit);
        return zCommit;
    }

    public final void n(String str, float f3) {
        u(Float.valueOf(f3), str);
    }

    public final void o(String str, String str2) {
        u(str2, str);
    }

    public final void p(String str, boolean z10) {
        u(Boolean.valueOf(z10), str);
    }

    public final void q(Set set) {
        t(set, "opexIdSet");
    }

    public final boolean r(int i9, String str) {
        return u(Integer.valueOf(i9), str);
    }

    public final boolean s(String str, long j2) {
        return u(Long.valueOf(j2), str);
    }

    public final boolean t(Object obj, String str) {
        boolean zCommit;
        boolean z10 = OTAApplication.f7928g;
        String str2 = this.f9927a;
        if (z10) {
            zCommit = OtaConnectHelper.callWriteToSharedPreference(this.f9928b, this.c, this.d, str, obj, true);
        } else {
            boolean z11 = obj instanceof Set;
            SharedPreferences sharedPreferences = this.f9929e;
            if (z11) {
                zCommit = sharedPreferences.edit().putStringSet(str, (Set) obj).commit();
            } else if (obj == null) {
                zCommit = sharedPreferences.edit().putStringSet(str, null).commit();
            } else if (obj instanceof SerializableSet) {
                zCommit = sharedPreferences.edit().putStringSet(str, ((SerializableSet) obj).getSet()).commit();
            } else {
                l.d(str2, "not support type: " + obj.getClass());
                zCommit = false;
            }
        }
        l.a(1, str2, "write " + str + "=" + obj + ", ret=" + zCommit);
        return zCommit;
    }

    public final boolean u(Object obj, String str) {
        boolean zCommit;
        boolean z10 = OTAApplication.f7928g;
        String str2 = this.f9927a;
        if (z10) {
            zCommit = OtaConnectHelper.callWriteToSharedPreference(this.f9928b, this.c, this.d, str, obj, false);
        } else {
            boolean z11 = obj instanceof Integer;
            SharedPreferences sharedPreferences = this.f9929e;
            if (z11) {
                zCommit = sharedPreferences.edit().putInt(str, ((Integer) obj).intValue()).commit();
            } else if (obj instanceof Boolean) {
                zCommit = sharedPreferences.edit().putBoolean(str, ((Boolean) obj).booleanValue()).commit();
            } else if (obj instanceof String) {
                zCommit = sharedPreferences.edit().putString(str, (String) obj).commit();
            } else if (obj instanceof Float) {
                zCommit = sharedPreferences.edit().putFloat(str, ((Float) obj).floatValue()).commit();
            } else if (obj instanceof Long) {
                zCommit = sharedPreferences.edit().putLong(str, ((Long) obj).longValue()).commit();
            } else if (obj == null) {
                zCommit = sharedPreferences.edit().putString(str, null).commit();
            } else {
                l.d(str2, "not support type: " + obj.getClass());
                zCommit = false;
            }
        }
        l.a(1, str2, "write " + str + "=" + obj + ", ret=" + zCommit);
        return zCommit;
    }
}
