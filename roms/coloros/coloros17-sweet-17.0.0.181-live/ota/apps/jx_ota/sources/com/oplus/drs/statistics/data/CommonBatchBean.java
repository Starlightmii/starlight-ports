package com.oplus.drs.statistics.data;

import android.content.Context;
import com.oplus.drs.statistics.DataOverSizeException;
import com.oplus.drs.statistics.DataTypeConstants;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import v6.a;

/* JADX INFO: loaded from: classes.dex */
public class CommonBatchBean extends CommonBean {
    private static final String MAP_LIST = "mapList";
    private static final int SINGLE_DATA_MAX_LENGTH = 262144;
    private static final String TAG = "CommonBatchBean";

    public CommonBatchBean(Context context) {
        super(context);
    }

    @Override // com.oplus.drs.statistics.data.CommonBean, com.oplus.drs.statistics.data.TrackEvent
    public int getEventType() {
        return DataTypeConstants.COMMON_BATCH;
    }

    public void setLogMap(List<Map<String, String>> list) throws DataOverSizeException {
        JSONArray jSONArray = new JSONArray();
        if (list != null) {
            Iterator<Map<String, String>> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(a.G(it.next()));
            }
        }
        String string = jSONArray.toString();
        if (string.length() < SINGLE_DATA_MAX_LENGTH) {
            this.mLogMap = string;
            addTrackInfo(MAP_LIST, string);
            return;
        }
        String str = "DataOverSizeException :" + getAppId() + ", " + getLogTag() + ", " + getEventID();
        a.a.T(TAG, str);
        throw new DataOverSizeException(str);
    }

    public CommonBatchBean(Context context, String str, String str2, String str3) {
        super(context, str, str2, str3);
    }
}
