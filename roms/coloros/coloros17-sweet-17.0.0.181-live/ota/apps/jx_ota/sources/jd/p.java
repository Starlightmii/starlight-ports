package jd;

import android.view.View;
import com.oplus.otaui.activity.EntryActivity;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ EntryActivity f10485b;

    public /* synthetic */ p(EntryActivity entryActivity, int i9) {
        this.f10484a = i9;
        this.f10485b = entryActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        EntryActivity entryActivity = this.f10485b;
        switch (this.f10484a) {
            case 0:
                AtomicBoolean atomicBoolean = EntryActivity.r0;
                entryActivity.I0();
                break;
            default:
                AtomicBoolean atomicBoolean2 = EntryActivity.r0;
                entryActivity.I0();
                break;
        }
    }
}
