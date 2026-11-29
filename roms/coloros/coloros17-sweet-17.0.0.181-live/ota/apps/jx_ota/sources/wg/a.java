package wg;

import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public interface a {
    a addContextValue(String str, Object obj);

    List getContextEntries();

    Set getContextLabels();

    List getContextValues(String str);

    Object getFirstContextValue(String str);

    String getFormattedExceptionMessage(String str);

    a setContextValue(String str, Object obj);
}
