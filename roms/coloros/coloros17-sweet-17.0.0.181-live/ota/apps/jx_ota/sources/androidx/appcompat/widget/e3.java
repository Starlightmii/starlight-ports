package androidx.appcompat.widget;

import android.R;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.R$id;

/* JADX INFO: loaded from: classes.dex */
public final class e3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f750b;
    public final ImageView c;
    public final ImageView d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageView f751e;

    public e3(View view) {
        this.f749a = (TextView) view.findViewById(R.id.text1);
        this.f750b = (TextView) view.findViewById(R.id.text2);
        this.c = (ImageView) view.findViewById(R.id.icon1);
        this.d = (ImageView) view.findViewById(R.id.icon2);
        this.f751e = (ImageView) view.findViewById(R$id.edit_query);
    }
}
