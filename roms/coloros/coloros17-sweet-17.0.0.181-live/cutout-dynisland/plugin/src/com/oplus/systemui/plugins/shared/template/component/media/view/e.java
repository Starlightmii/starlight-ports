package com.oplus.systemui.plugins.shared.template.component.media.view;

import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Function0 {
    public final /* synthetic */ int b;
    public final /* synthetic */ LyricsRecyclerView c;
    public final /* synthetic */ int d;

    public /* synthetic */ e(LyricsRecyclerView lyricsRecyclerView, int i, int i2) {
        this.b = i2;
        this.c = lyricsRecyclerView;
        this.d = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        LyricsRecyclerView lyricsRecyclerView = this.c;
        int i = this.d;
        switch (this.b) {
            case 0:
                InterfaceC0206ge interfaceC0206ge = LyricsRecyclerView.A;
                lyricsRecyclerView.post(new c(lyricsRecyclerView, i, 2));
                break;
            default:
                InterfaceC0206ge interfaceC0206ge2 = LyricsRecyclerView.A;
                lyricsRecyclerView.post(new c(lyricsRecyclerView, i, 1));
                break;
        }
        return Unit.a;
    }
}
