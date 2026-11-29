package p4;

import android.content.ComponentCallbacks;
import android.content.res.Configuration;
import android.view.View;
import com.coui.appcompat.dialog.widget.COUIMaxHeightNestedScrollView;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.statement.COUIMaxHeightScrollView;
import com.support.dialog.R$dimen;
import com.support.dialog.R$id;

/* JADX INFO: loaded from: classes.dex */
public final class d implements ComponentCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f8134a;

    public d(e eVar) {
        this.f8134a = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003a  */
    /* JADX WARN: Code duplicated, block: B:16:0x0040  */
    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    /* JADX WARN: Code duplicated, block: B:19:0x0060  */
    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    /* JADX WARN: Code duplicated, block: B:24:0x0075  */
    /* JADX WARN: Code duplicated, block: B:25:0x0089  */
    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        View viewFindViewById;
        View viewFindViewById2;
        e eVar = this.f8134a;
        if (eVar.f8155w) {
            eVar.f8158z = configuration;
            androidx.appcompat.app.m mVar = eVar.f8135a;
            if (mVar != null) {
                int i7 = eVar.B;
                int i10 = configuration.screenWidthDp;
                if (i7 == i10 || i10 != mVar.getContext().getResources().getConfiguration().screenWidthDp) {
                    int i11 = eVar.C;
                    int i12 = configuration.screenHeightDp;
                    if (i11 != i12 && i12 == eVar.f8135a.getContext().getResources().getConfiguration().screenHeightDp) {
                        if (eVar.f8145m) {
                            viewFindViewById2 = eVar.f8135a.findViewById(R$id.alert_title_scroll_view);
                            if (viewFindViewById2 instanceof COUIMaxHeightScrollView) {
                                ((COUIMaxHeightScrollView) viewFindViewById2).setMaxHeight(eVar.getContext().getResources().getDimensionPixelSize(R$dimen.coui_alert_dialog_builder_title_scroll_max_height));
                            } else {
                                w4.a.b("COUIAlertDialogBuilder", "alert_title_scroll_view is error; Need to check whether the application has a layout that covers the coui's");
                            }
                        }
                        if (eVar.f8146n) {
                            viewFindViewById = eVar.f8135a.findViewById(R$id.scrollView);
                            if (viewFindViewById instanceof COUIMaxHeightNestedScrollView) {
                                ((COUIMaxHeightNestedScrollView) viewFindViewById).setMaxHeight(eVar.getContext().getResources().getDimensionPixelSize(R$dimen.coui_alert_dialog_builder_content_max_height));
                            } else {
                                w4.a.b("COUIAlertDialogBuilder", "scrollView is error; Need to check whether the application has a layout that covers the coui's");
                            }
                        }
                    }
                } else {
                    if (eVar.f8145m) {
                        viewFindViewById2 = eVar.f8135a.findViewById(R$id.alert_title_scroll_view);
                        if (viewFindViewById2 instanceof COUIMaxHeightScrollView) {
                            ((COUIMaxHeightScrollView) viewFindViewById2).setMaxHeight(eVar.getContext().getResources().getDimensionPixelSize(R$dimen.coui_alert_dialog_builder_title_scroll_max_height));
                        } else {
                            w4.a.b("COUIAlertDialogBuilder", "alert_title_scroll_view is error; Need to check whether the application has a layout that covers the coui's");
                        }
                    }
                    if (eVar.f8146n) {
                        viewFindViewById = eVar.f8135a.findViewById(R$id.scrollView);
                        if (viewFindViewById instanceof COUIMaxHeightNestedScrollView) {
                            ((COUIMaxHeightNestedScrollView) viewFindViewById).setMaxHeight(eVar.getContext().getResources().getDimensionPixelSize(R$dimen.coui_alert_dialog_builder_content_max_height));
                        } else {
                            w4.a.b("COUIAlertDialogBuilder", "scrollView is error; Need to check whether the application has a layout that covers the coui's");
                        }
                    }
                }
                int i13 = configuration.screenWidthDp;
                eVar.B = i13;
                int i14 = configuration.screenHeightDp;
                eVar.C = i14;
                if (eVar.f8156x != (COUIResponsiveUtils.isLargePadWindow(eVar.getContext(), i13, i14) && eVar.f8157y)) {
                    eVar.r(configuration);
                }
                eVar.q(eVar.f8135a.getWindow());
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }
}
