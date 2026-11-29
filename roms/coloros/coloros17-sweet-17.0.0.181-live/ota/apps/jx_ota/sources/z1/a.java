package z1;

import android.view.View;
import android.view.WindowInsets;
import com.coui.appcompat.dialog.widget.COUIAlertDialogMaxLinearLayout;

/* JADX INFO: loaded from: classes.dex */
public final class a implements View.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ COUIAlertDialogMaxLinearLayout f13710a;

    public a(COUIAlertDialogMaxLinearLayout cOUIAlertDialogMaxLinearLayout) {
        this.f13710a = cOUIAlertDialogMaxLinearLayout;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        COUIAlertDialogMaxLinearLayout cOUIAlertDialogMaxLinearLayout = this.f13710a;
        cOUIAlertDialogMaxLinearLayout.h(cOUIAlertDialogMaxLinearLayout.f3497p0);
        return windowInsets;
    }
}
