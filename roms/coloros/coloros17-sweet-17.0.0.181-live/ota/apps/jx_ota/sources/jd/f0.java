package jd;

import android.text.BidiFormatter;
import com.coui.appcompat.progressbar.COUIInstallLoadProgress;
import com.oplus.ota.R;
import com.oplus.otaui.activity.OpexUpdateActivity;
import java.text.DecimalFormat;

/* JADX INFO: loaded from: classes2.dex */
public final class f0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f10467b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ OpexUpdateActivity f10468e;

    public /* synthetic */ f0(OpexUpdateActivity opexUpdateActivity, float f3, String str, String str2, int i9) {
        this.f10466a = i9;
        this.f10468e = opexUpdateActivity;
        this.f10467b = f3;
        this.c = str;
        this.d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10466a) {
            case 0:
                DecimalFormat decimalFormat = new DecimalFormat("##0.0");
                float f3 = this.f10467b;
                String str = decimalFormat.format(f3);
                if (f3 > 99.9f) {
                    str = "99.9";
                }
                OpexUpdateActivity opexUpdateActivity = this.f10468e;
                COUIInstallLoadProgress cOUIInstallLoadProgress = opexUpdateActivity.O;
                String string = opexUpdateActivity.getString(R.string.opex_downloading);
                BidiFormatter bidiFormatter = BidiFormatter.getInstance();
                StringBuilder sbS = androidx.view.e.s(str);
                sbS.append(n8.g.s0(opexUpdateActivity.G));
                cOUIInstallLoadProgress.setText(String.format(string, bidiFormatter.unicodeWrap(sbS.toString())));
                opexUpdateActivity.O.setProgress((int) f3);
                opexUpdateActivity.O.setState(1);
                opexUpdateActivity.N.setText(String.format(opexUpdateActivity.getString(R.string.opex_version_text), this.c, this.d));
                OpexUpdateActivity.r0(opexUpdateActivity);
                break;
            default:
                OpexUpdateActivity opexUpdateActivity2 = this.f10468e;
                opexUpdateActivity2.O.setState(2);
                opexUpdateActivity2.O.setTextId(R.string.btn_continue);
                opexUpdateActivity2.O.setProgress((int) this.f10467b);
                opexUpdateActivity2.N.setText(String.format(opexUpdateActivity2.getString(R.string.opex_version_text), this.c, this.d));
                OpexUpdateActivity.r0(opexUpdateActivity2);
                break;
        }
    }
}
