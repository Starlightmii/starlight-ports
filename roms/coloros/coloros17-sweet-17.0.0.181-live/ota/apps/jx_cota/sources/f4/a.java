package f4;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import com.coui.appcompat.baseview.base.COUIBaseActivity;
import java.util.ArrayList;
import ka.i;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import u3.f;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5667a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(Handler handler, int i7) {
        super(handler);
        this.f5667a = i7;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z10) {
        switch (this.f5667a) {
            case 0:
                super.onChange(z10);
                Context context = b.d;
                if (context == null) {
                    i.h("appContext");
                    throw null;
                }
                b.f5668a = Settings.Global.getInt(context.getContentResolver(), "oplus_system_folding_mode", -1);
                w4.a.a("FoldSettingsHelper", "FoldSettings.onChange=" + b.f5668a);
                ArrayList arrayList = b.f5670c;
                int size = arrayList.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    int i10 = b.f5668a;
                    COUIBaseActivity cOUIBaseActivity = (COUIBaseActivity) ((e4.a) obj).f5573a.get();
                    if (cOUIBaseActivity != null) {
                        cOUIBaseActivity.setRequestedOrientation(cOUIBaseActivity.v());
                    }
                }
                return;
            default:
                super.onChange(z10);
                return;
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z10, Uri uri) {
        switch (this.f5667a) {
            case 1:
                r9.a.f8699a = r9.a.c();
                break;
            case 2:
                super.onChange(z10, uri);
                Context context = f.f9596k;
                if (context != null) {
                    if (f.f9589b.equals(uri)) {
                        f.i(context, 1);
                    } else if (f.f9590c.equals(uri)) {
                        f.i(context, 2);
                    }
                }
                break;
            case 3:
                super.onChange(z10, uri);
                Context context2 = f.f9596k;
                if (context2 != null) {
                    if (f.f9591e.equals(uri)) {
                        f.h(512);
                    } else if (f.d.equals(uri)) {
                        f.h(CpioConstants.C_IRUSR);
                    }
                    f.i(context2, 1);
                    f.i(context2, 2);
                }
                break;
            default:
                super.onChange(z10, uri);
                break;
        }
    }
}
