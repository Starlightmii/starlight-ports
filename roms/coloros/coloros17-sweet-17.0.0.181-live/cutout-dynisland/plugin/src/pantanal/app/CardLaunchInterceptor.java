package pantanal.app;

import android.content.Intent;
import android.view.View;
import java.util.List;
import pantanal.app.bean.CardCategory;

/* JADX INFO: loaded from: classes.dex */
public interface CardLaunchInterceptor {
    boolean onStartActivity(View view, CardCategory cardCategory, String str, List<? extends Intent> list, Card card);
}
