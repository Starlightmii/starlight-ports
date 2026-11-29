package q8;

import android.content.Context;
import com.oplus.drs.base.ChannelMode;
import v8.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Context f12647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Context f12648b;
    public static ChannelMode c = ChannelMode.STANDALONE;
    public static volatile String d = "";

    public static void a(Context context) {
        if (context == null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        f12647a = applicationContext;
        try {
            if ("com.oplus.framework.network.drs".equals(applicationContext.getPackageName())) {
                c = ChannelMode.DRS;
            } else {
                c = ChannelMode.STANDALONE;
            }
        } catch (Throwable unused) {
            c = ChannelMode.STANDALONE;
        }
        if (c == ChannelMode.DRS) {
            f12648b = j.i(context);
        } else {
            f12648b = context;
        }
    }
}
