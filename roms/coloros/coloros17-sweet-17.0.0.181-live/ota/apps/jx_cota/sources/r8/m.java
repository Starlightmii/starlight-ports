package r8;

import android.content.Context;
import android.content.DialogInterface;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class m implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f8576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.appcompat.app.m f8577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f8578c;

    public m(q qVar, Context context, androidx.appcompat.app.m mVar) {
        this.f8578c = qVar;
        this.f8576a = context;
        this.f8577b = mVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        q qVar = this.f8578c;
        qVar.f8599a = false;
        a.z1(false);
        q.a(qVar, this.f8576a);
        ArrayList arrayList = qVar.j;
        androidx.appcompat.app.m mVar = this.f8577b;
        arrayList.remove(mVar);
        CopyOnWriteArrayList copyOnWriteArrayList = qVar.f8607k;
        for (int size = copyOnWriteArrayList.size() - 1; size >= 0; size--) {
            if (((p) copyOnWriteArrayList.get(size)).f8589a == mVar) {
                copyOnWriteArrayList.remove(size);
                return;
            }
        }
    }
}
