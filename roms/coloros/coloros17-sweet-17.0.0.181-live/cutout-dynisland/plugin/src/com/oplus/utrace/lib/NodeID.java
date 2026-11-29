package com.oplus.utrace.lib;

import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.utrace.db.UTraceSQLiteHelperKt;
import com.oplus.utrace.utils.Logs;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.a;
import kotlin.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class NodeID implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR(null);
    private final InterfaceC0206ge composedSpanId$delegate;
    private int sequence;
    private String spanID;
    private String spanName;

    public static final class CREATOR implements Parcelable.Creator<NodeID> {
        public /* synthetic */ CREATOR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final NodeID parseComposedSpanId(String spanId) {
            Intrinsics.checkNotNullParameter(spanId, "spanId");
            List listD = StringsKt.D(spanId, new String[]{"@"}, 0, 6);
            if (listD.size() < 2) {
                return new NodeID((String) listD.get(0), 0, null, 4, null);
            }
            if (listD.size() >= 3) {
                String str = (String) listD.get(0);
                String str2 = (String) listD.get(1);
                Integer intOrNull = StringsKt.toIntOrNull(str2);
                return new NodeID(str, (intOrNull != null ? intOrNull.intValue() : str2.hashCode()) & IntCompanionObject.MAX_VALUE, (String) listD.get(2));
            }
            String str3 = (String) listD.get(0);
            String str4 = (String) listD.get(1);
            Integer intOrNull2 = StringsKt.toIntOrNull(str4);
            return new NodeID(str3, (intOrNull2 != null ? intOrNull2.intValue() : str4.hashCode()) & IntCompanionObject.MAX_VALUE, null, 4, null);
        }

        private CREATOR() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NodeID createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new NodeID(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NodeID[] newArray(int i) {
            return new NodeID[i];
        }
    }

    public NodeID() {
        this.spanID = "";
        this.sequence = -1;
        this.spanName = NodeIDKt.DEFAULT_SPAN_NAME;
        this.composedSpanId$delegate = a.b(new Function0<String>() { // from class: com.oplus.utrace.lib.NodeID$composedSpanId$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return this.this$0.spanID + '@' + this.this$0.sequence + '@' + this.this$0.spanName;
            }
        });
    }

    private final String getComposedSpanId() {
        return (String) this.composedSpanId$delegate.getValue();
    }

    public static /* synthetic */ String getSpanID$default(NodeID nodeID, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return nodeID.getSpanID(z);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NodeID)) {
            return false;
        }
        NodeID nodeID = (NodeID) obj;
        return Intrinsics.areEqual(nodeID.spanID, this.spanID) && nodeID.sequence == this.sequence;
    }

    public final String getSpanID(boolean z) {
        return z ? getComposedSpanId() : this.spanID;
    }

    public int hashCode() {
        return (this.spanID.hashCode() * 31) + this.sequence;
    }

    public final String toJsonString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("spanID", this.spanID);
        jSONObject.put("sequence", this.sequence);
        jSONObject.put(UTraceSQLiteHelperKt.COL_SPAN_NAME, this.spanName);
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "JSONObject().apply {\n   …ame)\n        }.toString()");
        return string;
    }

    public String toString() {
        return getComposedSpanId();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.spanID);
        parcel.writeInt(this.sequence);
        parcel.writeString(this.spanName);
    }

    public /* synthetic */ NodeID(String str, int i, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? -1 : i, (i2 & 4) != 0 ? NodeIDKt.DEFAULT_SPAN_NAME : str2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NodeID(String spanId, int i, String spanName) {
        this();
        Intrinsics.checkNotNullParameter(spanId, "spanId");
        Intrinsics.checkNotNullParameter(spanName, "spanName");
        this.spanID = spanId;
        this.sequence = i;
        this.spanName = spanName;
    }

    public NodeID(Parcel parcel) {
        String string;
        Object objA;
        this();
        if (parcel != null) {
            try {
                string = parcel.readString();
            } catch (Throwable th) {
                objA = b.a(th);
            }
        } else {
            string = null;
        }
        if (string == null) {
            string = "";
        } else {
            Intrinsics.checkNotNullExpressionValue(string, "parcel?.readString() ?: DEFAULT_SPAN_ID");
        }
        this.spanID = string;
        this.sequence = parcel != null ? parcel.readInt() : -1;
        String string2 = parcel != null ? parcel.readString() : null;
        if (string2 == null) {
            string2 = NodeIDKt.DEFAULT_SPAN_NAME;
        } else {
            Intrinsics.checkNotNullExpressionValue(string2, "parcel?.readString() ?: DEFAULT_SPAN_NAME");
        }
        this.spanName = string2;
        objA = Unit.a;
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Logs.INSTANCE.w("UTrace.Sdk.NodeID", "parcel parse exception: " + thA.getMessage() + ' ');
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NodeID(String jsonString) {
        Object objA;
        this();
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        if (StringsKt.isBlank(jsonString)) {
            this.spanID = "";
            this.sequence = -1;
            this.spanName = NodeIDKt.DEFAULT_SPAN_NAME;
            Logs.INSTANCE.e("UTrace.Sdk.NodeID", "create NodeId from json error: jsonString is empty.");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(jsonString);
            String strOptString = jSONObject.optString("spanID", "");
            Intrinsics.checkNotNullExpressionValue(strOptString, "it.optString(KEY_SPAN_ID, \"\")");
            this.spanID = strOptString;
            this.sequence = jSONObject.optInt("sequence", -1);
            String strOptString2 = jSONObject.optString(UTraceSQLiteHelperKt.COL_SPAN_NAME, NodeIDKt.DEFAULT_SPAN_NAME);
            Intrinsics.checkNotNullExpressionValue(strOptString2, "it.optString(KEY_SPAN_NAME, DEFAULT_SPAN_NAME)");
            this.spanName = strOptString2;
            objA = Unit.a;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            this.spanID = "";
            this.sequence = -1;
            this.spanName = NodeIDKt.DEFAULT_SPAN_NAME;
            Logs.INSTANCE.e("UTrace.Sdk.NodeID", "create NodeId from json error: " + thA.getMessage(), thA);
        }
    }
}
