package jd;

import com.oplus.otaui.activity.EntryActivity;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z f10500b;

    public /* synthetic */ x(z zVar, int i9) {
        this.f10499a = i9;
        this.f10500b = zVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z zVar = this.f10500b;
        switch (this.f10499a) {
            case 0:
                EntryActivity entryActivity = zVar.f10503a;
                entryActivity.T = false;
                qd.f.d().h();
                entryActivity.C0(entryActivity.M);
                break;
            case 1:
                EntryActivity entryActivity2 = zVar.f10503a;
                entryActivity2.T = false;
                entryActivity2.C0(entryActivity2.M);
                break;
            case 2:
                zVar.getClass();
                AtomicBoolean atomicBoolean = EntryActivity.r0;
                zVar.f10503a.J0();
                break;
            default:
                zVar.getClass();
                AtomicBoolean atomicBoolean2 = EntryActivity.r0;
                zVar.f10503a.X0();
                break;
        }
    }
}
