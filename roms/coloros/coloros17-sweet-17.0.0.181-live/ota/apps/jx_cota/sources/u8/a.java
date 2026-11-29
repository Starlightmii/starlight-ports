package u8;

import com.oplus.cota.util.networkmonitor.bean.NetworkState;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
@Retention(RetentionPolicy.RUNTIME)
public @interface a {
    NetworkState[] monitorFilter() default {NetworkState.f5290b, NetworkState.f5289a, NetworkState.f5291c};
}
