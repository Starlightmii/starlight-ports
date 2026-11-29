package p4;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import androidx.appcompat.R$attr;
import androidx.appcompat.app.AlertController$RecycleListView;
import com.coui.appcompat.buttonBar.COUIButtonBarLayout;
import com.coui.appcompat.dialog.widget.COUIAlertDialogMaxLinearLayout;
import com.coui.appcompat.dialog.widget.COUIAlertDialogMaxScrollView;
import com.coui.appcompat.dialog.widget.COUIMaxHeightNestedScrollView;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.statement.COUIMaxHeightScrollView;
import com.oplus.cota.R;
import com.support.appcompat.R$color;
import com.support.appcompat.R$dimen;
import com.support.appcompat.R$integer;
import com.support.dialog.R$id;
import com.support.dialog.R$style;
import com.support.dialog.R$styleable;
import r8.y;

/* JADX INFO: loaded from: classes.dex */
public final class e extends androidx.appcompat.app.l {
    public static final int G = R$attr.alertDialogStyle;
    public static final int H = R$style.AlertDialogBuildStyle;
    public static final int I = R$style.Animation_COUI_Dialog_Alpha;
    public int A;
    public int B;
    public int C;
    public boolean D;
    public v5.c E;
    public d F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.appcompat.app.m f8135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f8136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f8137c;
    public AccessibilityManager d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8138e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8139f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8140g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8141h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8142i;
    public boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence[] f8143k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public DialogInterface.OnClickListener f8144l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f8145m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f8146n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f8147o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f8148p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f8149q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f8150r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f8151s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f8152t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f8153u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f8154v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f8155w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f8156x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f8157y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Configuration f8158z;

    public e(Context context, int i7) {
        super(new ContextThemeWrapper(new ContextThemeWrapper(context, 2131886957), i7));
        this.f8145m = false;
        this.f8146n = false;
        this.f8147o = false;
        this.f8148p = false;
        this.f8149q = false;
        this.f8150r = false;
        this.f8151s = 0;
        this.f8152t = false;
        this.f8153u = true;
        this.f8154v = false;
        this.f8155w = true;
        this.f8157y = false;
        this.A = -1;
        this.D = true;
        this.F = new d(this);
        c();
        d(context);
    }

    public static void a(e eVar, androidx.appcompat.app.m mVar) {
        AccessibilityManager accessibilityManager;
        eVar.getClass();
        if (mVar != null && mVar.isShowing() && (accessibilityManager = eVar.d) != null && accessibilityManager.isEnabled() && eVar.d.isTouchExplorationEnabled()) {
            mVar.setCanceledOnTouchOutside(false);
        }
    }

    public static void b(e eVar, View view) {
        float f2;
        eVar.getClass();
        if (!view.isHardwareAccelerated()) {
            w4.a.b("COUIAlertDialogBuilder", "Hardware accelerate is disabled! Set background blur failed.");
            return;
        }
        if (eVar.E.d) {
            View viewFindViewById = eVar.f8135a.getWindow().findViewById(R$id.rootView);
            View viewFindViewById2 = eVar.f8135a.getWindow().findViewById(R$id.parentPanel);
            View viewFindViewById3 = eVar.f8135a.getWindow().findViewById(R$id.buttonPanel);
            v5.c cVar = eVar.E;
            cVar.f9823c = viewFindViewById;
            cVar.f9822b = view;
            if (viewFindViewById2 instanceof COUIAlertDialogMaxLinearLayout) {
                ((COUIAlertDialogMaxLinearLayout) viewFindViewById2).setBlurBackgroundWindow(cVar.d);
            } else {
                w4.a.b("COUIAlertDialogBuilder", "operateBlur: parentPanel is not COUIAlertDialogMaxLinearLayout");
            }
            if (viewFindViewById3 instanceof COUIButtonBarLayout) {
                ((COUIButtonBarLayout) viewFindViewById3).setBlurBackgroundWindow(eVar.E.d);
            } else {
                w4.a.b("COUIAlertDialogBuilder", "operateBlur: buttonPanel is not COUIButtonBarLayout");
            }
            if (pa.d.l() > 37) {
                f2 = eVar.getContext().getResources().getDimensionPixelOffset(eVar.f8148p ? R$dimen.coui_round_corner_m_radius_large_16_1 : R$dimen.coui_round_corner_xxxxl_radius_large_16_1);
                eVar.E.f9832n = eVar.getContext().getResources().getFloat(R$dimen.weight_16_1_large);
            } else {
                f2 = x1.j.f(eVar.getContext(), eVar.f8148p ? com.support.appcompat.R$attr.couiRoundCornerMRadius : com.support.appcompat.R$attr.couiRoundCornerXXXXLRadius);
                eVar.E.f9832n = x1.j.g(eVar.getContext(), eVar.f8148p ? com.support.appcompat.R$attr.couiRoundCornerMWeight : com.support.appcompat.R$attr.couiRoundCornerXXXXLWeight);
            }
            if (eVar.f8154v) {
                v5.c cVar2 = eVar.E;
                cVar2.f9828i = f2;
                cVar2.j = f2;
                cVar2.f9829k = 0.0f;
                cVar2.f9830l = 0.0f;
            } else {
                v5.c cVar3 = eVar.E;
                cVar3.f9828i = f2;
                cVar3.j = f2;
                cVar3.f9829k = f2;
                cVar3.f9830l = f2;
            }
            eVar.E.f9831m = eVar.getContext().getResources().getInteger(R$integer.coui_dialog_blur_radius);
            v5.c cVar4 = eVar.E;
            cVar4.f9841w = 4;
            cVar4.a();
        }
    }

