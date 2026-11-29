package w1;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import com.coui.appcompat.dialog.widget.COUIAlertDialogMaxLinearLayout;
import com.coui.appcompat.poplist.j0;
import com.coui.appcompat.uiutil.AnimLevel;
import com.support.appcompat.R$dimen;
import com.support.dialog.R$color;
import com.support.dialog.R$drawable;
import com.support.dialog.R$id;

/* JADX INFO: loaded from: classes.dex */
public final class g implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Window f13493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ jc.i f13494b;

    public g(Window window, jc.i iVar) {
        this.f13493a = window;
        this.f13494b = iVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.f13493a.getDecorView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
        int i9 = R$id.parentPanel;
        jc.i iVar = this.f13494b;
        Window window = (Window) iVar.f10448a;
        View viewFindViewById = window.findViewById(i9);
        if (viewFindViewById == null) {
            return;
        }
        Point point = (Point) iVar.f10449b;
        View view = (View) iVar.c;
        if (point == null) {
            b3.c.d(view, 0, 0);
        } else {
            b3.c.d(view, point.x, point.y);
        }
        View viewFindViewById2 = window.findViewById(i9);
        if (viewFindViewById2 instanceof COUIAlertDialogMaxLinearLayout) {
            int i10 = R$dimen.support_shadow_size_level_four;
            Resources resources = window.getDecorView().getResources();
            int dimensionPixelOffset = (resources == null || i10 == 0) ? 0 : resources.getDimensionPixelOffset(i10);
            LinearLayout linearLayout = new LinearLayout(window.getContext());
            Context context = window.getContext();
            float f3 = window.getContext().getResources().getConfiguration().screenWidthDp;
            AnimLevel animLevel = b3.d.f2616a;
            linearLayout.setLayoutParams(new ViewGroup.LayoutParams(Math.round(f3 * context.getResources().getDisplayMetrics().density), b3.c.f2610a.height()));
            Context context2 = window.getContext();
            double d = context2.getResources().getConfiguration().screenWidthDp;
            double d10 = b3.d.g(context2).x / context2.getResources().getDisplayMetrics().density;
            if (d == Math.floor(d10) || d == Math.ceil(d10)) {
                int[] iArr = b3.c.c;
                if (iArr[0] > 0) {
                    WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                    layoutParams.copyFrom(window.getAttributes());
                    layoutParams.gravity = 8388659;
                    layoutParams.x = iArr[0];
                    layoutParams.y = iArr[1];
                    window.setAttributes(layoutParams);
                }
            }
            linearLayout.forceHasOverlappingRendering(false);
            linearLayout.setClipToOutline(false);
            linearLayout.setClipChildren(false);
            viewFindViewById2.setClipToOutline(false);
            COUIAlertDialogMaxLinearLayout cOUIAlertDialogMaxLinearLayout = (COUIAlertDialogMaxLinearLayout) viewFindViewById2;
            cOUIAlertDialogMaxLinearLayout.setClipChildren(false);
            ViewGroup viewGroup = (ViewGroup) viewFindViewById2.getParent();
            viewGroup.removeView(viewFindViewById2);
            viewGroup.addView(linearLayout);
            linearLayout.addView(viewFindViewById2);
            e9.a.Y(viewFindViewById2, 3, dimensionPixelOffset, viewFindViewById2.getResources().getDimensionPixelOffset(R$dimen.support_shadow_size_level_for_lowerP), r.d.a(window.getContext(), R$color.coui_dialog_follow_hand_spot_shadow_color));
            int i11 = R$drawable.coui_alert_dialog_builder_background;
            Context context3 = window.getDecorView().getContext();
            viewFindViewById2.setBackground((context3 == null || i11 == 0) ? null : context3.getDrawable(i11));
            if (viewFindViewById2 instanceof COUIAlertDialogMaxLinearLayout) {
                cOUIAlertDialogMaxLinearLayout.h(true);
                cOUIAlertDialogMaxLinearLayout.requestLayout();
            }
            viewFindViewById2.requestLayout();
        }
        viewFindViewById.addOnLayoutChangeListener(new j0(iVar, viewFindViewById, 2));
    }
}
