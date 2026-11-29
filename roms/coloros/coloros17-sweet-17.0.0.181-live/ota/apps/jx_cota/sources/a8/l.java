package a8;

import android.graphics.Rect;
import android.view.DisplayCutout;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowInsets;
import com.coui.appcompat.dialog.widget.COUIAlertDialogMaxLinearLayout;
import com.oplus.cota.R;
import com.oplus.cota.main.activity.DownloadActivity;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class l implements View.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ KeyEvent.Callback f157b;

    public /* synthetic */ l(KeyEvent.Callback callback, int i7) {
        this.f156a = i7;
        this.f157b = callback;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        switch (this.f156a) {
            case 0:
                DisplayCutout displayCutout = windowInsets.getDisplayCutout();
                DownloadActivity downloadActivity = (DownloadActivity) this.f157b;
                if (displayCutout == null) {
                    downloadActivity.getWindow().getDecorView().setPadding(downloadActivity.getResources().getDimensionPixelSize(R.dimen.wizard_layout_margin_horizontal), downloadActivity.getResources().getDimensionPixelSize(R.dimen.download_activity_margin_top), downloadActivity.getResources().getDimensionPixelSize(R.dimen.wizard_layout_margin_horizontal), downloadActivity.getResources().getDimensionPixelSize(R.dimen.navigation_bar_height) + downloadActivity.getResources().getDimensionPixelSize(R.dimen.export_wizard_button_margin_bottom));
                } else {
                    List<Rect> boundingRects = displayCutout.getBoundingRects();
                    if (boundingRects != null && boundingRects.size() > 0) {
                        downloadActivity.getWindow().getDecorView().setPadding(downloadActivity.getResources().getDimensionPixelSize(R.dimen.wizard_layout_margin_horizontal) + displayCutout.getSafeInsetLeft(), downloadActivity.getResources().getDimensionPixelSize(R.dimen.download_activity_margin_top), downloadActivity.getResources().getDimensionPixelSize(R.dimen.wizard_layout_margin_horizontal) + displayCutout.getSafeInsetRight(), downloadActivity.getResources().getDimensionPixelSize(R.dimen.navigation_bar_height) + downloadActivity.getResources().getDimensionPixelSize(R.dimen.export_wizard_button_margin_bottom));
                    }
                }
                break;
            case 1:
                DisplayCutout displayCutout2 = windowInsets.getDisplayCutout();
                DownloadActivity downloadActivity2 = (DownloadActivity) this.f157b;
                if (displayCutout2 == null) {
                    downloadActivity2.getWindow().getDecorView().setPadding(downloadActivity2.getResources().getDimensionPixelSize(R.dimen.wizard_layout_margin_horizontal), downloadActivity2.getResources().getDimensionPixelSize(R.dimen.download_activity_margin_top), downloadActivity2.getResources().getDimensionPixelSize(R.dimen.wizard_layout_margin_horizontal), downloadActivity2.getResources().getDimensionPixelSize(R.dimen.download_activity_layout_margin_bottom));
                } else {
                    List<Rect> boundingRects2 = displayCutout2.getBoundingRects();
                    if (boundingRects2 != null && boundingRects2.size() > 0) {
                        downloadActivity2.getWindow().getDecorView().setPadding(downloadActivity2.getResources().getDimensionPixelSize(R.dimen.wizard_layout_margin_horizontal) + displayCutout2.getSafeInsetLeft(), downloadActivity2.getResources().getDimensionPixelSize(R.dimen.download_activity_margin_top), downloadActivity2.getResources().getDimensionPixelSize(R.dimen.wizard_layout_margin_horizontal) + displayCutout2.getSafeInsetRight(), downloadActivity2.getResources().getDimensionPixelSize(R.dimen.download_activity_layout_margin_bottom) + displayCutout2.getSafeInsetBottom());
                    }
                }
                break;
            default:
                COUIAlertDialogMaxLinearLayout cOUIAlertDialogMaxLinearLayout = (COUIAlertDialogMaxLinearLayout) this.f157b;
                if (cOUIAlertDialogMaxLinearLayout.f3181i0) {
                    cOUIAlertDialogMaxLinearLayout.d();
                }
                cOUIAlertDialogMaxLinearLayout.f();
                cOUIAlertDialogMaxLinearLayout.e();
                cOUIAlertDialogMaxLinearLayout.c();
                break;
        }
        return windowInsets;
    }
}
