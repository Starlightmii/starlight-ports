package jd;

import android.widget.Toast;
import com.oplus.ota.R;
import com.oplus.otaui.activity.OpexUpdateActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class b0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f10455b;
    public final /* synthetic */ String c;
    public final /* synthetic */ OpexUpdateActivity d;

    public /* synthetic */ b0(OpexUpdateActivity opexUpdateActivity, String str, String str2, int i9) {
        this.f10454a = i9;
        this.d = opexUpdateActivity;
        this.f10455b = str;
        this.c = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10454a) {
            case 0:
                OpexUpdateActivity opexUpdateActivity = this.d;
                Toast.makeText(opexUpdateActivity.G, R.string.download_fail_notice, 0).show();
                opexUpdateActivity.O.setTextId(R.string.btn_retry);
                opexUpdateActivity.O.setState(3);
                opexUpdateActivity.N.setText(String.format(opexUpdateActivity.getString(R.string.opex_version_text), this.f10455b, this.c));
                OpexUpdateActivity.r0(opexUpdateActivity);
                break;
            case 1:
                OpexUpdateActivity opexUpdateActivity2 = this.d;
                Toast.makeText(opexUpdateActivity2.G, R.string.notify_install_fail, 0).show();
                opexUpdateActivity2.O.setTextId(R.string.btn_retry);
                opexUpdateActivity2.O.setState(3);
                opexUpdateActivity2.N.setText(String.format(opexUpdateActivity2.getString(R.string.opex_version_text), this.f10455b, this.c));
                OpexUpdateActivity.r0(opexUpdateActivity2);
                break;
            case 2:
                OpexUpdateActivity opexUpdateActivity3 = this.d;
                opexUpdateActivity3.O.setTextId(R.string.download_and_install);
                opexUpdateActivity3.O.setState(0);
                opexUpdateActivity3.N.setText(String.format(opexUpdateActivity3.getString(R.string.opex_version_text), this.f10455b, this.c));
                OpexUpdateActivity.r0(opexUpdateActivity3);
                break;
            default:
                OpexUpdateActivity opexUpdateActivity4 = this.d;
                opexUpdateActivity4.O.setState(0);
                opexUpdateActivity4.O.setTextId(R.string.reboot_now_button);
                opexUpdateActivity4.N.setText(String.format(opexUpdateActivity4.getString(R.string.opex_version_text), this.f10455b, this.c));
                OpexUpdateActivity.r0(opexUpdateActivity4);
                break;
        }
    }
}
