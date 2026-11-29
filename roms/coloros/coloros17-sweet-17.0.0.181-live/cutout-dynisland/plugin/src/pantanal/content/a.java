package pantanal.content;

import android.net.Uri;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.Nh;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import pantanal.app.bean.CardConfigCallback;
import pantanal.app.bean.Entrance;

/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public final Entrance a;
    public final InterfaceC0206ge b;

    static {
        Intrinsics.checkNotNullExpressionValue(Uri.parse("content://com.oplus.pantanal.ums.card.configuration.provider/card_config"), "parse(\"content://$CARD_C…ORITY/$CARD_CONFIG_PATH\")");
    }

    public a(Nh contextProxy, Entrance entrance) {
        Intrinsics.checkNotNullParameter(contextProxy, "contextProxy");
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        this.a = entrance;
        new AtomicBoolean(false);
        this.b = kotlin.a.b(new Function0<ConcurrentHashMap<CardConfigCallback, Map<String, ? extends Object>>>() { // from class: pantanal.content.CardConfigDirectClient$cardCallbackExtrasMap$2
            @Override // kotlin.jvm.functions.Function0
            public final ConcurrentHashMap<CardConfigCallback, Map<String, ? extends Object>> invoke() {
                return new ConcurrentHashMap<>();
            }
        });
    }
}
