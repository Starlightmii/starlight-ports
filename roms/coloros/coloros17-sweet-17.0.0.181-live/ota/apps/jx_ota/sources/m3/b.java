package m3;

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
public final class b extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f11533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f11534b = new ArrayList();
    public final /* synthetic */ SpringConfiguratorView c;

    public b(SpringConfiguratorView springConfiguratorView, Context context) {
        this.c = springConfiguratorView;
        this.f11533a = context;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.f11534b.size();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i9) {
        return this.f11534b.get(i9);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i9) {
        return i9;
    }

    @Override // android.widget.Adapter
    public final View getView(int i9, View view, ViewGroup viewGroup) {
        TextView textView;
        if (view == null) {
            textView = new TextView(this.f11533a);
            textView.setLayoutParams(new AbsListView.LayoutParams(-1, -1));
            SpringConfiguratorView springConfiguratorView = this.c;
            int iApplyDimension = (int) TypedValue.applyDimension(1, 12.0f, springConfiguratorView.getResources().getDisplayMetrics());
            textView.setPadding(iApplyDimension, iApplyDimension, iApplyDimension, iApplyDimension);
            textView.setTextColor(springConfiguratorView.f4919g);
        } else {
            textView = (TextView) view;
        }
        textView.setText((CharSequence) this.f11534b.get(i9));
        return textView;
    }
}
