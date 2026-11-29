package com.oplus.systemui.plugins.shared.template.component.media.view;

import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {
    public final /* synthetic */ int b = 0;
    public final /* synthetic */ LyricsRecyclerView c;
    public final /* synthetic */ List d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Function0 f;

    public /* synthetic */ f(LyricsRecyclerView lyricsRecyclerView, int i, List list, Function0 function0) {
        this.c = lyricsRecyclerView;
        this.e = i;
        this.d = list;
        this.f = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                LyricsRecyclerView lyricsRecyclerView = this.c;
                int i = this.e;
                lyricsRecyclerView.c = i;
                lyricsRecyclerView.n(i);
                com.oplus.systemui.plugins.common.util.o.d("Template", "LyricsRecyclerView", AbstractC0517rj.g(this.d.size(), i, "replaceLyricsData lyrics.size=", " position="), null, 8);
                Function0 function0 = this.f;
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            default:
                LyricsRecyclerView lyricsRecyclerView2 = this.c;
                n nVar = lyricsRecyclerView2.b;
                Function0 function1 = this.f;
                int i2 = this.e;
                List list = this.d;
                nVar.submitList(list, new f(lyricsRecyclerView2, i2, list, function1));
                break;
        }
    }

    public /* synthetic */ f(LyricsRecyclerView lyricsRecyclerView, List list, int i, Function0 function0) {
        this.c = lyricsRecyclerView;
        this.d = list;
        this.e = i;
        this.f = function0;
    }
}
