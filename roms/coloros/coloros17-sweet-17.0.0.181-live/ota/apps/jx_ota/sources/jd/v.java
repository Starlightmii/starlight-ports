package jd;

import android.content.Intent;
import android.view.MenuItem;
import android.widget.Toast;
import com.coui.appcompat.toolbar.COUIActionMenuView;
import com.oplus.ota.R;
import com.oplus.otaui.activity.AppointmentActivity;
import com.oplus.otaui.activity.EntryActivity;
import com.oplus.otaui.activity.OtaFeatureSelectActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class v implements MenuItem.OnMenuItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ EntryActivity f10497b;

    public /* synthetic */ v(EntryActivity entryActivity, int i9) {
        this.f10496a = i9;
        this.f10497b = entryActivity;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        switch (this.f10496a) {
            case 0:
                EntryActivity entryActivity = this.f10497b;
                COUIActionMenuView menuView = entryActivity.O.getMenuView();
                if (menuView != null) {
                    menuView.setDismissMenuWithWindowAnimation(true);
                }
                entryActivity.startActivityForResult(new Intent(entryActivity.I, (Class<?>) OtaFeatureSelectActivity.class), 1);
                return true;
            case 1:
                EntryActivity entryActivity2 = this.f10497b;
                COUIActionMenuView menuView2 = entryActivity2.O.getMenuView();
                if (menuView2 != null) {
                    menuView2.setDismissMenuWithWindowAnimation(true);
                }
                Intent intent = new Intent(entryActivity2.I, (Class<?>) AppointmentActivity.class);
                intent.putExtra("isTasteShowVerInfo", entryActivity2.f8219h0);
                intent.putExtra("from", "EntryActivity");
                entryActivity2.startActivity(intent);
                return true;
            default:
                boolean zA1 = n8.g.a1();
                EntryActivity entryActivity3 = this.f10497b;
                if (zA1) {
                    EntryActivity entryActivity4 = entryActivity3.I;
                    Toast.makeText(entryActivity4, entryActivity4.getString(R.string.device_state_unlock_error), 0).show();
                    return false;
                }
                COUIActionMenuView menuView3 = entryActivity3.O.getMenuView();
                if (menuView3 != null) {
                    menuView3.setDismissMenuWithWindowAnimation(true);
                }
                Intent intent2 = new Intent("android.intent.action.OPEN_DOCUMENT");
                intent2.addCategory("android.intent.category.OPENABLE");
                intent2.setType("*/*");
                entryActivity3.startActivityForResult(intent2, 100);
                return true;
        }
    }
}
