package y8;

import com.oplus.epona.Call$Callback;
import com.oplus.epona.Request;
import com.oplus.epona.Response;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f10814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Request f10816c;
    public final Call$Callback d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f10817e;

    public e(ArrayList arrayList, int i7, Request request, Call$Callback call$Callback, boolean z10) {
        this.f10814a = arrayList;
        this.f10815b = i7;
        this.f10816c = request;
        this.d = call$Callback;
        this.f10817e = z10;
    }

    public final void a() {
        ArrayList arrayList = this.f10814a;
        int size = arrayList.size();
        Call$Callback call$Callback = this.d;
        int i7 = this.f10815b;
        if (i7 < size) {
            ((x8.a) arrayList.get(i7)).a(new e(arrayList, i7 + 1, this.f10816c, call$Callback, this.f10817e));
            return;
        }
        StringBuilder sb = new StringBuilder();
        Request request = this.f10816c;
        sb.append(request.getComponentName());
        sb.append("#");
        sb.append(request.getActionName());
        sb.append(" cannot be proceeded");
        call$Callback.onReceive(new Response(sb.toString()));
    }
}
