package w1;

import android.content.ComponentCallbacks;
import android.content.res.Configuration;
import android.view.View;
import android.widget.FrameLayout;
import com.coui.appcompat.dialog.widget.COUIMaxHeightNestedScrollView;
import com.coui.appcompat.statement.COUIMaxHeightScrollView;
import com.support.dialog.R$dimen;
import com.support.dialog.R$id;

/* JADX INFO: loaded from: classes.dex */
public final class d implements ComponentCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f13477a;

    public d(e eVar) {
        this.f13477a = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003c  */
    /* JADX WARN: Code duplicated, block: B:16:0x0044  */
    /* JADX WARN: Code duplicated, block: B:18:0x0050  */
    /* JADX WARN: Code duplicated, block: B:19:0x0062  */
    /* JADX WARN: Code duplicated, block: B:22:0x006b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0077  */
    /* JADX WARN: Code duplicated, block: B:25:0x0089  */
    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        boolean z10;
        androidx.appcompat.app.e eVar;
        View viewFindViewById;
        View viewFindViewById2;
        e eVar2 = this.f13477a;
        if (eVar2.J) {
            eVar2.M = configuration;
            androidx.appcompat.app.j jVar = eVar2.c;
            if (jVar != null) {
                int i9 = eVar2.P;
                int i10 = configuration.screenWidthDp;
                if (i9 == i10 || i10 != jVar.getContext().getResources().getConfiguration().screenWidthDp) {
                    int i11 = eVar2.Q;
                    int i12 = configuration.screenHeightDp;
                    if (i11 != i12 && i12 == eVar2.c.getContext().getResources().getConfiguration().screenHeightDp) {
                        z10 = eVar2.f13488u;
                        eVar = (androidx.appcompat.app.e) eVar2.f477b;
                        if (z10) {
                            viewFindViewById2 = eVar2.c.findViewById(R$id.alert_title_scroll_view);
                            if (viewFindViewById2 instanceof COUIMaxHeightScrollView) {
                                ((COUIMaxHeightScrollView) viewFindViewById2).setMaxHeight(eVar.f399a.getResources().getDimensionPixelSize(R$dimen.coui_alert_dialog_builder_title_scroll_max_height));
                            } else {
                                e2.a.c("COUIAlertDialogBuilder", "alert_title_scroll_view is error; Need to check whether the application has a layout that covers the coui's");
                            }
                        }
                        if (eVar2.f13489v) {
                            viewFindViewById = eVar2.c.findViewById(R$id.scrollView);
                            if (viewFindViewById instanceof COUIMaxHeightNestedScrollView) {
                                ((COUIMaxHeightNestedScrollView) viewFindViewById).setMaxHeight(eVar.f399a.getResources().getDimensionPixelSize(R$dimen.coui_alert_dialog_builder_content_max_height));
                            } else {
                                e2.a.c("COUIAlertDialogBuilder", "scrollView is error; Need to check whether the application has a layout that covers the coui's");
                            }
                        }
                    }
                } else {
                    z10 = eVar2.f13488u;
                    eVar = (androidx.appcompat.app.e) eVar2.f477b;
                    if (z10) {
                        viewFindViewById2 = eVar2.c.findViewById(R$id.alert_title_scroll_view);
                        if (viewFindViewById2 instanceof COUIMaxHeightScrollView) {
                            ((COUIMaxHeightScrollView) viewFindViewById2).setMaxHeight(eVar.f399a.getResources().getDimensionPixelSize(R$dimen.coui_alert_dialog_builder_title_scroll_max_height));
                        } else {
                            e2.a.c("COUIAlertDialogBuilder", "alert_title_scroll_view is error; Need to check whether the application has a layout that covers the coui's");
                        }
                    }
                    if (eVar2.f13489v) {
                        viewFindViewById = eVar2.c.findViewById(R$id.scrollView);
                        if (viewFindViewById instanceof COUIMaxHeightNestedScrollView) {
                            ((COUIMaxHeightNestedScrollView) viewFindViewById).setMaxHeight(eVar.f399a.getResources().getDimensionPixelSize(R$dimen.coui_alert_dialog_builder_content_max_height));
                        } else {
                            e2.a.c("COUIAlertDialogBuilder", "scrollView is error; Need to check whether the application has a layout that covers the coui's");
                        }
                    }
                }
                eVar2.P = configuration.screenWidthDp;
                eVar2.Q = configuration.screenHeightDp;
                if (eVar2.E == null && eVar2.F == null) {
                    if (eVar2.K != eVar2.o(configuration)) {
                        eVar2.F(configuration);
                    }
                    eVar2.D(eVar2.c.getWindow());
                    return;
                }
                eVar2.F = null;
                eVar2.E = null;
                if (eVar2.B != null) {
                    View viewFindViewById3 = eVar2.c.getWindow().findViewById(R$id.custom);
                    if (viewFindViewById3 instanceof FrameLayout) {
                        ((FrameLayout) viewFindViewById3).removeView(eVar2.B);
                    } else {
                        e2.a.c("COUIAlertDialogBuilder", "custom is error; Need to check whether the application has a layout that covers the coui's");
                    }
                }
                eVar2.c.dismiss();
                eVar2.E();
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }
}
