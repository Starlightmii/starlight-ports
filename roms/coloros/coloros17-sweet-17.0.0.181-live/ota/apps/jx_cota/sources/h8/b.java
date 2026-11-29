package h8;

import android.content.Context;
import com.heytap.mcssdk.PushService;
import ka.i;
import r8.g0;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f6274a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f6275b = "e6494e8abc8948e6a2079173bd293341";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f6276c = "96a703ec70f24d499d59d2a74f03723f";

    public static final void a(Context context) {
        i.e(context, "context");
        if (PushService.getInstance().isSupportPushByClient(context)) {
            g0.a("PushUtils", "push register");
            PushService.getInstance().register(context, f6275b, f6276c, null, f6274a);
        }
    }
}
