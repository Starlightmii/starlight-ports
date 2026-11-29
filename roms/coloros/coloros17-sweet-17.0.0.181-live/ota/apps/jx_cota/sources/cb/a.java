package cb;

import android.app.OplusNotificationManager;
import android.util.Log;
import com.android.id.impl.IdProviderImpl;
import r8.y;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f2739a;

    static {
        y yVar = new y(3, false);
        yVar.f8691b = null;
        yVar.f8692c = null;
        try {
            yVar.f8691b = new IdProviderImpl();
        } catch (Error | Exception e10) {
            StringBuilder sb = new StringBuilder("1084: ");
            sb.append(e10.getMessage() != null ? e10.getMessage() : e10.getLocalizedMessage());
            Log.e("IDHelper", sb.toString());
            try {
                yVar.f8692c = new OplusNotificationManager();
            } catch (Error | Exception e11) {
                StringBuilder sb2 = new StringBuilder("1085: ");
                sb2.append(e11.getMessage() != null ? e11.getMessage() : e11.getLocalizedMessage());
                Log.e("IDHelper", sb2.toString());
            }
        }
        f2739a = yVar;
    }
}
