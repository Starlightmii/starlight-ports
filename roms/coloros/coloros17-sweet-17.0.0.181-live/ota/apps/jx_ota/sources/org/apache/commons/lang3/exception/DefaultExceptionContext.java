package org.apache.commons.lang3.exception;

import com.google.common.math.o;
import java.io.PrintWriter;
import java.io.Serializable;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import og.e;
import org.apache.commons.lang3.tuple.ImmutablePair;
import org.apache.commons.lang3.tuple.Pair;
import wg.a;

/* JADX INFO: loaded from: classes2.dex */
public class DefaultExceptionContext implements a, Serializable {
    private static final long serialVersionUID = 20110706;
    private final List<Pair<String, Object>> contextValues = new ArrayList();

    @Override // wg.a
    public List<Pair<String, Object>> getContextEntries() {
        return this.contextValues;
    }

    @Override // wg.a
    public Set<String> getContextLabels() {
        return (Set) this.contextValues.stream().map(new o(8)).collect(Collectors.toSet());
    }

    @Override // wg.a
    public List<Object> getContextValues(String str) {
        return (List) this.contextValues.stream().filter(new e(str, 2)).map(new o(7)).collect(Collectors.toList());
    }

    @Override // wg.a
    public Object getFirstContextValue(String str) {
        return this.contextValues.stream().filter(new e(str, 4)).findFirst().map(new o(7)).orElse(null);
    }

    @Override // wg.a
    public String getFormattedExceptionMessage(String str) {
        StringBuilder sb2 = new StringBuilder(256);
        if (str != null) {
            sb2.append(str);
        }
        if (!this.contextValues.isEmpty()) {
            if (sb2.length() > 0) {
                sb2.append('\n');
            }
            sb2.append("Exception Context:\n");
            int i9 = 0;
            for (Pair<String, Object> pair : this.contextValues) {
                sb2.append("\t[");
                i9++;
                sb2.append(i9);
                sb2.append(':');
                sb2.append(pair.getKey());
                sb2.append("=");
                try {
                    sb2.append(Objects.toString(pair.getValue()));
                } catch (Exception e3) {
                    sb2.append("Exception thrown on toString(): ");
                    StringWriter stringWriter = new StringWriter();
                    e3.printStackTrace(new PrintWriter((Writer) stringWriter, true));
                    sb2.append(stringWriter.toString());
                }
                sb2.append("]\n");
            }
            sb2.append("---------------------------------");
        }
        return sb2.toString();
    }

    @Override // wg.a
    public DefaultExceptionContext addContextValue(String str, Object obj) {
        this.contextValues.add(new ImmutablePair(str, obj));
        return this;
    }

    @Override // wg.a
    public DefaultExceptionContext setContextValue(String str, Object obj) {
        this.contextValues.removeIf(new e(str, 3));
        addContextValue(str, obj);
        return this;
    }
}
