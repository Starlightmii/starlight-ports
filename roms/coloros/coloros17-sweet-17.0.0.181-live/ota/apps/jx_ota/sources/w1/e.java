package w1;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import androidx.appcompat.R$attr;
import androidx.appcompat.app.AlertController$RecycleListView;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.buttonBar.COUIButtonBarLayout;
import com.coui.appcompat.dialog.widget.COUIAlertDialogMaxLinearLayout;
import com.coui.appcompat.dialog.widget.COUIAlertDialogMaxScrollView;
import com.coui.appcompat.dialog.widget.COUIMaxHeightNestedScrollView;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.poplist.c1;
import com.coui.appcompat.statement.COUIMaxHeightScrollView;
import com.coui.appcompat.uiutil.AnimLevel;
import com.oplus.otaui.activity.BaseActivity;
import com.support.appcompat.R$color;
import com.support.appcompat.R$dimen;
import com.support.appcompat.R$integer;
import com.support.dialog.R$id;
import com.support.dialog.R$style;
import com.support.dialog.R$styleable;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes.dex */
public final class e extends androidx.appcompat.app.i {
    public static final int W = R$attr.alertDialogStyle;
    public static final int X = R$style.AlertDialogBuildStyle;
    public static final int Y = R$style.Animation_COUI_Dialog_Alpha;
    public boolean A;
    public View B;
    public int C;
    public boolean D;
    public View E;
    public Point F;
    public final Point G;
    public final boolean H;
    public boolean I;
    public final boolean J;
    public boolean K;
    public boolean L;
    public Configuration M;
    public int N;
    public final COUIButton.ButtonType O;
    public int P;
    public int Q;
    public final boolean R;
    public final b3.a S;
    public final boolean T;
    public final f U;
    public final d V;
    public androidx.appcompat.app.j c;
    public a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f13478e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AccessibilityManager f13479f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f13480g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f13481h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f13482i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f13483j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f13484p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f13485r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f13486s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f13487t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f13488u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f13489v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f13490w;
    public boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f13491y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public x1.b f13492z;

    public e(Context context, int i9) {
        super(new ContextThemeWrapper(context, i9));
        this.f13480g = false;
        this.f13481h = false;
        this.f13488u = false;
        this.f13489v = false;
        this.f13490w = false;
        this.x = false;
        this.f13491y = false;
        this.f13492z = null;
        this.A = false;
        this.C = 0;
        this.D = false;
        this.E = null;
        this.F = null;
        this.G = null;
        this.H = true;
        this.I = false;
        this.J = true;
        this.L = false;
        this.N = -1;
        this.O = COUIButton.ButtonType.PRIMARY;
        this.R = true;
        this.T = true;
        this.V = new d(this);
        n();
        this.S = new b3.a(context);
        this.U = new f(context);
        this.f13479f = (AccessibilityManager) context.getSystemService("accessibility");
    }

    public static void k(e eVar, androidx.appcompat.app.j jVar) {
        AccessibilityManager accessibilityManager;
        eVar.getClass();
        if (jVar != null && jVar.isShowing() && (accessibilityManager = eVar.f13479f) != null && accessibilityManager.isEnabled() && eVar.f13479f.isTouchExplorationEnabled()) {
            jVar.setCanceledOnTouchOutside(false);
        }
    }

