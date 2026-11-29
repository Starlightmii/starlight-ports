package h8;

import androidx.appcompat.app.i;
import androidx.appcompat.app.t;
import java.lang.ref.WeakReference;
import r8.g0;

/* JADX INFO: loaded from: classes.dex */
public final class a implements d7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f6272a = new i(new WeakReference(this));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6273b;

    public final void a(int i7, String str, String str2, String str3) {
        g0.a("PushCallBack", "onError: errorCode=" + i7 + ", msg=" + str + ", package=" + str2 + ",miniPackage=" + str3);
    }

    public final void b(int i7, String str, String str2, String str3) {
        g0.a("PushCallBack", "onRegister: responseCode=" + i7 + ", registerId=" + str + ",packageName=" + str2 + ", miniPackageName=" + str3);
        if (i7 == 0 && str != null) {
            s8.a.f9099a.execute(new t(11, str, "1"));
        } else {
            if (i7 != 42 || this.f6273b >= 5) {
                return;
            }
            this.f6272a.sendEmptyMessageDelayed(0, com.heytap.mcssdk.constant.a.f5015r);
        }
    }

    public final void c(String str, int i7, String str2) {
        g0.a("PushCallBack", "onUnRegister: responseCode=" + i7 + ", packageName=" + str + ", miniPackageName=" + str2);
        s8.a.f9099a.execute(new t(11, "", "2"));
    }
}
