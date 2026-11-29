package b9;

import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import androidx.appcompat.widget.f3;
import com.oplus.otaui.activity.AppointmentActivity;
import com.oplus.otaui.activity.BaseActivity;
import n8.h;
import n8.l;

/* JADX INFO: loaded from: classes.dex */
public final class d extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2622b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(Object obj, Handler handler, int i9) {
        super(handler);
        this.f2621a = i9;
        this.f2622b = obj;
    }

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        switch (this.f2621a) {
            case 1:
                return true;
            default:
                return super.deliverSelfNotifications();
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z10, Uri uri) {
        switch (this.f2621a) {
            case 3:
                onChange(z10);
                AppointmentActivity appointmentActivity = (AppointmentActivity) this.f2622b;
                int i9 = Settings.Global.getInt(appointmentActivity.getContentResolver(), "oplus.ota.hasCheckUpdate", 0);
                if (i9 > 0) {
                    appointmentActivity.w0(i9);
                }
                break;
            case 4:
                onChange(z10);
                if (uri.compareTo(Settings.Global.getUriFor("oplus_system_folding_mode")) == 0) {
                    BaseActivity baseActivity = (BaseActivity) this.f2622b;
                    baseActivity.F = true;
                    boolean zL = h.L(baseActivity.D);
                    if (!baseActivity.isInMultiWindowMode()) {
                        boolean zJ = h.J();
                        int i10 = Settings.Global.getInt(baseActivity.getContentResolver(), "oplus_system_folding_mode", -1);
                        l.c("BaseActivity", "onFoldChanged, isFlip:" + zJ + ", folderState:" + i10 + ", isFolded:" + zL + ", className:" + baseActivity.D.getClass().getName());
                        if (zJ) {
                            l.c("BaseActivity", "flip device, do not answer onFoldChanged");
                        } else if (i10 == -1) {
                            l.c("BaseActivity", "device is not foldable, do not answer onFoldChanged");
                        } else if (zL) {
                            l.c("BaseActivity", "SCREEN_ORIENTATION_LANDSCAPE");
                            baseActivity.setRequestedOrientation(0);
                        } else if (!baseActivity.o0()) {
                            l.c("BaseActivity", "SCREEN_ORIENTATION_PORTRAIT");
                            baseActivity.setRequestedOrientation(1);
                        } else {
                            l.c("BaseActivity", "SCREEN_ORIENTATION_LANDSCAPE");
                            baseActivity.setRequestedOrientation(0);
                        }
                    } else {
                        baseActivity.n0();
                    }
                }
                break;
            default:
                super.onChange(z10, uri);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f3 f3Var) {
        super(new Handler());
        this.f2621a = 1;
        this.f2622b = f3Var;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z10) {
        Cursor cursor;
        switch (this.f2621a) {
            case 0:
                super.onChange(z10);
                v8.d.j("ConfigService", "Settings.System changed, re-reading debug link...");
                ((e) this.f2622b).m();
                break;
            case 1:
                f3 f3Var = (f3) this.f2622b;
                if (f3Var.f2693b && (cursor = f3Var.c) != null && !cursor.isClosed()) {
                    f3Var.f2692a = f3Var.c.requery();
                    break;
                }
                break;
            case 2:
                ((com.oplus.drs.core.upload.gate.a) this.f2622b).f();
                break;
            default:
                super.onChange(z10);
                break;
        }
    }
}
