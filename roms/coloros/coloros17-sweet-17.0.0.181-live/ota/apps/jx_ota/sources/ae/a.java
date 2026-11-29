package ae;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.DialogInterface;
import android.os.Message;
import android.os.Process;
import android.provider.Settings;
import android.widget.Toast;
import androidx.appcompat.app.j;
import androidx.preference.Preference;
import androidx.preference.m;
import com.coui.appcompat.preference.COUIMenuPreference;
import com.heytap.mspsdk.constants.MspSdkCode;
import com.oplus.ota.R;
import com.oplus.otaui.activity.EntryActivity;
import com.oplus.sau.common.R$string;
import hd.q;
import java.io.Serializable;
import kd.o;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements be.a, m, w3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f238b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a(int i9, Object obj, Object obj2) {
        this.f238b = obj;
        this.c = obj2;
        this.f237a = i9;
    }

    @Override // be.a
    public void a(int i9) {
        EntryActivity entryActivity;
        ce.a aVar = (ce.a) this.f238b;
        g gVar = aVar.c;
        q qVar = (q) this.c;
        if (i9 == -2) {
            gVar.d = null;
            qVar.h();
            if (aVar.a()) {
                return;
            }
            Process.killProcess(Process.myPid());
            return;
        }
        if (i9 != -1) {
            return;
        }
        EntryActivity entryActivity2 = aVar.f2937b;
        entryActivity2.getSharedPreferences("sau_aar_update_dialog_record", 0).edit().putInt("sp_last_pop_update_dialog", 0).apply();
        String str = aVar.f2941h;
        if (this.f237a != 0) {
            gVar.d = null;
            Message messageObtainMessage = gVar.f250e.obtainMessage(MspSdkCode.EXCEPTION_CODE_2005_NOT_INSTALL_MSP);
            messageObtainMessage.obj = str;
            messageObtainMessage.arg1 = 0;
            messageObtainMessage.sendToTarget();
            qVar.h();
            if (!str.equals(entryActivity2.getPackageName()) || (entryActivity = aVar.f2937b) == null) {
                return;
            }
            entryActivity.finish();
            Toast.makeText(entryActivity, R$string.sau_dialog_upgrade_installing, 0).show();
            return;
        }
        Message messageObtainMessage2 = gVar.f250e.obtainMessage(MspSdkCode.EXCEPTION_CODE_2002_MISS_MSP_APP_MIN_VERSION);
        messageObtainMessage2.obj = str;
        messageObtainMessage2.arg1 = 2080374784;
        messageObtainMessage2.sendToTarget();
        com.oplus.drs.core.rt.c cVarC = aVar.c(entryActivity2);
        if (!entryActivity2.isFinishing() && !aVar.a() && str.equals(entryActivity2.getPackageName())) {
            cVarC.r();
        }
        if (str.equals(entryActivity2.getPackageName())) {
            aVar.f2939f = true;
        }
        qVar.h();
    }

    @Override // androidx.preference.m
    public boolean d(Preference preference, Serializable serializable) {
        final o oVar = (o) this.f238b;
        oVar.getClass();
        final int iH = ((COUIMenuPreference) this.c).H(serializable.toString());
        final int i9 = this.f237a;
        if (iH != 0) {
            if (iH != 1) {
                if (iH != 2) {
                    if (iH == 3) {
                        if (i9 == 3) {
                            l.c("OtaFeatureSelectActivity", "already choose this type: " + iH + " do nothing!");
                        } else {
                            l.c("OtaFeatureSelectActivity", "we change other to no auto download keys!");
                            qd.f fVarD = qd.f.d();
                            Activity activity = oVar.f10833i0;
                            DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: kd.n
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i10) {
                                    o oVar2 = oVar;
                                    if (i10 == -1) {
                                        ContentResolver contentResolver = oVar2.f10833i0.getContentResolver();
                                        int i11 = iH;
                                        Settings.Global.putInt(contentResolver, "auto_download_network_type", i11);
                                        n8.g.h2(i11, oVar2.f10833i0);
                                        n8.g.d2(i11, oVar2.f10833i0);
                                        ed.a.I(oVar2.f10833i0, "24", "auto_download_switch");
                                        ed.a.l(i9, oVar2.f10833i0);
                                    }
                                    oVar2.c0(oVar2.f10833i0);
                                }
                            };
                            fVarD.getClass();
                            w1.e eVar = new w1.e(activity, 2131820877);
                            eVar.B(R.string.close_auto_download_show);
                            eVar.s(R.string.choose_close_auto_download_show);
                            eVar.A(R.string.download_none_size, onClickListener);
                            eVar.v(R.string.cancel, onClickListener);
                            ((androidx.appcompat.app.e) eVar.f477b).f410n = false;
                            eVar.q(true);
                            j jVarA = eVar.a();
                            fVarD.f12669e = jVarA;
                            qd.f.f(jVarA.getWindow());
                            ((j) fVarD.f12669e).show();
                            eVar.G();
                        }
                    }
                } else if (i9 == 2) {
                    l.c("OtaFeatureSelectActivity", "already choose this type: " + iH + " do nothing!");
                } else {
                    l.c("OtaFeatureSelectActivity", "we change other to data keys!");
                    Settings.Global.putInt(oVar.f10833i0.getContentResolver(), "auto_download_network_type", iH);
                    n8.g.h2(iH, oVar.f10833i0);
                    n8.g.d2(iH, oVar.f10833i0);
                    ed.a.I(oVar.f10833i0, "23", "auto_download_switch");
                    ed.a.l(i9, oVar.f10833i0);
                }
            } else if (i9 == 1) {
                l.c("OtaFeatureSelectActivity", "already choose this type: " + iH + " do nothing!");
            } else {
                l.c("OtaFeatureSelectActivity", "we change other to wlan keys!");
                Settings.Global.putInt(oVar.f10833i0.getContentResolver(), "auto_download_network_type", iH);
                n8.g.h2(iH, oVar.f10833i0);
                n8.g.d2(iH, oVar.f10833i0);
                ed.a.I(oVar.f10833i0, "22", "auto_download_switch");
                ed.a.l(i9, oVar.f10833i0);
            }
        } else if (i9 == 0) {
            l.c("OtaFeatureSelectActivity", "already choose this type: " + iH + " do nothing!");
        } else {
            l.c("OtaFeatureSelectActivity", "we change other to wlan_data keys!");
            Settings.Global.putInt(oVar.f10833i0.getContentResolver(), "auto_download_network_type", iH);
            n8.g.h2(iH, oVar.f10833i0);
            n8.g.d2(iH, oVar.f10833i0);
            ed.a.I(oVar.f10833i0, "21", "auto_download_switch");
            ed.a.l(i9, oVar.f10833i0);
        }
        oVar.c0(oVar.f10833i0);
        return true;
    }

    @Override // w3.a
    public Object execute() {
        ((u3.g) this.f238b).d.a((q3.b) this.c, this.f237a + 1, false);
        return null;
    }

    public /* synthetic */ a(ce.a aVar, int i9, w1.f fVar, q qVar) {
        this.f238b = aVar;
        this.f237a = i9;
        this.c = qVar;
    }
}
