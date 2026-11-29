package x1;

import android.R;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.constraintlayout.motion.widget.o0;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.support.dialog.R$id;

/* JADX INFO: loaded from: classes.dex */
public class d extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f13557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharSequence[] f13558b;
    public final CharSequence[] c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f13559e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean[] f13560f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean[] f13561g;

    public d(Context context, int i9, CharSequence[] charSequenceArr, CharSequence[] charSequenceArr2, boolean[] zArr, boolean z10) {
        this.f13557a = context;
        this.d = i9;
        this.f13558b = charSequenceArr;
        this.c = charSequenceArr2;
        this.f13559e = z10;
        this.f13560f = new boolean[charSequenceArr.length];
        if (zArr != null) {
            for (int i10 = 0; i10 < zArr.length; i10++) {
                boolean[] zArr2 = this.f13560f;
                if (i10 >= zArr2.length) {
                    break;
                }
                zArr2[i10] = zArr[i10];
            }
        }
        this.f13561g = new boolean[this.f13558b.length];
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        CharSequence[] charSequenceArr = this.f13558b;
        if (charSequenceArr == null) {
            return 0;
        }
        return charSequenceArr.length;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i9) {
        CharSequence[] charSequenceArr = this.f13558b;
        if (charSequenceArr == null) {
            return null;
        }
        return charSequenceArr[i9];
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i9) {
        return i9;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getItemViewType(int i9) {
        return i9;
    }

    @Override // android.widget.Adapter
    public View getView(int i9, View view, ViewGroup viewGroup) {
        View viewInflate;
        c cVar;
        boolean z10 = this.f13559e;
        if (view == null) {
            cVar = new c();
            viewInflate = LayoutInflater.from(this.f13557a).inflate(this.d, viewGroup, false);
            cVar.f13553a = (ImageView) viewInflate.findViewById(R$id.alertdialog_choice_icon);
            cVar.c = (TextView) viewInflate.findViewById(R.id.text1);
            cVar.f13554b = (TextView) viewInflate.findViewById(R$id.summary_text2);
            cVar.f13556f = (ImageView) viewInflate.findViewById(R$id.item_divider);
            if (z10) {
                cVar.d = (COUICheckBox) viewInflate.findViewById(R$id.checkbox);
            } else {
                cVar.f13555e = (RadioButton) viewInflate.findViewById(R$id.radio_button);
            }
            viewInflate.setTag(cVar);
        } else {
            viewInflate = view;
            cVar = (c) view.getTag();
        }
        boolean z11 = this.f13561g[i9];
        boolean z12 = !z11;
        cVar.c.setEnabled(z12);
        cVar.f13554b.setEnabled(z12);
        if (z10) {
            cVar.d.setEnabled(z12);
        } else {
            cVar.f13555e.setEnabled(z12);
        }
        CharSequence charSequence = null;
        if (z11) {
            viewInflate.setOnTouchListener(new o0(2));
        } else {
            viewInflate.setOnTouchListener(null);
        }
        boolean[] zArr = this.f13560f;
        if (z10) {
            cVar.d.setState(zArr[i9] ? 2 : 0);
            viewInflate.setOnClickListener(new com.coui.appcompat.preference.b(this, i9, 1));
        } else {
            cVar.f13555e.setChecked(zArr[i9]);
        }
        CharSequence[] charSequenceArr = this.f13558b;
        CharSequence charSequence2 = charSequenceArr == null ? null : charSequenceArr[i9];
        CharSequence[] charSequenceArr2 = this.c;
        if (charSequenceArr2 != null && i9 < charSequenceArr2.length) {
            charSequence = charSequenceArr2[i9];
        }
        cVar.c.setText(charSequence2);
        if (TextUtils.isEmpty(charSequence)) {
            cVar.f13554b.setVisibility(8);
        } else {
            cVar.f13554b.setVisibility(0);
            cVar.f13554b.setText(charSequence);
        }
        ImageView imageView = cVar.f13556f;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        cVar.f13553a.setVisibility(8);
        return viewInflate;
    }
}
