package com.coui.component.responsiveui;

import android.content.Context;
import com.coui.component.responsiveui.layoutgrid.ILayoutGrid;
import com.coui.component.responsiveui.status.IWindowStatus;
import com.coui.component.responsiveui.window.LayoutGridWindowSize;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH&¢\u0006\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/coui/component/responsiveui/IResponsiveUI;", "Lcom/coui/component/responsiveui/layoutgrid/ILayoutGrid;", "Lcom/coui/component/responsiveui/status/IWindowStatus;", "Landroid/content/Context;", "context", "Lcom/coui/component/responsiveui/window/LayoutGridWindowSize;", "windowSize", "Lkotlin/n;", "rebuild", "(Landroid/content/Context;Lcom/coui/component/responsiveui/window/LayoutGridWindowSize;)V", "onConfigurationChanged", "", "showWindowStatusInfo", "()Ljava/lang/String;", "showLayoutGridInfo", "coui-support-responsiveui_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface IResponsiveUI extends ILayoutGrid, IWindowStatus {
    void onConfigurationChanged(Context context, LayoutGridWindowSize windowSize);

    void rebuild(Context context, LayoutGridWindowSize windowSize);

    String showLayoutGridInfo();

    String showWindowStatusInfo();
}