    public static void l(e eVar, View view) {
        COUIAlertDialogMaxLinearLayout cOUIAlertDialogMaxLinearLayout;
        float fX;
        boolean z10 = eVar.S.c;
        eVar.U.getClass();
        if (z10) {
            Window window = eVar.c.getWindow();
            int i9 = R$id.rootView;
            View viewFindViewById = window.findViewById(i9);
            View viewFindViewById2 = eVar.c.getWindow().findViewById(R$id.parentPanel);
            View viewFindViewById3 = eVar.c.getWindow().findViewById(R$id.buttonPanel);
            if (viewFindViewById2 instanceof COUIAlertDialogMaxLinearLayout) {
                cOUIAlertDialogMaxLinearLayout = (COUIAlertDialogMaxLinearLayout) viewFindViewById2;
                if (eVar.O == COUIButton.ButtonType.AI_PAYMENT) {
                    cOUIAlertDialogMaxLinearLayout.setAiPaymentTextStyleEnabled(true);
                }
            } else {
                cOUIAlertDialogMaxLinearLayout = null;
            }
            if (!z10) {
                if (cOUIAlertDialogMaxLinearLayout != null) {
                    cOUIAlertDialogMaxLinearLayout.setBlurBackgroundWindow(false);
                    if (cOUIAlertDialogMaxLinearLayout.t0 == null) {
                        cOUIAlertDialogMaxLinearLayout.t0 = cOUIAlertDialogMaxLinearLayout.findViewById(i9);
                    }
                    View view2 = cOUIAlertDialogMaxLinearLayout.t0;
                    if (view2 != null && cOUIAlertDialogMaxLinearLayout.f3503u0 == null) {
                        View viewFindViewById4 = view2.findViewById(R$id.dialogOverlay);
                        cOUIAlertDialogMaxLinearLayout.f3503u0 = viewFindViewById4;
                        if (viewFindViewById4 instanceof ViewStub) {
                            cOUIAlertDialogMaxLinearLayout.f3503u0 = ((ViewStub) viewFindViewById4).inflate();
                        }
                        View view3 = cOUIAlertDialogMaxLinearLayout.f3503u0;
                        if (view3 != null) {
                            view3.setClickable(false);
                            cOUIAlertDialogMaxLinearLayout.f3503u0.setFocusable(false);
                            cOUIAlertDialogMaxLinearLayout.f3503u0.setImportantForAccessibility(2);
                        }
                    }
                }
                if (viewFindViewById3 instanceof COUIButtonBarLayout) {
                    ((COUIButtonBarLayout) viewFindViewById3).setBlurBackgroundWindow(false);
                    return;
                }
                return;
            }
            if (!view.isHardwareAccelerated()) {
                e2.a.c("COUIAlertDialogBuilder", "Hardware accelerate is disabled! Set background blur failed.");
                return;
            }
            b3.a aVar = eVar.S;
            aVar.f2593b = viewFindViewById;
            aVar.f2592a = view;
            boolean z11 = aVar.f2608z;
            eVar.U.getClass();
            if (cOUIAlertDialogMaxLinearLayout != null) {
                cOUIAlertDialogMaxLinearLayout.setBlurBackgroundWindow(z11);
            } else {
                e2.a.c("COUIAlertDialogBuilder", "operateBlur: parentPanel is not COUIAlertDialogMaxLinearLayout");
            }
            if (viewFindViewById3 instanceof COUIButtonBarLayout) {
                ((COUIButtonBarLayout) viewFindViewById3).setBlurBackgroundWindow(z11);
            } else {
                e2.a.c("COUIAlertDialogBuilder", "operateBlur: buttonPanel is not COUIButtonBarLayout");
            }
            eVar.S.B = new com.google.android.material.appbar.a(eVar, 4, cOUIAlertDialogMaxLinearLayout, viewFindViewById3);
            int iT = s4.a.t();
            androidx.appcompat.app.e eVar2 = (androidx.appcompat.app.e) eVar.f477b;
            if (iT > 37) {
                fX = eVar2.f399a.getResources().getDimensionPixelOffset(R$dimen.coui_round_corner_xxxxl_radius_large_16_1);
                eVar.S.f2600p = eVar2.f399a.getResources().getFloat(R$dimen.weight_16_1_large);
            } else {
                fX = a8.e.x(com.support.appcompat.R$attr.couiRoundCornerXXXXLRadius, eVar2.f399a);
                b3.a aVar2 = eVar.S;
                TypedArray typedArrayObtainStyledAttributes = eVar2.f399a.getTheme().obtainStyledAttributes(new int[]{com.support.appcompat.R$attr.couiRoundCornerXXXXLWeight});
                float f3 = typedArrayObtainStyledAttributes.getFloat(0, 0.0f);
                typedArrayObtainStyledAttributes.recycle();
                aVar2.f2600p = f3;
            }
            if (eVar.I) {
                b3.a aVar3 = eVar.S;
                aVar3.f2595f = fX;
                aVar3.f2596g = fX;
                aVar3.f2597h = 0.0f;
                aVar3.f2598i = 0.0f;
            } else {
                b3.a aVar4 = eVar.S;
                aVar4.f2595f = fX;
                aVar4.f2596g = fX;
                aVar4.f2597h = fX;
                aVar4.f2598i = fX;
            }
            int integer = eVar2.f399a.getResources().getInteger(R$integer.coui_dialog_blur_radius);
            b3.a aVar5 = eVar.S;
            aVar5.f2599j = integer;
            ContextThemeWrapper contextThemeWrapper = eVar2.f399a;
            aVar5.f2607y = com.coui.appcompat.j.d(contextThemeWrapper) ? 2 : 3;
            eVar.S.f2603t = b3.d.a(contextThemeWrapper.getColor(R$color.coui_dialog_list_mix_blur_light));
            eVar.S.f2604u = b3.d.a(contextThemeWrapper.getColor(R$color.coui_dialog_list_mix_blur_dark));
            eVar.S.f2601r = b3.d.a(contextThemeWrapper.getColor(R$color.coui_dialog_list_blend_blur_light));
            eVar.S.f2602s = b3.d.a(contextThemeWrapper.getColor(R$color.coui_dialog_list_blend_blur_dark));
            eVar.S.a();
        }
    }

