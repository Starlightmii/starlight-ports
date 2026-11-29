package jd;

import android.view.MenuItem;
import com.oplus.ota.R;
import com.oplus.otaui.activity.EntryActivity;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10489b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ r(Object obj, int i9, boolean z10) {
        this.f10488a = i9;
        this.f10489b = obj;
        this.c = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10 = this.c;
        Object obj = this.f10489b;
        switch (this.f10488a) {
            case 0:
                AtomicBoolean atomicBoolean = EntryActivity.r0;
                EntryActivity entryActivity = (EntryActivity) obj;
                String string = entryActivity.getString(z10 ? R.string.open_platform_update_info : R.string.app_name);
                if (!string.contentEquals(entryActivity.O.getTitle())) {
                    entryActivity.O.setTitle(string);
                    entryActivity.c1();
                }
                break;
            case 1:
                MenuItem menuItem = ((EntryActivity) obj).H;
                if (menuItem != null) {
                    menuItem.setEnabled(z10);
                }
                break;
            default:
                ((p000if.e) obj).f9964a.enableStatusBarPadding(z10);
                break;
        }
    }
}
