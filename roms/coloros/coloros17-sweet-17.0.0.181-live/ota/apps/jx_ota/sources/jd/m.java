package jd;

import android.database.ContentObserver;
import android.os.Handler;
import android.provider.Settings;
import com.oplus.otaui.activity.AppointmentActivity;
import com.oplus.otaui.activity.BaseActivity;
import com.oplus.otaui.activity.EntryActivity;
import com.oplus.otaui.activity.OpexUpdateActivity;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BaseActivity f10479b;
    public final /* synthetic */ BaseActivity c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(BaseActivity baseActivity, Handler handler, int i9) {
        super(handler);
        this.f10478a = i9;
        this.c = baseActivity;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z10) {
        BaseActivity baseActivity = this.c;
        float f3 = -1.0f;
        switch (this.f10478a) {
            case 0:
                try {
                    f3 = Settings.System.getFloat(((AppointmentActivity) this.f10479b).getContentResolver(), "DarkMode_BackgroundMaxL_System");
                } catch (Settings.SettingNotFoundException e3) {
                    n8.l.c("AppointmentActivity", "settings not found : " + e3.getMessage());
                }
                n8.l.c("AppointmentActivity", "darkModeValue : " + f3);
                ((AppointmentActivity) baseActivity).W = true;
                super.onChange(z10);
                break;
            case 1:
                try {
                    f3 = Settings.System.getFloat(((EntryActivity) this.f10479b).getContentResolver(), "DarkMode_BackgroundMaxL_System");
                } catch (Settings.SettingNotFoundException e10) {
                    n8.l.c("EntryActivity", "settings not found : " + e10.getMessage());
                }
                n8.l.c("EntryActivity", "darkModeValue : " + f3);
                AtomicBoolean atomicBoolean = EntryActivity.r0;
                ((EntryActivity) baseActivity).c1();
                EntryActivity.f8212u0 = true;
                super.onChange(z10);
                break;
            default:
                try {
                    f3 = Settings.System.getFloat(((OpexUpdateActivity) this.f10479b).getContentResolver(), "DarkMode_BackgroundMaxL_System");
                } catch (Settings.SettingNotFoundException e11) {
                    n8.l.c("OpexUpdateActivity", "settings not found : " + e11.getMessage());
                }
                n8.l.c("OpexUpdateActivity", "darkModeValue : " + f3);
                int i9 = OpexUpdateActivity.V;
                ((OpexUpdateActivity) baseActivity).getClass();
                super.onChange(z10);
                break;
        }
    }
}
