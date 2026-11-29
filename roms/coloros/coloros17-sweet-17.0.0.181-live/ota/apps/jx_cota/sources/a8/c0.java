package a8;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Message;
import android.provider.Settings;
import android.util.Log;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.coui.appcompat.button.COUILoadingButton;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.snackbar.COUISnackBar;
import com.oplus.cota.R;
import com.oplus.cota.main.activity.CompanyNetWorkingTipsDialogActivity;
import com.oplus.cota.main.activity.GuideActivity;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$style;
import com.support.snackbar.R$dimen;
import com.support.snackbar.R$layout;
import java.lang.ref.WeakReference;
import r8.f0;
import r8.g0;
import r8.h0;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f139c;

    public c0(Object obj, AppCompatActivity appCompatActivity, int i7) {
        this.f138b = i7;
        this.f139c = obj;
        this.f137a = new WeakReference(appCompatActivity);
    }

    /* JADX WARN: Code duplicated, block: B:157:0x0083 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:? A[LOOP:0: B:14:0x005b->B:161:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x007d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0080  */
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        boolean z10;
        boolean z11;
        ViewGroup viewGroup;
        Runnable runnable;
        Object parent;
        f8.b bVar = f8.b.TYPE_COMPANY;
        Object obj = this.f139c;
        Object obj2 = this.f137a.get();
        if (obj2 == null) {
            g0.a("StaticHandler", "mRef.get is null.");
            return;
        }
        switch (this.f138b) {
            case 0:
                GuideActivity guideActivity = (GuideActivity) obj2;
                GuideActivity guideActivity2 = (GuideActivity) obj;
                switch (message.what) {
                    case 0:
                        boolean zBooleanValue = ((Boolean) message.obj).booleanValue();
                        guideActivity2.f5258c0 = zBooleanValue;
                        guideActivity2.Y.setEnabled(guideActivity2.f5257b0 || zBooleanValue);
                        break;
                    case 1:
                        guideActivity2.T.setText((String) message.obj);
                        break;
                    case 2:
                        boolean zBooleanValue2 = ((Boolean) message.obj).booleanValue();
                        guideActivity2.f5257b0 = zBooleanValue2;
                        guideActivity2.Y.setEnabled(zBooleanValue2 || guideActivity2.f5258c0);
                        guideActivity2.W = true;
                        guideActivity2.V.setChecked(zBooleanValue2);
                        guideActivity2.W = false;
                        break;
                    case 3:
                        if (guideActivity2.f5260f0) {
                            boolean zP0 = r8.a.p0(guideActivity2);
                            g0.a("GuideActivity", "updateMobileDataItem isAnySlotActive" + zP0);
                            if (zP0) {
                                f0.c cVar = guideActivity2.f5256a0;
                                cVar.getClass();
                                try {
                                    z10 = Settings.Global.getInt(((FragmentActivity) cVar.f5639c).getContentResolver(), "mobile_data") == 1;
                                } catch (Settings.SettingNotFoundException unused) {
                                }
                                guideActivity2.f5257b0 = z10;
                                g0.a("GuideActivity", "updateMobileDataItem: " + z10);
                                guideActivity2.W = true;
                                guideActivity2.V.setChecked(z10);
                                guideActivity2.W = false;
                                guideActivity2.V.setEnabled(true);
                                View view = guideActivity2.X;
                                if (view != null) {
                                    view.setVisibility(8);
                                }
                                guideActivity2.U.setTextColor(y.b.a(guideActivity2, R.color.color_black_90));
                                guideActivity2.Y.setEnabled(guideActivity2.f5257b0 || guideActivity2.f5258c0);
                            } else {
                                g0.a("GuideActivity", "updateMobileDataItem:subLists is null");
                                guideActivity2.W = true;
                                guideActivity2.V.setChecked(false);
                                guideActivity2.W = false;
                                guideActivity2.V.setEnabled(false);
                                guideActivity2.U.setTextColor(y.b.a(guideActivity2, R.color.color_black_20));
                                View view2 = guideActivity2.X;
                                if (view2 != null) {
                                    view2.setVisibility(0);
                                }
                            }
                        } else {
                            g0.a("GuideActivity", "net working tip is not show");
                        }
                        break;
                    case 4:
                        ((r8.x) r8.a.f8516f.get(bVar)).c("pref.query_result_json_data");
                        h9.a.b(guideActivity.getContentResolver(), "cota_has_update", 0);
                        h0.k("0");
                        guideActivity2.A();
                        break;
                    case 5:
                        guideActivity2.w();
                        break;
                    case 6:
                        h9.a.b(guideActivity.getContentResolver(), "cota_has_update", 0);
                        guideActivity2.A();
                        break;
                    case 7:
                        Toast.makeText(guideActivity, R.string.toast_company_continue_failed, 0).show();
                        COUILoadingButton cOUILoadingButton = guideActivity2.Y;
                        if (cOUILoadingButton.U == 1) {
                            cOUILoadingButton.U = 0;
                            cOUILoadingButton.setText(cOUILoadingButton.V);
                            cOUILoadingButton.f3060j0.cancel();
                            cOUILoadingButton.f3057g0 = 51;
                            cOUILoadingButton.f3058h0 = 51;
                            cOUILoadingButton.f3059i0 = 51;
                        }
                        guideActivity2.Y.setText(R.string.company_continue);
                        break;
                }
                break;
            default:
                CompanyNetWorkingTipsDialogActivity companyNetWorkingTipsDialogActivity = (CompanyNetWorkingTipsDialogActivity) obj2;
                c8.c cVar2 = (c8.c) obj;
                switch (message.what) {
                    case 0:
                        boolean zBooleanValue3 = ((Boolean) message.obj).booleanValue();
                        cVar2.f2730l = zBooleanValue3;
                        cVar2.f2726g.setEnabled(cVar2.f2729k || zBooleanValue3);
                        break;
                    case 1:
                        cVar2.f2721a.setText((String) message.obj);
                        break;
                    case 2:
                        boolean zBooleanValue4 = ((Boolean) message.obj).booleanValue();
                        cVar2.f2729k = zBooleanValue4;
                        cVar2.f2726g.setEnabled(zBooleanValue4 || cVar2.f2730l);
                        cVar2.d = true;
                        cVar2.f2723c.setChecked(zBooleanValue4);
                        cVar2.d = false;
                        break;
                    case 3:
                        boolean zP1 = r8.a.p0(cVar2.f2733o);
                        g0.a("NetWorkingTipsPanelFragment", "updateMobileDataItem isAnySlotActive" + zP1);
                        if (zP1) {
                            f0.c cVar3 = cVar2.f2728i;
                            cVar3.getClass();
                            try {
                                z11 = Settings.Global.getInt(((FragmentActivity) cVar3.f5639c).getContentResolver(), "mobile_data") == 1;
                            } catch (Settings.SettingNotFoundException unused2) {
                            }
                            cVar2.f2729k = z11;
                            g0.a("NetWorkingTipsPanelFragment", "updateMobileDataItem: " + z11);
                            cVar2.d = true;
                            cVar2.f2723c.setChecked(z11);
                            cVar2.d = false;
                            cVar2.f2723c.setEnabled(true);
                            View view3 = cVar2.f2724e;
                            if (view3 != null) {
                                view3.setVisibility(8);
                            }
                            cVar2.f2722b.setTextColor(x1.j.d(cVar2.f2733o, R.attr.couiColorLabelPrimary));
                            cVar2.f2726g.setEnabled(cVar2.f2729k || cVar2.f2730l);
                        } else {
                            g0.a("NetWorkingTipsPanelFragment", "updateMobileDataItem:subLists is null");
                            cVar2.d = true;
                            cVar2.f2723c.setChecked(false);
                            cVar2.d = false;
                            cVar2.f2723c.setEnabled(false);
                            cVar2.f2722b.setTextColor(x1.j.d(cVar2.f2733o, R.attr.couiColorLabelTertiary));
                            cVar2.f2726g.setEnabled(cVar2.f2730l);
                            View view4 = cVar2.f2724e;
                            if (view4 != null) {
                                view4.setVisibility(0);
                            }
                        }
                        break;
                    case 4:
                        ((r8.x) r8.a.f8516f.get(bVar)).c("pref.query_result_json_data");
                        h0.k("0");
                        int i7 = c8.c.f2720q;
                        Fragment parentFragment = cVar2.getParentFragment();
                        if (parentFragment instanceof COUIBottomSheetDialogFragment) {
                            ((COUIBottomSheetDialogFragment) parentFragment).dismiss();
                        }
                        companyNetWorkingTipsDialogActivity.finish();
                        r8.a.Q0(false);
                        break;
                    case 5:
                        f0.j(companyNetWorkingTipsDialogActivity).f();
                        Intent intent = new Intent(companyNetWorkingTipsDialogActivity, (Class<?>) GuideActivity.class);
                        intent.putExtra("fromCompany", true);
                        intent.setFlags(67108864);
                        intent.setFlags(268435456);
                        cVar2.startActivity(intent);
                        int i10 = c8.c.f2720q;
                        Fragment parentFragment2 = cVar2.getParentFragment();
                        if (parentFragment2 instanceof COUIBottomSheetDialogFragment) {
                            ((COUIBottomSheetDialogFragment) parentFragment2).dismiss();
                        }
                        companyNetWorkingTipsDialogActivity.finish();
                        break;
                    case 6:
                        int i11 = c8.c.f2720q;
                        Fragment parentFragment3 = cVar2.getParentFragment();
                        if (parentFragment3 instanceof COUIBottomSheetDialogFragment) {
                            ((COUIBottomSheetDialogFragment) parentFragment3).dismiss();
                        }
                        companyNetWorkingTipsDialogActivity.finish();
                        r8.a.Q0(false);
                        break;
                    case 7:
                        View view5 = cVar2.getView();
                        if (view5 != null) {
                            String string = cVar2.getResources().getString(R.string.toast_company_continue_failed);
                            int i12 = COUISnackBar.D;
                            Context context = view5.getContext();
                            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_margin_bottom);
                            ViewGroup viewGroup2 = null;
                            while (true) {
                                if (view5 instanceof CoordinatorLayout) {
                                    viewGroup = (ViewGroup) view5;
                                } else if (!(view5 instanceof FrameLayout)) {
                                    parent = view5.getParent();
                                    if (parent instanceof View) {
                                        view5 = (View) parent;
                                    } else {
                                        view5 = null;
                                    }
                                    if (view5 == null) {
                                        viewGroup = viewGroup2;
                                    }
                                } else if (view5.getId() == 16908290) {
                                    viewGroup = (ViewGroup) view5;
                                } else {
                                    viewGroup2 = (ViewGroup) view5;
                                    parent = view5.getParent();
                                    if (parent instanceof View) {
                                        view5 = (View) parent;
                                    } else {
                                        view5 = null;
                                    }
                                    if (view5 == null) {
                                        viewGroup = viewGroup2;
                                    }
                                }
                            }
                            if (viewGroup == null) {
                                throw new IllegalArgumentException("No suitable parent found from the given view. Please provide a valid view.");
                            }
                            TypedValue typedValue = new TypedValue();
                            if (!context.getTheme().resolveAttribute(R$attr.couiColorSurfaceTop, typedValue, true) || !context.getTheme().resolveAttribute(R$attr.couiColorPrimaryNeutral, typedValue, true)) {
                                ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, R$style.Theme_COUI_Main);
                                Log.e("COUISnackBar", "Expected theme to define couiColorSurfaceTop and couiColorPrimaryNeutral.");
                                context = contextThemeWrapper;
                            }
                            COUISnackBar cOUISnackBar = (COUISnackBar) LayoutInflater.from(context).inflate(R$layout.coui_snack_bar_show_layout, viewGroup, false);
                            cOUISnackBar.setContentText(string);
                            cOUISnackBar.setDuration(4000);
                            cOUISnackBar.setParent(viewGroup);
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cOUISnackBar.getLayoutParams();
                            marginLayoutParams.bottomMargin = dimensionPixelSize;
                            cOUISnackBar.setTranslationY(cOUISnackBar.getHeight() + dimensionPixelSize);
                            boolean z12 = false;
                            for (int i13 = 0; i13 < viewGroup.getChildCount(); i13++) {
                                if (viewGroup.getChildAt(i13) instanceof COUISnackBar) {
                                    z12 = viewGroup.getChildAt(i13).getVisibility() != 8;
                                }
                            }
                            if (!z12) {
                                viewGroup.addView(cOUISnackBar, marginLayoutParams);
                            }
                            cOUISnackBar.g(cVar2.getResources().getString(R.string.goto_settings), new c8.b(this, cOUISnackBar));
                            if (cOUISnackBar.getDuration() != 0 && (runnable = cOUISnackBar.f3929r) != null) {
                                cOUISnackBar.removeCallbacks(runnable);
                                cOUISnackBar.postDelayed(cOUISnackBar.f3929r, cOUISnackBar.getDuration());
                            }
                            cOUISnackBar.setVisibility(0);
                            cOUISnackBar.setTranslationY(0.0f);
                            cOUISnackBar.c(true);
                            if (cOUISnackBar.getParent() instanceof ViewGroup) {
                                ((ViewGroup) cOUISnackBar.getParent()).setClipChildren(false);
                            }
                        }
                        break;
                }
                break;
        }
        super.handleMessage(message);
    }
}
