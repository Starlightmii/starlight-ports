package jd;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.Toast;
import com.oplus.ota.R;
import com.oplus.otaui.activity.OpexUpdateActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class c0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ OpexUpdateActivity f10459b;

    public /* synthetic */ c0(OpexUpdateActivity opexUpdateActivity, int i9) {
        this.f10458a = i9;
        this.f10459b = opexUpdateActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10458a) {
            case 0:
                Toast.makeText(this.f10459b.G, R.string.network_error, 0).show();
                break;
            case 1:
                Toast.makeText(this.f10459b.G, R.string.device_low_battery_notice_os16, 0).show();
                break;
            case 2:
                Toast.makeText(this.f10459b.G, "The dm-verity is disable. Please check fastboot unlock status", 0).show();
                break;
            case 3:
                Toast.makeText(this.f10459b.G, R.string.retry_later, 0).show();
                break;
            case 4:
                OpexUpdateActivity opexUpdateActivity = this.f10459b;
                opexUpdateActivity.I.getMeasuredHeight();
                RelativeLayout relativeLayout = opexUpdateActivity.J;
                relativeLayout.setPadding(relativeLayout.getPaddingLeft(), opexUpdateActivity.J.getPaddingTop(), opexUpdateActivity.J.getPaddingRight(), opexUpdateActivity.J.getPaddingBottom());
                ed.a.I(opexUpdateActivity.G, "220", "opex_manual_update");
                com.oplus.ota.opex.h hVar = opexUpdateActivity.S;
                hVar.d("query_task", new wc.a((OpexUpdateActivity) hVar.c, (aa.e) hVar.f8060b, 4));
                break;
            default:
                OpexUpdateActivity opexUpdateActivity2 = this.f10459b;
                opexUpdateActivity2.L.setVisibility(0);
                opexUpdateActivity2.O.setVisibility(8);
                opexUpdateActivity2.K.setVisibility(8);
                opexUpdateActivity2.M.setVisibility(8);
                opexUpdateActivity2.P.setVisibility(8);
                opexUpdateActivity2.h(false);
                View viewFindViewById = opexUpdateActivity2.findViewById(R.id.scroll_view_error);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(8);
                }
                View viewFindViewById2 = opexUpdateActivity2.findViewById(R.id.scroll_content_container);
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setVisibility(0);
                }
                View viewFindViewById3 = opexUpdateActivity2.findViewById(R.id.fragment_place);
                if (viewFindViewById3 != null) {
                    viewFindViewById3.setVisibility(8);
                }
                break;
        }
    }
}