    public final void c() {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, R$styleable.COUIAlertDialogBuilder, G, H);
        this.f8138e = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIAlertDialogBuilder_android_gravity, 17);
        this.f8139f = typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUIAlertDialogBuilder_windowAnimStyle, I);
        this.f8140g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUIAlertDialogBuilder_contentMaxWidth, 0);
        this.f8141h = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUIAlertDialogBuilder_contentMaxHeight, 0);
        this.f8142i = typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUIAlertDialogBuilder_customContentLayout, 0);
        this.j = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIAlertDialogBuilder_isNeedToAdaptMessageAndList, false);
        this.f8154v = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIAlertDialogBuilder_isTinyDialog, false);
        this.f8148p = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIAlertDialogBuilder_hasLoading, false);
        this.f8149q = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIAlertDialogBuilder_isAssignMentLayout, false);
        this.f8157y = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIAlertDialogBuilder_isForceCenterStyleInLargeScreen, false);
        typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIAlertDialogBuilder_isCustomStyle, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.appcompat.app.l
    public final androidx.appcompat.app.m create() {
        CharSequence[] charSequenceArr;
        int i7;
        if (!this.f8150r && (i7 = this.f8142i) != 0) {
            setView(i7);
        }
        if (!this.f8147o && (charSequenceArr = this.f8143k) != null && charSequenceArr.length > 0) {
            Context context = getContext();
            boolean z10 = false;
            boolean z11 = (this.f8145m || this.f8146n) ? false : true;
            if (!this.f8150r && !this.f8152t) {
                z10 = true;
            }
            CharSequence[] charSequenceArr2 = this.f8143k;
            q4.b bVar = new q4.b();
            bVar.f8419a = z11;
            bVar.f8420b = z10;
            bVar.f8421c = context;
            bVar.d = charSequenceArr2;
            DialogInterface.OnClickListener onClickListener = this.f8144l;
            this.f8147o = true;
            super.setAdapter(bVar, onClickListener);
        }
        this.f8135a = super.create();
        if (pa.d.a(30, 16)) {
            this.f8135a.getWindow().getAttributes();
        }
        Window window = this.f8135a.getWindow();
        Configuration configuration = this.f8158z;
        if (configuration == null) {
            configuration = window.getContext().getResources().getConfiguration();
        }
        r(configuration);
        window.getDecorView().setOnTouchListener(new b6.a(this.f8135a));
        WindowManager.LayoutParams attributes = window.getAttributes();
        int i10 = this.f8151s;
        if (i10 > 0) {
            attributes.type = i10;
        }
        window.setAttributes(attributes);
        q(window);
        return this.f8135a;
    }

    public final void d(Context context) {
        v5.c cVar = new v5.c(context);
        this.E = cVar;
        cVar.f9835q = v5.f.b(getContext().getColor(R$color.coui_dialog_list_mix_blur_light));
        this.E.f9836r = v5.f.b(getContext().getColor(R$color.coui_dialog_list_mix_blur_dark));
        this.E.f9833o = v5.f.b(getContext().getColor(R$color.coui_dialog_list_blend_blur_light));
        this.E.f9834p = v5.f.b(getContext().getColor(R$color.coui_dialog_list_blend_blur_dark));
    }

    public final void e(boolean z10) {
        this.E.g(z10, v5.a.MID_END);
    }

    public final void f(int i7) {
        this.f8146n = !TextUtils.isEmpty(getContext().getString(i7));
        super.setMessage(i7);
    }

    public final void g(CharSequence charSequence) {
        this.f8146n = !TextUtils.isEmpty(charSequence);
        super.setMessage(charSequence);
    }

    public final void h(int i7, DialogInterface.OnClickListener onClickListener) {
        super.setNegativeButton(i7, onClickListener);
        this.f8152t = true;
    }

    public final void i(DialogInterface.OnClickListener onClickListener) {
        super.setNegativeButton(R.string.cancel, onClickListener);
        this.f8152t = true;
        this.A = android.R.id.button2;
    }

    public final void j(String str, DialogInterface.OnClickListener onClickListener, boolean z10) {
        super.setNegativeButton(str, onClickListener);
        this.f8152t = true;
        if (z10) {
            this.A = android.R.id.button2;
        }
    }

    public final void k(int i7, DialogInterface.OnClickListener onClickListener) {
        super.setNeutralButton(i7, onClickListener);
        this.f8152t = true;
    }

    public final void l(String str, DialogInterface.OnClickListener onClickListener) {
        super.setNeutralButton(str, onClickListener);
        this.f8152t = true;
        this.A = android.R.id.button3;
    }

    public final void m(int i7, DialogInterface.OnClickListener onClickListener) {
        super.setPositiveButton(i7, onClickListener);
        this.f8152t = true;
        this.A = android.R.id.button1;
    }

    public final void n(String str, DialogInterface.OnClickListener onClickListener, boolean z10) {
        super.setPositiveButton(str, onClickListener);
        this.f8152t = true;
        if (z10) {
            this.A = android.R.id.button1;
        }
    }

    public final void o(int i7) {
        this.f8145m = !TextUtils.isEmpty(getContext().getString(i7));
        setTitle(i7);
    }

    public final void p(CharSequence charSequence) {
        this.f8145m = !TextUtils.isEmpty(charSequence);
        super.setTitle(charSequence);
    }

    public final void q(Window window) {
        int iMin;
        WindowManager.LayoutParams attributes = window.getAttributes();
        Configuration configuration = this.f8158z;
        if (configuration == null) {
            configuration = window.getContext().getResources().getConfiguration();
        }
        int i7 = configuration.screenLayout;
        if ((i7 & 48) == 32 || (i7 & 15) == 1) {
            iMin = -1;
        } else {
            Context context = getContext();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            iMin = Math.min(displayMetrics.widthPixels, this.f8140g);
        }
        attributes.width = iMin;
        window.setAttributes(attributes);
    }

    public final void r(Configuration configuration) {
        if (COUIResponsiveUtils.isLargePadWindow(getContext(), configuration.screenWidthDp, configuration.screenHeightDp) && this.f8157y) {
            this.f8156x = true;
            this.f8135a.getWindow().setGravity(17);
            this.f8135a.getWindow().setWindowAnimations(I);
        } else {
            this.f8156x = false;
            this.f8135a.getWindow().setGravity(this.f8138e);
            this.f8135a.getWindow().setWindowAnimations(this.f8139f);
        }
    }

    public final void s() {
        androidx.appcompat.app.m mVar = this.f8135a;
        if (mVar == null) {
            return;
        }
        Window window = mVar.getWindow();
        if (!this.f8154v && !this.f8148p) {
            View viewFindViewById = window.findViewById(R$id.title_template);
            if (viewFindViewById == null || !(viewFindViewById instanceof LinearLayout)) {
                w4.a.b("COUIAlertDialogBuilder", "title_template is error; Need to check whether the application has a layout that covers the coui's");
            } else {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewFindViewById.getLayoutParams();
                Resources resources = getContext().getResources();
                int i7 = com.support.dialog.R$dimen.coui_no_message_alert_dialog_title_margin_top;
                layoutParams.topMargin = resources.getDimensionPixelOffset(i7);
                Resources resources2 = getContext().getResources();
                int i10 = com.support.dialog.R$dimen.coui_no_message_alert_dialog_title_margin_bottom;
                layoutParams.bottomMargin = resources2.getDimensionPixelOffset(i10);
                viewFindViewById.setLayoutParams(layoutParams);
                View viewFindViewById2 = window.findViewById(R$id.alert_title_scroll_view);
                if (viewFindViewById2 == null || !(viewFindViewById2 instanceof COUIMaxHeightScrollView)) {
                    w4.a.b("COUIAlertDialogBuilder", "alert_title_scroll_view is error; Need to check whether the application has a layout that covers the coui's");
                } else {
                    COUIMaxHeightScrollView cOUIMaxHeightScrollView = (COUIMaxHeightScrollView) viewFindViewById2;
                    cOUIMaxHeightScrollView.setMinHeight((window.getContext().getResources().getDimensionPixelOffset(com.support.dialog.R$dimen.coui_alert_dialog_builder_title_scroll_min_height) - getContext().getResources().getDimensionPixelOffset(i7)) - getContext().getResources().getDimensionPixelOffset(i10));
                    cOUIMaxHeightScrollView.setFillViewport(true);
                    View viewFindViewById3 = window.findViewById(R$id.parentPanel);
                    if (viewFindViewById3 instanceof COUIAlertDialogMaxLinearLayout) {
                        ((COUIAlertDialogMaxLinearLayout) viewFindViewById3).setNeedReMeasureLayoutId(cOUIMaxHeightScrollView.getId());
                    } else {
                        w4.a.b("COUIAlertDialogBuilder", "parentPanelView is error; Need to check whether the application has a layout that covers the coui's");
                    }
                }
                View viewFindViewById4 = window.findViewById(R$id.alertTitle);
                if (viewFindViewById4 != null) {
                    ViewGroup.LayoutParams layoutParams2 = viewFindViewById4.getLayoutParams();
                    layoutParams2.height = -1;
                    viewFindViewById4.setLayoutParams(layoutParams2);
                }
            }
        }
        androidx.appcompat.app.m mVar2 = this.f8135a;
        boolean z10 = this.D;
        if (mVar2 != null) {
            int i11 = R$id.scrollView;
            View viewFindViewById5 = mVar2.findViewById(i11);
            View viewFindViewById6 = this.f8135a.getWindow().findViewById(R$id.parentPanel);
            if (viewFindViewById6 instanceof COUIAlertDialogMaxLinearLayout) {
                COUIAlertDialogMaxLinearLayout cOUIAlertDialogMaxLinearLayout = (COUIAlertDialogMaxLinearLayout) viewFindViewById6;
                cOUIAlertDialogMaxLinearLayout.setHasLoading(this.f8148p);
                cOUIAlertDialogMaxLinearLayout.setIsTiny(this.f8154v);
                cOUIAlertDialogMaxLinearLayout.setSupportDynamicMarginTop(false);
                cOUIAlertDialogMaxLinearLayout.setCustomDialogPaddingBottom(0);
                if (!this.f8154v && !this.f8148p && this.f8146n && viewFindViewById5 != null) {
                    if (this.f8145m && this.f8149q) {
                        viewFindViewById5.setPadding(viewFindViewById5.getPaddingLeft(), 0, viewFindViewById5.getPaddingRight(), getContext().getResources().getDimensionPixelOffset(com.support.dialog.R$dimen.coui_alert_dialog_scroll_padding_bottom_message_has_title_in_assignment));
                    }
                    if (!this.f8154v && !this.f8149q) {
                        cOUIAlertDialogMaxLinearLayout.setNeedSetPaddingLayoutId(i11);
                    }
                }
                cOUIAlertDialogMaxLinearLayout.setHasMessageMerge(z10);
            } else {
                w4.a.b("COUIAlertDialogBuilder", "parentPanel is error; Need to check whether the application has a layout that covers the coui's");
            }
        }
        Window window2 = this.f8135a.getWindow();
        if (this.f8150r) {
            View viewFindViewById7 = window2.findViewById(R$id.customPanel);
            if (viewFindViewById7 != null) {
                viewFindViewById7.setVisibility(0);
            }
            View viewFindViewById8 = window2.findViewById(R$id.custom);
            if (viewFindViewById8 != null) {
                viewFindViewById8.setVisibility(0);
            }
        }
        Window window3 = this.f8135a.getWindow();
        int i12 = R$id.listPanel;
        View viewFindViewById9 = window3.findViewById(i12);
        if (viewFindViewById9 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) viewFindViewById9;
            androidx.appcompat.app.m mVar3 = this.f8135a;
            AlertController$RecycleListView alertController$RecycleListView = mVar3 != null ? mVar3.f400a.f355g : null;
            if (alertController$RecycleListView != null) {
                alertController$RecycleListView.setScrollIndicators(0);
            }
            boolean z11 = (viewGroup == null || alertController$RecycleListView == null) ? false : true;
            if (z11) {
                if (alertController$RecycleListView.getParent() != null && (alertController$RecycleListView.getParent() instanceof ViewGroup)) {
                    ((ViewGroup) alertController$RecycleListView.getParent()).removeView(alertController$RecycleListView);
                }
                viewGroup.addView(alertController$RecycleListView, new ViewGroup.LayoutParams(-1, -1));
            }
            ViewGroup viewGroup2 = (ViewGroup) window3.findViewById(R$id.scrollView);
            if (viewGroup2 != null) {
                viewGroup2.setScrollIndicators(0);
                if (this.j && z11) {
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
                    Context context = getContext();
                    boolean z12 = ra.i.d(context) && Settings.Global.getInt(context.getContentResolver(), "oplus_system_folding_mode", 0) == 0;
                    if (this.f8147o && !z12) {
                        ((COUIMaxHeightNestedScrollView) viewGroup2).setMaxHeight(getContext().getResources().getDimensionPixelOffset(com.support.dialog.R$dimen.coui_alert_dialog_builder_content_max_height_with_adapter));
                    }
                    if (window3.getAttributes().gravity == 80 && this.f8146n && (this.f8148p || this.f8154v)) {
                        ((COUIMaxHeightNestedScrollView) viewGroup2).setConfigChangeListener(new y(11, this, viewGroup2));
                    }
                } else {
                    w4.a.b("COUIAlertDialogBuilder", "scrollView isn't instanceof COUIMaxHeightNestedScrollView; Need to check whether the application has a layout that covers the coui's");
                }
            }
        } else {
            w4.a.b("COUIAlertDialogBuilder", "listPanel is error; Need to check whether the application has a layout that covers the coui's");
        }
        Window window4 = this.f8135a.getWindow();
        if (!this.f8154v && !this.f8148p) {
            View viewFindViewById10 = window4.findViewById(R$id.scrollView);
            View viewFindViewById11 = window4.findViewById(i12);
            View viewFindViewById12 = window4.findViewById(R$id.topPanel);
            boolean z13 = (viewFindViewById11 instanceof ViewGroup) && ((ViewGroup) viewFindViewById11).getChildCount() > 0;
            Resources resources3 = getContext().getResources();
            int dimensionPixelOffset = resources3.getDimensionPixelOffset(com.support.dialog.R$dimen.coui_alert_dialog_scroll_padding_bottom_message);
            int dimensionPixelOffset2 = resources3.getDimensionPixelOffset(com.support.dialog.R$dimen.coui_alert_dialog_scroll_padding_bottom_message_has_title_in_assignment);
            boolean z14 = this.f8146n;
            if (!z14 || z13 || this.f8150r) {
                if (!z14 && z13) {
                    viewFindViewById11.setPadding(0, 0, 0, dimensionPixelOffset);
                } else if (z14 && (z13 || this.f8150r)) {
                    if (viewFindViewById10 != null) {
                        viewFindViewById10.setPadding(viewFindViewById10.getPaddingLeft(), 0, viewFindViewById10.getPaddingRight(), dimensionPixelOffset2);
                    }
                    if (z13) {
                        viewFindViewById11.setPadding(0, 0, 0, dimensionPixelOffset);
                    }
                } else if (!this.f8150r && viewFindViewById12 != null) {
                    ViewGroup.LayoutParams layoutParams5 = viewFindViewById12.getLayoutParams();
                    if (layoutParams5 instanceof ViewGroup.MarginLayoutParams) {
                        ((ViewGroup.MarginLayoutParams) layoutParams5).bottomMargin = dimensionPixelOffset;
                    }
                }
            } else if (viewFindViewById10 != null) {
                viewFindViewById10.setPadding(viewFindViewById10.getPaddingLeft(), 0, viewFindViewById10.getPaddingRight(), dimensionPixelOffset);
            }
        }
        Window window5 = this.f8135a.getWindow();
        if (this.f8140g > 0) {
            View viewFindViewById13 = window5.findViewById(R$id.parentPanel);
            if (viewFindViewById13 instanceof COUIAlertDialogMaxLinearLayout) {
                ((COUIAlertDialogMaxLinearLayout) viewFindViewById13).setMaxWidth(this.f8140g);
            } else if (viewFindViewById13 instanceof COUIAlertDialogMaxScrollView) {
                ((COUIAlertDialogMaxScrollView) viewFindViewById13).setMaxWidth(this.f8140g);
            } else {
                w4.a.b("COUIAlertDialogBuilder", "parentPanel is error; Need to check whether the application has a layout that covers the coui's");
            }
        }
        Window window6 = this.f8135a.getWindow();
        if (this.f8141h > 0) {
            View viewFindViewById14 = window6.findViewById(R$id.parentPanel);
            if (viewFindViewById14 instanceof COUIAlertDialogMaxLinearLayout) {
                ((COUIAlertDialogMaxLinearLayout) viewFindViewById14).setMaxHeight(this.f8141h);
            } else if (viewFindViewById14 instanceof COUIAlertDialogMaxScrollView) {
                ((COUIAlertDialogMaxScrollView) viewFindViewById14).setMaxHeight(this.f8141h);
            } else {
                w4.a.b("COUIAlertDialogBuilder", "parentPanel is error; Need to check whether the application has a layout that covers the coui's");
            }
        }
        View viewFindViewById15 = this.f8135a.getWindow().findViewById(R$id.buttonPanel);
        CharSequence[] charSequenceArr = this.f8143k;
        boolean z15 = this.f8145m || this.f8146n || this.f8150r || this.f8147o || (charSequenceArr != null && charSequenceArr.length > 0);
        if (this.f8154v) {
            if (viewFindViewById15 != null && !z15) {
                viewFindViewById15.setPadding(viewFindViewById15.getPaddingLeft(), getContext().getResources().getDimensionPixelOffset(com.support.dialog.R$dimen.coui_tiny_dialog_btn_bar_padding_vertical), viewFindViewById15.getPaddingRight(), viewFindViewById15.getPaddingBottom());
            }
        } else if (viewFindViewById15 instanceof COUIButtonBarLayout) {
            COUIButtonBarLayout cOUIButtonBarLayout = (COUIButtonBarLayout) viewFindViewById15;
            cOUIButtonBarLayout.setRecommendButtonId(this.A);
            cOUIButtonBarLayout.setDynamicLayout(this.f8153u);
            cOUIButtonBarLayout.setShowDividerWhenHasItems(this.f8143k != null);
        } else {
            w4.a.b("COUIAlertDialogBuilder", "buttonPanel is error; Need to check whether the application has a layout that covers the coui's");
        }
        View viewFindViewById16 = this.f8135a.getWindow().findViewById(R$id.parentPanel);
        if (viewFindViewById16 instanceof COUIAlertDialogMaxLinearLayout) {
            ((COUIAlertDialogMaxLinearLayout) viewFindViewById16).setHasMessageMerge(z10);
        }
        this.f8135a.getWindow().getDecorView().addOnAttachStateChangeListener(new c(this, 1));
        q(this.f8135a.getWindow());
        this.f8135a.getWindow().getDecorView().addOnAttachStateChangeListener(new c(this, 0));
    }

    @Override // androidx.appcompat.app.l
    public final androidx.appcompat.app.l setAdapter(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
        this.f8147o = listAdapter != null;
        super.setAdapter(listAdapter, onClickListener);
        return this;
    }

    @Override // androidx.appcompat.app.l
    public final androidx.appcompat.app.l setItems(int i7, DialogInterface.OnClickListener onClickListener) {
        this.f8143k = getContext().getResources().getTextArray(i7);
        this.f8144l = onClickListener;
        super.setItems(i7, onClickListener);
        return this;
    }

    @Override // androidx.appcompat.app.l
    public final /* bridge */ /* synthetic */ androidx.appcompat.app.l setMessage(int i7) {
        f(i7);
        return this;
    }

    @Override // androidx.appcompat.app.l
    public final /* bridge */ /* synthetic */ androidx.appcompat.app.l setNegativeButton(int i7, DialogInterface.OnClickListener onClickListener) {
        h(i7, onClickListener);
        return this;
    }

    @Override // androidx.appcompat.app.l
    public final /* bridge */ /* synthetic */ androidx.appcompat.app.l setNeutralButton(int i7, DialogInterface.OnClickListener onClickListener) {
        k(i7, onClickListener);
        return this;
    }

    @Override // androidx.appcompat.app.l
    public final androidx.appcompat.app.l setPositiveButton(int i7, DialogInterface.OnClickListener onClickListener) {
        super.setPositiveButton(i7, onClickListener);
        this.f8152t = true;
        return this;
    }

    @Override // androidx.appcompat.app.l
    public final androidx.appcompat.app.l setSingleChoiceItems(ListAdapter listAdapter, int i7, DialogInterface.OnClickListener onClickListener) {
        this.f8147o = listAdapter != null;
        super.setSingleChoiceItems(listAdapter, i7, onClickListener);
        return this;
    }

    @Override // androidx.appcompat.app.l
    public final /* bridge */ /* synthetic */ androidx.appcompat.app.l setTitle(CharSequence charSequence) {
        p(charSequence);
        return this;
    }

    @Override // androidx.appcompat.app.l
    public final androidx.appcompat.app.l setView(int i7) {
        this.f8150r = true;
        return super.setView(i7);
    }

    @Override // androidx.appcompat.app.l
    public final androidx.appcompat.app.m show() {
        androidx.appcompat.app.m mVarShow = super.show();
        View viewFindViewById = mVarShow.findViewById(R$id.alert_title_scroll_view);
        if (viewFindViewById instanceof COUIMaxHeightScrollView) {
            COUIMaxHeightScrollView cOUIMaxHeightScrollView = (COUIMaxHeightScrollView) viewFindViewById;
            cOUIMaxHeightScrollView.setOnTouchListener(new b6.a(cOUIMaxHeightScrollView, 1));
        } else {
            w4.a.b("COUIAlertDialogBuilder", "alert_title_scroll_view is error; Need to check whether the application has a layout that covers the coui's");
        }
        s();
        return mVarShow;
    }

    @Override // androidx.appcompat.app.l
    public final /* bridge */ /* synthetic */ androidx.appcompat.app.l setMessage(CharSequence charSequence) {
        g(charSequence);
        return this;
    }

    @Override // androidx.appcompat.app.l
    public final androidx.appcompat.app.l setNegativeButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        super.setNegativeButton(charSequence, onClickListener);
        this.f8152t = true;
        return this;
    }

    @Override // androidx.appcompat.app.l
    public final androidx.appcompat.app.l setNeutralButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        super.setNeutralButton(charSequence, onClickListener);
        this.f8152t = true;
        return this;
    }

    @Override // androidx.appcompat.app.l
    public final androidx.appcompat.app.l setPositiveButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        super.setPositiveButton(charSequence, onClickListener);
        this.f8152t = true;
        return this;
    }

    @Override // androidx.appcompat.app.l
    public final androidx.appcompat.app.l setView(View view) {
        this.f8150r = true;
        return super.setView(view);
    }

    @Override // androidx.appcompat.app.l
    public final androidx.appcompat.app.l setItems(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
        this.f8143k = charSequenceArr;
        this.f8144l = onClickListener;
        super.setItems(charSequenceArr, onClickListener);
        return this;
    }
}
