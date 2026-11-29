package ld;

import android.os.RemoteException;
import android.view.View;
import android.widget.Toast;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.ota.OTAApplication;
import com.oplus.ota.R;
import com.oplus.otaui.enterprise.ui.EnterpriseEntryActivity;
import n8.i;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ EnterpriseEntryActivity f11459b;

    public /* synthetic */ e(EnterpriseEntryActivity enterpriseEntryActivity, int i9) {
        this.f11458a = i9;
        this.f11459b = enterpriseEntryActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f11458a) {
            case 0:
                this.f11459b.finish();
                break;
            default:
                EnterpriseEntryActivity enterpriseEntryActivity = this.f11459b;
                if (i.b(enterpriseEntryActivity.H) == 0) {
                    Toast.makeText(enterpriseEntryActivity.H, R.string.open_platform_no_network, 0).show();
                    break;
                } else {
                    String str = EnterpriseEntryActivity.Q;
                    if (str != null && str.length() == 6) {
                        try {
                            l.g("EnterpriseEntryActivity", "startQueryUpdate from activity");
                            a.a.L(enterpriseEntryActivity.H);
                            if (((OTAApplication) enterpriseEntryActivity.getApplication()).a() != null) {
                                ((OTAApplication) enterpriseEntryActivity.getApplication()).a().registerUpdateObserver(enterpriseEntryActivity.N);
                                ((OTAApplication) enterpriseEntryActivity.getApplication()).a().startQueryUpdate(EnterpriseEntryActivity.Q);
                            } else {
                                l.g("EnterpriseEntryActivity", "Enterprise Service in null");
                            }
                            enterpriseEntryActivity.J.show();
                            enterpriseEntryActivity.O.G();
                            EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) enterpriseEntryActivity.J.findViewById(R.id.progress);
                            if (effectiveAnimationView != null) {
                                effectiveAnimationView.d();
                            }
                            enterpriseEntryActivity.I.sendEmptyMessageDelayed(-100, 15000L);
                        } catch (RemoteException e3) {
                            e3.printStackTrace();
                        }
                        break;
                    }
                }
                break;
        }
    }
}
