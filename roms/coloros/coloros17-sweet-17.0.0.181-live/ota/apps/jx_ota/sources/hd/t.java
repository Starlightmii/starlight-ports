package hd;

import android.content.Context;
import android.content.pm.UserInfo;
import android.os.UserManager;

/* JADX INFO: loaded from: classes2.dex */
public final class t {
    public static volatile t c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public UserManager f9694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f9695b;

    public static t a(Context context) {
        if (c == null) {
            synchronized (t.class) {
                try {
                    if (c == null) {
                        t tVar = new t();
                        tVar.f9695b = context;
                        tVar.f9694a = (UserManager) context.getSystemService("user");
                        c = tVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }

    public final boolean b() {
        UserManager userManager = this.f9694a;
        int userHandle = userManager.getUserHandle();
        n8.l.c("OtaUserUtil", "isManagedProfile userHandle: " + userHandle);
        UserInfo userInfo = userManager.getUserInfo(userHandle);
        return userInfo != null && userInfo.isManagedProfile();
    }

    public final boolean c() {
        Context context;
        UserManager userManager;
        return b() || ((context = this.f9695b) != null && ((userManager = (UserManager) context.getSystemService("user")) == null || !userManager.isSystemUser()));
    }
}