    public final void A(int i9, DialogInterface.OnClickListener onClickListener) {
        super.g(i9, onClickListener);
        this.D = true;
    }

    public final void B(int i9) {
        androidx.appcompat.app.e eVar = (androidx.appcompat.app.e) this.f477b;
        this.f13488u = !TextUtils.isEmpty(eVar.f399a.getString(i9));
        eVar.f401e = eVar.f399a.getText(i9);
    }

    public final void C(CharSequence charSequence) {
        this.f13488u = !TextUtils.isEmpty(charSequence);
        ((androidx.appcompat.app.e) this.f477b).f401e = charSequence;
    }

    public final void D(Window window) {
        int iMin;
        WindowManager.LayoutParams attributes = window.getAttributes();
        Configuration configuration = this.M;
        if (configuration == null) {
            configuration = window.getContext().getResources().getConfiguration();
        }
        int i9 = configuration.screenLayout;
        if ((i9 & 48) == 32 || (i9 & 15) == 1) {
            iMin = -1;
        } else {
            ContextThemeWrapper contextThemeWrapper = ((androidx.appcompat.app.e) this.f477b).f399a;
            AnimLevel animLevel = b3.d.f2616a;
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) contextThemeWrapper.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            iMin = Math.min(displayMetrics.widthPixels, this.f13484p);
        }
        if (this.E != null || this.F != null) {
            iMin = -2;
        }
        attributes.width = iMin;
        window.setAttributes(attributes);
    }

    public final androidx.appcompat.app.j E() {
        androidx.appcompat.app.j jVarA = a();
        jVarA.show();
        View viewFindViewById = jVarA.findViewById(R$id.alert_title_scroll_view);
        if (viewFindViewById instanceof COUIMaxHeightScrollView) {
            COUIMaxHeightScrollView cOUIMaxHeightScrollView = (COUIMaxHeightScrollView) viewFindViewById;
            cOUIMaxHeightScrollView.setOnTouchListener(new c1(cOUIMaxHeightScrollView, 6));
        } else {
            e2.a.c("COUIAlertDialogBuilder", "alert_title_scroll_view is error; Need to check whether the application has a layout that covers the coui's");
        }
        G();
        return jVarA;
    }

    public final void F(Configuration configuration) {
        if (o(configuration)) {
            this.K = true;
            this.c.getWindow().setGravity(17);
            this.c.getWindow().setWindowAnimations(Y);
        } else {
            this.K = false;
            this.c.getWindow().setGravity(this.f13482i);
            this.c.getWindow().setWindowAnimations(this.f13483j);
        }
    }

    /* JADX WARN: Code duplicated, block: B:117:0x01f7  */
    public final void G() {
        androidx.appcompat.app.j jVar;
        androidx.appcompat.app.j jVar2 = this.c;
        if (jVar2 == null) {
            return;
        }
        Window window = jVar2.getWindow();
        boolean z10 = this.I;
        androidx.appcompat.app.e eVar = (androidx.appcompat.app.e) this.f477b;
        if (!z10 && !this.x) {
            View viewFindViewById = window.findViewById(R$id.title_template);
            if (viewFindViewById == null || !(viewFindViewById instanceof LinearLayout)) {
                e2.a.c("COUIAlertDialogBuilder", "title_template is error; Need to check whether the application has a layout that covers the coui's");
            } else {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewFindViewById.getLayoutParams();
                layoutParams.topMargin = eVar.f399a.getResources().getDimensionPixelOffset(com.support.dialog.R$dimen.coui_no_message_alert_dialog_title_margin_top);
                layoutParams.bottomMargin = eVar.f399a.getResources().getDimensionPixelOffset(com.support.dialog.R$dimen.coui_no_message_alert_dialog_title_margin_bottom);
                viewFindViewById.setLayoutParams(layoutParams);
                View viewFindViewById2 = window.findViewById(R$id.alert_title_scroll_view);
                if (viewFindViewById2 == null || !(viewFindViewById2 instanceof COUIMaxHeightScrollView)) {
                    e2.a.c("COUIAlertDialogBuilder", "alert_title_scroll_view is error; Need to check whether the application has a layout that covers the coui's");
                } else {
                    ((COUIMaxHeightScrollView) viewFindViewById2).setFillViewport(true);
                }
                View viewFindViewById3 = window.findViewById(R$id.alertTitle);
                if (viewFindViewById3 != null) {
                    ViewGroup.LayoutParams layoutParams2 = viewFindViewById3.getLayoutParams();
                    layoutParams2.height = -1;
                    viewFindViewById3.setLayoutParams(layoutParams2);
                }
            }
        }
        androidx.appcompat.app.j jVar3 = this.c;
        boolean z11 = this.R;
        if (jVar3 != null) {
            int i9 = R$id.scrollView;
            View viewFindViewById4 = jVar3.findViewById(i9);
            View viewFindViewById5 = this.c.getWindow().findViewById(R$id.parentPanel);
            if (viewFindViewById5 instanceof COUIAlertDialogMaxLinearLayout) {
                COUIAlertDialogMaxLinearLayout cOUIAlertDialogMaxLinearLayout = (COUIAlertDialogMaxLinearLayout) viewFindViewById5;
                cOUIAlertDialogMaxLinearLayout.setHasLoading(this.x);
                cOUIAlertDialogMaxLinearLayout.setIsTiny(this.I);
                cOUIAlertDialogMaxLinearLayout.setSupportDynamicMarginTop(this.T);
                cOUIAlertDialogMaxLinearLayout.setCustomDialogPaddingBottom(0);
                if (!this.I && !this.x && this.f13489v && viewFindViewById4 != null) {
                    if (this.f13488u && this.f13491y) {
                        viewFindViewById4.setPadding(viewFindViewById4.getPaddingLeft(), 0, viewFindViewById4.getPaddingRight(), eVar.f399a.getResources().getDimensionPixelOffset(com.support.dialog.R$dimen.coui_alert_dialog_scroll_padding_bottom_message_has_title_in_assignment));
                    }
                    if (!this.I && !this.f13491y) {
                        cOUIAlertDialogMaxLinearLayout.setNeedSetPaddingLayoutId(i9);
                    }
                }
                cOUIAlertDialogMaxLinearLayout.setHasMessageMerge(z11);
            } else {
                e2.a.c("COUIAlertDialogBuilder", "parentPanel is error; Need to check whether the application has a layout that covers the coui's");
            }
        }
        Window window2 = this.c.getWindow();
        if (this.A) {
            View viewFindViewById6 = window2.findViewById(R$id.customPanel);
            if (viewFindViewById6 != null) {
                viewFindViewById6.setVisibility(0);
            }
            View viewFindViewById7 = window2.findViewById(R$id.custom);
            if (viewFindViewById7 != null) {
                viewFindViewById7.setVisibility(0);
            }
        }
        Window window3 = this.c.getWindow();
        int i10 = R$id.listPanel;
        View viewFindViewById8 = window3.findViewById(i10);
        if (viewFindViewById8 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) viewFindViewById8;
            androidx.appcompat.app.j jVar4 = this.c;
            AlertController$RecycleListView alertController$RecycleListView = jVar4 != null ? jVar4.f480e.f454f : null;
            if (alertController$RecycleListView != null) {
                alertController$RecycleListView.setScrollIndicators(0);
            }
            boolean z12 = (viewGroup == null || alertController$RecycleListView == null) ? false : true;
            if (z12) {
                if (alertController$RecycleListView.getParent() != null && (alertController$RecycleListView.getParent() instanceof ViewGroup)) {
                    ((ViewGroup) alertController$RecycleListView.getParent()).removeView(alertController$RecycleListView);
                }
                viewGroup.addView(alertController$RecycleListView, new ViewGroup.LayoutParams(-1, -1));
            }
            ViewGroup viewGroup2 = (ViewGroup) window3.findViewById(R$id.scrollView);
            if (viewGroup2 != null) {
                viewGroup2.setScrollIndicators(0);
                if (this.f13487t && z12) {
                    ViewGroup.LayoutParams layoutParams3 = viewGroup2.getLayoutParams();
                    if (layoutParams3 instanceof LinearLayout.LayoutParams) {
                        layoutParams3.height = 0;
                        ((LinearLayout.LayoutParams) layoutParams3).weight = 1;
                        viewGroup2.setLayoutParams(layoutParams3);
                    }
                    if (viewGroup != null) {
                        ViewGroup.LayoutParams layoutParams4 = viewGroup.getLayoutParams();
                        if (layoutParams4 instanceof LinearLayout.LayoutParams) {
                            layoutParams4.height = 0;
                            ((LinearLayout.LayoutParams) layoutParams4).weight = 1;
                            viewGroup.setLayoutParams(layoutParams4);
                        }
                    }
                }
                if (viewGroup2 instanceof COUIMaxHeightNestedScrollView) {
                    ContextThemeWrapper contextThemeWrapper = eVar.f399a;
                    boolean z13 = w.A(contextThemeWrapper) && Settings.Global.getInt(contextThemeWrapper.getContentResolver(), "oplus_system_folding_mode", 0) == 0;
                    if (this.f13490w && !z13) {
                        ((COUIMaxHeightNestedScrollView) viewGroup2).setMaxHeight(eVar.f399a.getResources().getDimensionPixelOffset(com.support.dialog.R$dimen.coui_alert_dialog_builder_content_max_height_with_adapter));
                    }
                    if (window3.getAttributes().gravity == 80 && this.f13489v && (this.x || this.I)) {
                        ((COUIMaxHeightNestedScrollView) viewGroup2).setConfigChangeListener(new a8.d(this, 19, viewGroup2, false));
                    }
                } else {
                    e2.a.c("COUIAlertDialogBuilder", "scrollView isn't instanceof COUIMaxHeightNestedScrollView; Need to check whether the application has a layout that covers the coui's");
                }
                if (this.f13490w) {
                    viewGroup.setPaddingRelative(viewGroup.getPaddingStart(), viewGroup.getPaddingTop(), viewGroup.getPaddingEnd(), eVar.f399a.getResources().getDimensionPixelSize(com.support.dialog.R$dimen.alert_dialog_list_item_padding_bottom));
                }
            } else if (this.f13490w) {
                viewGroup.setPaddingRelative(viewGroup.getPaddingStart(), viewGroup.getPaddingTop(), viewGroup.getPaddingEnd(), eVar.f399a.getResources().getDimensionPixelSize(com.support.dialog.R$dimen.alert_dialog_list_item_padding_bottom));
            }
        } else {
            e2.a.c("COUIAlertDialogBuilder", "listPanel is error; Need to check whether the application has a layout that covers the coui's");
        }
        Window window4 = this.c.getWindow();
        if (!this.I && !this.x) {
            View viewFindViewById9 = window4.findViewById(R$id.scrollView);
            View viewFindViewById10 = window4.findViewById(i10);
            View viewFindViewById11 = window4.findViewById(R$id.topPanel);
            boolean z14 = (viewFindViewById10 instanceof ViewGroup) && ((ViewGroup) viewFindViewById10).getChildCount() > 0;
            Resources resources = eVar.f399a.getResources();
            int dimensionPixelOffset = resources.getDimensionPixelOffset(com.support.dialog.R$dimen.coui_alert_dialog_scroll_padding_bottom_message);
            int dimensionPixelOffset2 = resources.getDimensionPixelOffset(com.support.dialog.R$dimen.coui_alert_dialog_scroll_padding_bottom_message_has_title_in_assignment);
            boolean z15 = this.f13489v;
            if (!z15 || z14 || this.A) {
                if (z15 && (z14 || this.A)) {
                    if (viewFindViewById9 != null) {
                        viewFindViewById9.setPadding(viewFindViewById9.getPaddingLeft(), 0, viewFindViewById9.getPaddingRight(), dimensionPixelOffset2);
                    }
                    if (z14) {
                        viewFindViewById10.setPadding(0, 0, 0, dimensionPixelOffset);
                    }
                }
            } else if (viewFindViewById9 != null) {
                viewFindViewById9.setPadding(viewFindViewById9.getPaddingLeft(), 0, viewFindViewById9.getPaddingRight(), dimensionPixelOffset);
            }
            if (!this.f13489v && !this.A && !this.f13490w && viewFindViewById11 != null) {
                ViewGroup.LayoutParams layoutParams5 = viewFindViewById11.getLayoutParams();
                if (layoutParams5 instanceof ViewGroup.MarginLayoutParams) {
                    ((ViewGroup.MarginLayoutParams) layoutParams5).bottomMargin = dimensionPixelOffset;
                }
            }
        }
        Window window5 = this.c.getWindow();
        if (this.f13484p > 0) {
            View viewFindViewById12 = window5.findViewById(R$id.parentPanel);
            if (viewFindViewById12 instanceof COUIAlertDialogMaxLinearLayout) {
                ((COUIAlertDialogMaxLinearLayout) viewFindViewById12).setMaxWidth(this.f13484p);
            } else if (viewFindViewById12 instanceof COUIAlertDialogMaxScrollView) {
                ((COUIAlertDialogMaxScrollView) viewFindViewById12).setMaxWidth(this.f13484p);
            } else {
                e2.a.c("COUIAlertDialogBuilder", "parentPanel is error; Need to check whether the application has a layout that covers the coui's");
            }
        }
        Window window6 = this.c.getWindow();
        if (this.f13485r > 0) {
            View viewFindViewById13 = window6.findViewById(R$id.parentPanel);
            if (viewFindViewById13 instanceof COUIAlertDialogMaxLinearLayout) {
                ((COUIAlertDialogMaxLinearLayout) viewFindViewById13).setMaxHeight(this.f13485r);
            } else if (viewFindViewById13 instanceof COUIAlertDialogMaxScrollView) {
                ((COUIAlertDialogMaxScrollView) viewFindViewById13).setMaxHeight(this.f13485r);
            } else {
                e2.a.c("COUIAlertDialogBuilder", "parentPanel is error; Need to check whether the application has a layout that covers the coui's");
            }
        }
        Window window7 = this.c.getWindow();
        int i11 = R$id.buttonPanel;
        View viewFindViewById14 = window7.findViewById(i11);
        boolean z16 = this.f13488u || this.f13489v || this.A || this.f13490w;
        if (this.I) {
            if (viewFindViewById14 != null && !z16) {
                viewFindViewById14.setPadding(viewFindViewById14.getPaddingLeft(), eVar.f399a.getResources().getDimensionPixelOffset(com.support.dialog.R$dimen.coui_tiny_dialog_btn_bar_padding_vertical), viewFindViewById14.getPaddingRight(), viewFindViewById14.getPaddingBottom());
            }
        } else if (viewFindViewById14 instanceof COUIButtonBarLayout) {
            COUIButtonBarLayout cOUIButtonBarLayout = (COUIButtonBarLayout) viewFindViewById14;
            cOUIButtonBarLayout.setRecommendButtonId(this.N);
            cOUIButtonBarLayout.setRecommendButtonType(this.O);
            cOUIButtonBarLayout.setDynamicLayout(this.H);
            cOUIButtonBarLayout.setShowDividerWhenHasItems(false);
        } else {
            e2.a.c("COUIAlertDialogBuilder", "buttonPanel is error; Need to check whether the application has a layout that covers the coui's");
        }
        Window window8 = this.c.getWindow();
        int i12 = R$id.parentPanel;
        View viewFindViewById15 = window8.findViewById(i12);
        if (viewFindViewById15 instanceof COUIAlertDialogMaxLinearLayout) {
            ((COUIAlertDialogMaxLinearLayout) viewFindViewById15).setHasMessageMerge(z11);
        }
        if (!this.f13481h) {
            this.f13481h = true;
            this.c.getWindow().getDecorView().addOnAttachStateChangeListener(new c(this, 1));
        }
        D(this.c.getWindow());
        if (!this.f13480g) {
            this.f13480g = true;
            this.c.getWindow().getDecorView().addOnAttachStateChangeListener(new c(this, 0));
        }
        if (this.O != COUIButton.ButtonType.AI_PAYMENT || (jVar = this.c) == null) {
            return;
        }
        View viewFindViewById16 = jVar.getWindow().findViewById(i12);
        if (viewFindViewById16 instanceof COUIAlertDialogMaxLinearLayout) {
            ((COUIAlertDialogMaxLinearLayout) viewFindViewById16).setAiPaymentTextStyleEnabled(true);
        }
        View viewFindViewById17 = this.c.getWindow().findViewById(i11);
        if (viewFindViewById17 instanceof COUIButtonBarLayout) {
            viewFindViewById17.requestLayout();
        }
    }

    @Override // androidx.appcompat.app.i
    public final androidx.appcompat.app.j a() {
        int i9;
        if (!this.A && (i9 = this.f13486s) != 0) {
            this.A = true;
            androidx.appcompat.app.e eVar = (androidx.appcompat.app.e) this.f477b;
            eVar.f417u = null;
            eVar.f416t = i9;
        }
        x1.b bVar = this.f13492z;
        if (bVar != null) {
            bVar.f13551e = (this.f13488u || this.f13489v) ? false : true;
            bVar.f13552f = (this.A || this.D) ? false : true;
        }
        this.c = super.a();
        if (s4.a.g(30, 16)) {
            this.c.getWindow().getAttributes();
        }
        Window window = this.c.getWindow();
        View view = this.E;
        if (view == null && this.F == null) {
            Configuration configuration = this.M;
            if (configuration == null) {
                configuration = window.getContext().getResources().getConfiguration();
            }
            F(configuration);
        } else {
            Point point = this.F;
            Point point2 = this.G;
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -2;
            window.setAttributes(attributes);
            window.clearFlags(2);
            window.setGravity(51);
            window.setWindowAnimations(R$style.Animation_COUI_DialogListWindow);
            window.getDecorView().getViewTreeObserver().addOnGlobalLayoutListener(new g(window, new jc.i(window, point, view, point2)));
            window.getDecorView().setVisibility(4);
        }
        window.getDecorView().setOnTouchListener(new c1(this.c));
        WindowManager.LayoutParams attributes2 = window.getAttributes();
        int i10 = this.C;
        if (i10 > 0) {
            attributes2.type = i10;
        }
        window.setAttributes(attributes2);
        D(window);
        return this.c;
    }

    @Override // androidx.appcompat.app.i
    public final void i(View view) {
        this.A = true;
        this.B = view;
        super.i(view);
    }

    public final androidx.appcompat.app.j m(View view, Point point) {
        int i9 = point.x;
        int i10 = point.y;
        if (!COUIResponsiveUtils.isSmallScreenDp(((androidx.appcompat.app.e) this.f477b).f399a.getResources().getConfiguration().screenWidthDp)) {
            this.E = view;
            if (i9 != 0 || i10 != 0) {
                Point point2 = new Point();
                this.F = point2;
                point2.set(i9, i10);
            }
        }
        return a();
    }

    public final void n() {
        TypedArray typedArrayObtainStyledAttributes = ((androidx.appcompat.app.e) this.f477b).f399a.obtainStyledAttributes(null, R$styleable.COUIAlertDialogBuilder, W, X);
        this.f13482i = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIAlertDialogBuilder_android_gravity, 17);
        this.f13483j = typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUIAlertDialogBuilder_windowAnimStyle, Y);
        this.f13484p = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUIAlertDialogBuilder_contentMaxWidth, 0);
        this.f13485r = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUIAlertDialogBuilder_contentMaxHeight, 0);
        this.f13486s = typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUIAlertDialogBuilder_customContentLayout, 0);
        this.f13487t = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIAlertDialogBuilder_isNeedToAdaptMessageAndList, false);
        this.I = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIAlertDialogBuilder_isTinyDialog, false);
        this.x = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIAlertDialogBuilder_hasLoading, false);
        this.f13491y = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIAlertDialogBuilder_isAssignMentLayout, false);
        this.L = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIAlertDialogBuilder_isForceCenterStyleInLargeScreen, false);
        typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIAlertDialogBuilder_isCustomStyle, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final boolean o(Configuration configuration) {
        return COUIResponsiveUtils.isLargePadWindow(((androidx.appcompat.app.e) this.f477b).f399a, configuration.screenWidthDp, configuration.screenHeightDp) && this.L;
    }

    public final void p(BaseAdapter baseAdapter, DialogInterface.OnClickListener onClickListener) {
        this.f13490w = baseAdapter != null;
        if (baseAdapter instanceof x1.b) {
            this.f13492z = (x1.b) baseAdapter;
        }
        androidx.appcompat.app.e eVar = (androidx.appcompat.app.e) this.f477b;
        eVar.f414r = baseAdapter;
        eVar.f415s = onClickListener;
    }

    public final void q(boolean z10) {
        r(z10, b3.d.f2616a);
    }

    public final void r(boolean z10, AnimLevel animLevel) {
        this.S.d(z10, animLevel);
    }

    public final void s(int i9) {
        androidx.appcompat.app.e eVar = (androidx.appcompat.app.e) this.f477b;
        this.f13489v = !TextUtils.isEmpty(eVar.f399a.getString(i9));
        eVar.f403g = eVar.f399a.getText(i9);
    }

    public final void t(CharSequence charSequence) {
        this.f13489v = !TextUtils.isEmpty(charSequence);
        ((androidx.appcompat.app.e) this.f477b).f403g = charSequence;
    }

    @Override // androidx.appcompat.app.i
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public final void f(String str, DialogInterface.OnClickListener onClickListener) {
        super.f(str, onClickListener);
        this.D = true;
    }

    public final void v(int i9, DialogInterface.OnClickListener onClickListener) {
        super.e(i9, onClickListener);
        this.D = true;
    }

    public final void w(int i9, DialogInterface.OnClickListener onClickListener) {
        super.e(i9, onClickListener);
        this.D = true;
    }

    public final void x(int i9, DialogInterface.OnClickListener onClickListener, boolean z10) {
        androidx.appcompat.app.e eVar = (androidx.appcompat.app.e) this.f477b;
        eVar.f408l = eVar.f399a.getText(i9);
        eVar.f409m = onClickListener;
        this.D = true;
        if (z10) {
            this.N = R.id.button3;
        }
    }

    public final void y(int i9, DialogInterface.OnClickListener onClickListener, boolean z10) {
        super.g(i9, onClickListener);
        this.D = true;
        if (z10) {
            this.N = R.id.button1;
        }
    }

    @Override // androidx.appcompat.app.i
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public final void h(String str, DialogInterface.OnClickListener onClickListener) {
        super.h(str, onClickListener);
        this.D = true;
    }

    public e(BaseActivity baseActivity, int i9, int i10) {
        super(new ContextThemeWrapper(new ContextThemeWrapper(baseActivity, i9), i10));
        this.f13480g = false;
        this.f13481h = false;
        this.f13488u = false;
        this.f13489v = false;
        this.f13490w = false;
        this.x = false;
        this.f13491y = false;
        this.f13492z = null;
        this.A = false;
        this.C = 0;
        this.D = false;
        this.E = null;
        this.F = null;
        this.G = null;
        this.H = true;
        this.I = false;
        this.J = true;
        this.L = false;
        this.N = -1;
        this.O = COUIButton.ButtonType.PRIMARY;
        this.R = true;
        this.T = true;
        this.V = new d(this);
        n();
        this.S = new b3.a(baseActivity);
        this.U = new f(baseActivity);
    }
}
