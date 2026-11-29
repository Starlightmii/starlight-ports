package x4;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.recyclerview.widget.s1;
import com.support.poplist.R$id;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f10481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f10482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f10483c;
    public final Space d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinearLayout f10484e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Space f10485f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CheckBox f10486g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f0 f10487h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ d0 f10488i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(d0 d0Var, View view) {
        super(view);
        this.f10488i = d0Var;
        this.f10481a = (ImageView) view.findViewById(R$id.popup_list_window_item_icon);
        TextView textView = (TextView) view.findViewById(R$id.popup_list_window_item_title);
        this.f10482b = textView;
        textView.getPaint().setLinearText(true);
        textView.getPaint().setSubpixelText(true);
        this.f10483c = (TextView) view.findViewById(R$id.popup_list_window_item_description);
        this.d = (Space) view.findViewById(R$id.popup_list_window_item_title_end_gap);
        this.f10484e = (LinearLayout) view.findViewById(R$id.popup_list_window_item_hint_layout);
        this.f10485f = (Space) view.findViewById(R$id.popup_list_window_item_hint_end_gap);
        CheckBox checkBox = (CheckBox) view.findViewById(R$id.popup_list_window_item_state_icon);
        this.f10486g = checkBox;
        if (checkBox != null) {
            checkBox.setAccessibilityDelegate(d0Var.f10496b);
            checkBox.setBackground(null);
        }
        view.setClickable(true);
        view.setFocusable(true);
        view.setFocusableInTouchMode(false);
        view.setDefaultFocusHighlightEnabled(false);
        view.addOnLayoutChangeListener(new a8.u(2, this, view));
    }
}
