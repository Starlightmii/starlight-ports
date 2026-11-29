package x4;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.s1;
import com.support.poplist.R$id;

/* JADX INFO: loaded from: classes.dex */
public final class b0 extends s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f10475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f10476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f0 f10477c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f10478e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(d0 d0Var, View view) {
        super(view);
        this.f10478e = d0Var;
        this.f10475a = (ImageView) view.findViewById(R$id.popup_list_window_horizontal_item_icon);
        TextView textView = (TextView) view.findViewById(R$id.popup_list_window_horizontal_item_title);
        this.f10476b = textView;
        textView.getPaint().setLinearText(true);
        textView.getPaint().setSubpixelText(true);
        view.setClickable(true);
        view.setFocusable(true);
        view.setFocusableInTouchMode(false);
        view.setDefaultFocusHighlightEnabled(false);
        view.addOnLayoutChangeListener(new a8.u(1, this, view));
    }
}
