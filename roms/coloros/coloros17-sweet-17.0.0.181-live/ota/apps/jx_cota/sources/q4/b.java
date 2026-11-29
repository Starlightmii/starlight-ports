package q4;

import android.R;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.support.dialog.R$dimen;
import com.support.dialog.R$id;
import com.support.dialog.R$layout;

/* JADX INFO: loaded from: classes.dex */
public final class b extends BaseAdapter {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f8418e = R$layout.coui_alert_dialog_summary_item;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f8419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f8420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f8421c;
    public CharSequence[] d;

    @Override // android.widget.Adapter
    public final int getCount() {
        CharSequence[] charSequenceArr = this.d;
        if (charSequenceArr == null) {
            return 0;
        }
        return charSequenceArr.length;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i7) {
        CharSequence[] charSequenceArr = this.d;
        if (charSequenceArr == null) {
            return null;
        }
        return charSequenceArr[i7];
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i7) {
        return i7;
    }

    @Override // android.widget.Adapter
    public final View getView(int i7, View view, ViewGroup viewGroup) {
        a aVar;
        Context context = this.f8421c;
        if (view == null) {
            view = LayoutInflater.from(context).inflate(f8418e, viewGroup, false);
            aVar = new a();
            aVar.f8415a = (TextView) view.findViewById(R.id.text1);
            aVar.f8416b = (TextView) view.findViewById(R$id.summary_text2);
            aVar.f8417c = (ImageView) view.findViewById(R$id.item_divider);
            aVar.d = (LinearLayout) view.findViewById(R$id.main_layout);
            view.setTag(aVar);
        } else {
            aVar = (a) view.getTag();
        }
        CharSequence[] charSequenceArr = this.d;
        aVar.f8415a.setText(charSequenceArr == null ? null : charSequenceArr[i7]);
        if (TextUtils.isEmpty(null)) {
            aVar.f8416b.setVisibility(8);
        } else {
            aVar.f8416b.setVisibility(0);
            aVar.f8416b.setText((CharSequence) null);
        }
        LinearLayout linearLayout = aVar.d;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.coui_bottom_alert_dialog_vertical_button_padding_bottom_extra_new);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R$dimen.coui_bottom_alert_dialog_vertical_button_padding_vertical_new);
        int paddingLeft = linearLayout.getPaddingLeft();
        int paddingRight = linearLayout.getPaddingRight();
        if (i7 == getCount() - 1 && this.f8420b) {
            linearLayout.setPadding(paddingLeft, dimensionPixelSize2, paddingRight, dimensionPixelSize + dimensionPixelSize2);
        } else if (i7 == 0 && this.f8419a) {
            linearLayout.setPadding(paddingLeft, dimensionPixelSize + dimensionPixelSize2, paddingRight, dimensionPixelSize2);
        } else {
            linearLayout.setPadding(paddingLeft, dimensionPixelSize2, paddingRight, dimensionPixelSize2);
        }
        if (aVar.f8417c != null) {
            if (getCount() <= 1 || i7 == getCount() - 1) {
                aVar.f8417c.setVisibility(8);
            } else {
                aVar.f8417c.setVisibility(0);
            }
        }
        view.requestLayout();
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return true;
    }
}
