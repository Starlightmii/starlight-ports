package androidx.appcompat.widget;

import android.R;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.R$id;

/* JADX INFO: loaded from: classes.dex */
public final class d3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f709c;
    public final ImageView d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageView f710e;

    public d3(View view) {
        this.f707a = (TextView) view.findViewById(R.id.text1);
        this.f708b = (TextView) view.findViewById(R.id.text2);
        this.f709c = (ImageView) view.findViewById(R.id.icon1);
        this.d = (ImageView) view.findViewById(R.id.icon2);
        this.f710e = (ImageView) view.findViewById(R$id.edit_query);
    }
}
