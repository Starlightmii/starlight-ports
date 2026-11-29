package com.oplus.systemui.plugins.shared.template.component.media.view;

import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ LyricsRecyclerView c;
    public final /* synthetic */ int d;

    public /* synthetic */ c(int i, LyricsRecyclerView lyricsRecyclerView, int i2) {
        this.b = i2;
        this.d = i;
        this.c = lyricsRecyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.d;
        LyricsRecyclerView lyricsRecyclerView = this.c;
        switch (this.b) {
            case 0:
                if (i == lyricsRecyclerView.v) {
                    lyricsRecyclerView.m(new f(lyricsRecyclerView, EmptyList.b, -1, (Function0) null));
                    lyricsRecyclerView.j(i);
                    break;
                }
                break;
            case 1:
                InterfaceC0206ge interfaceC0206ge = LyricsRecyclerView.A;
                lyricsRecyclerView.i(i);
                break;
            case 2:
                InterfaceC0206ge interfaceC0206ge2 = LyricsRecyclerView.A;
                lyricsRecyclerView.i(i);
                break;
            case 3:
                InterfaceC0206ge interfaceC0206ge3 = LyricsRecyclerView.A;
                lyricsRecyclerView.j(i);
                break;
            default:
                if (i < lyricsRecyclerView.b.getItemCount()) {
                    lyricsRecyclerView.b.notifyItemChanged(i);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ c(LyricsRecyclerView lyricsRecyclerView, int i, int i2) {
        this.b = i2;
        this.c = lyricsRecyclerView;
        this.d = i;
    }
}
