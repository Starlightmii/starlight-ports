package ke;

import android.content.Context;
import com.platform.account.net.app.AppConfig;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.w;
import okhttp3.x;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Context f10835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static AppConfig f10836b;
    public static final ConcurrentHashMap c = new ConcurrentHashMap();

    public static le.b a(String str) {
        if (str == null) {
            return null;
        }
        try {
            x xVarH = x.h(str);
            if (xVarH != null) {
                w wVar = new w();
                wVar.d(xVarH.d);
                wVar.g(xVarH.f12252a);
                str = wVar.a().f12258i;
            }
        } catch (Exception e3) {
            ne.a.e("AppContext", "exception = " + e3.getMessage());
        }
        return (le.b) c.get(str);
    }
}
