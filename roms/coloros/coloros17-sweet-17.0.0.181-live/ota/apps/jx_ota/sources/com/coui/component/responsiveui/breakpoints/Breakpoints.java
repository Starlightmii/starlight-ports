package com.coui.component.responsiveui.breakpoints;

import com.coui.component.responsiveui.unit.Dp;
import com.heytap.msp.okipc.Constants;
import com.heytap.nearx.tangramconfig.net.IResponse;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u0014\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/coui/component/responsiveui/breakpoints/Breakpoints;", "", "", "toString", "()Ljava/lang/String;", "Lcom/coui/component/responsiveui/unit/Dp;", "BP_MEDIUM_WINDOW_BASE_WIDTH", "Lcom/coui/component/responsiveui/unit/Dp;", "BP_EXPANDED_WINDOW_BASE_WIDTH", "BP_MEDIUM_WINDOW_BASE_HEIGHT", "BP_EXPANDED_WINDOW_BASE_HEIGHT", "BP_EXPANDED_WINDOW_MAXIMUM_WIDTH", "coui-support-responsiveui_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Breakpoints {
    public static final Breakpoints INSTANCE = new Breakpoints();
    public static final Dp BP_MEDIUM_WINDOW_BASE_WIDTH = new Dp(Constants.STATUS_EMPTY_RESPONSE);
    public static final Dp BP_EXPANDED_WINDOW_BASE_WIDTH = new Dp(840);
    public static final Dp BP_MEDIUM_WINDOW_BASE_HEIGHT = new Dp(480);
    public static final Dp BP_EXPANDED_WINDOW_BASE_HEIGHT = new Dp(IResponse.RESPONSE_CODE_UNKNOWN_HOST);
    public static final Dp BP_EXPANDED_WINDOW_MAXIMUM_WIDTH = new Dp(960);

    public String toString() {
        return "BreakPoints Base-Width (" + BP_MEDIUM_WINDOW_BASE_WIDTH + ", " + BP_EXPANDED_WINDOW_BASE_WIDTH + "), Base-Height (" + BP_MEDIUM_WINDOW_BASE_HEIGHT + ", " + BP_EXPANDED_WINDOW_BASE_HEIGHT + "), Limited-Width (" + BP_EXPANDED_WINDOW_MAXIMUM_WIDTH + ')';
    }
}
