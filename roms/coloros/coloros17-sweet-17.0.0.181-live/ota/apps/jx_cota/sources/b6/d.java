package b6;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.facebook.rebound.ui.SpringConfiguratorView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class d extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f2627b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SpringConfiguratorView f2628c;

    public d(SpringConfiguratorView springConfiguratorView, Context context) {
        this.f2628c = springConfiguratorView;
        this.f2626a = context;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.f2627b.size();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i7) {
        return this.f2627b.get(i7);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i7) {
        return i7;
    }

    @Override // android.widget.Adapter
    public final View getView(int i7, View view, ViewGroup viewGroup) {
        TextView textView;
        if (view == null) {
            textView = new TextView(this.f2626a);
            textView.setLayoutParams(new AbsListView.LayoutParams(-1, -1));
            SpringConfiguratorView springConfiguratorView = this.f2628c;
            int iApplyDimension = (int) TypedValue.applyDimension(1, 12.0f, springConfiguratorView.getResources().getDisplayMetrics());
            textView.setPadding(iApplyDimension, iApplyDimension, iApplyDimension, iApplyDimension);
            textView.setTextColor(springConfiguratorView.f4194g);
        } else {
            textView = (TextView) view;
        }
        textView.setText((CharSequence) this.f2627b.get(i7));
        return textView;
    }
}
