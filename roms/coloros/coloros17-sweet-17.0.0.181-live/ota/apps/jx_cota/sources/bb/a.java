package bb;

import a8.k;
import android.content.Context;
import android.os.Handler;
import androidx.appcompat.app.g0;
import f0.d;
import f0.e;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2650a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f2652c;
    public Object d;

    public /* synthetic */ a() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objCall;
        switch (this.f2650a) {
            case 0:
                ((g0) this.d).i((Context) this.f2651b, (ArrayList) this.f2652c, true);
                break;
            default:
                try {
                    objCall = ((d) this.f2651b).call();
                } catch (Exception unused) {
                    objCall = null;
                }
                ((Handler) this.d).post(new k((e) this.f2652c, objCall, 12, false));
                break;
        }
    }

    public a(g0 g0Var, Context context, ArrayList arrayList) {
        this.d = g0Var;
        this.f2651b = context;
        this.f2652c = arrayList;
    }
}
