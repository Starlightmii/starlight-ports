package x1;

import android.R;
import android.content.res.Resources;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.support.dialog.R$dimen;
import com.support.dialog.R$id;
import com.support.dialog.R$layout;
import com.support.dialog.R$style;

/* JADX INFO: loaded from: classes.dex */
public final class b extends BaseAdapter {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ContextThemeWrapper f13550b;
    public final CharSequence[] c;
    public final int[] d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13549a = R$layout.coui_list_dialog_item;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f13551e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f13552f = false;

    public b(ContextThemeWrapper contextThemeWrapper, CharSequence[] charSequenceArr, int[] iArr) {
        this.f13550b = contextThemeWrapper;
        this.c = charSequenceArr;
        this.d = iArr;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        CharSequence[] charSequenceArr = this.c;
        if (charSequenceArr == null) {
            return 0;
        }
        return charSequenceArr.length;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i9) {
        CharSequence[] charSequenceArr = this.c;
        if (charSequenceArr == null) {
            return null;
        }
        return charSequenceArr[i9];
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i9) {
        return i9;
    }

    @Override // android.widget.Adapter
    public final View getView(int i9, View view, ViewGroup viewGroup) {
        a aVar;
        ContextThemeWrapper contextThemeWrapper = this.f13550b;
        if (view == null) {
            view = LayoutInflater.from(contextThemeWrapper).inflate(this.f13549a, viewGroup, false);
            aVar = new a();
            aVar.f13547a = (TextView) view.findViewById(R.id.text1);
            aVar.f13548b = (ImageView) view.findViewById(R$id.item_divider);
            view.setTag(aVar);
        } else {
            aVar = (a) view.getTag();
        }
        TextView textView = aVar.f13547a;
        CharSequence[] charSequenceArr = this.c;
        textView.setText(charSequenceArr == null ? null : charSequenceArr[i9]);
        int[] iArr = this.d;
        if (iArr != null) {
            int i10 = iArr[i9];
            if (i10 > 0) {
                aVar.f13547a.setTextAppearance(contextThemeWrapper, i10);
            } else {
                aVar.f13547a.setTextAppearance(contextThemeWrapper, R$style.DefaultDialogItemTextStyle);
            }
        }
        if (aVar.f13548b != null) {
            if (getCount() <= 1 || i9 == getCount() - 1) {
                aVar.f13548b.setVisibility(8);
            } else {
                aVar.f13548b.setVisibility(0);
            }
        }
        View viewFindViewById = view.findViewById(R$id.main_layout);
        int dimensionPixelSize = contextThemeWrapper.getResources().getDimensionPixelSize(R$dimen.coui_bottom_alert_dialog_vertical_button_padding_bottom_extra_new);
        Resources resources = contextThemeWrapper.getResources();
        int i11 = R$dimen.coui_bottom_alert_dialog_vertical_button_padding_vertical_new;
        int dimensionPixelSize2 = resources.getDimensionPixelSize(i11);
        int dimensionPixelSize3 = contextThemeWrapper.getResources().getDimensionPixelSize(R$dimen.alert_dialog_list_item_padding_left);
        int dimensionPixelSize4 = contextThemeWrapper.getResources().getDimensionPixelSize(i11);
        int dimensionPixelSize5 = contextThemeWrapper.getResources().getDimensionPixelSize(R$dimen.alert_dialog_list_item_padding_right);
        contextThemeWrapper.getResources().getDimensionPixelSize(R$dimen.alert_dialog_list_item_min_height);
        if (i9 == getCount() - 1 && this.f13552f) {
            viewFindViewById.setPadding(dimensionPixelSize3, dimensionPixelSize2, dimensionPixelSize5, dimensionPixelSize4 + dimensionPixelSize);
        } else if (i9 == 0 && this.f13551e) {
            viewFindViewById.setPadding(dimensionPixelSize3, dimensionPixelSize2 + dimensionPixelSize, dimensionPixelSize5, dimensionPixelSize4);
        } else {
            viewFindViewById.setPadding(dimensionPixelSize3, dimensionPixelSize2, dimensionPixelSize5, dimensionPixelSize4);
        }
        return view;
    }
}
