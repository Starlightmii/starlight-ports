package x4;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.s1;
import com.support.poplist.R$id;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f10458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d0 f10459b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(d0 d0Var, View view) {
        super(view);
        this.f10459b = d0Var;
        this.f10458a = (TextView) view.findViewById(R$id.popup_list_window_header_item_title);
    }
}
