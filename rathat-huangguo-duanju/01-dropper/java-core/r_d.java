package r;

import java.util.Collections;
import java.util.Set;
import org.json.JSONObject;
import q0.k;
import w.r;

/* JADX INFO: loaded from: <analysis-host>/samples/s2/dex/classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f662a = r.e("childPackageName", "childLauncherActivity", "vpn", "install", "launch", "stats");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Set f664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Set f665d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Set f666e;

    static {
        Set setSingleton = Collections.singleton("mode");
        setSingleton.getClass();
        f663b = setSingleton;
        Set setSingleton2 = Collections.singleton("spoofStore");
        setSingleton2.getClass();
        f664c = setSingleton2;
        f665d = r.e("mode", "webUrl");
        f666e = r.e("apiUrl", "jobId", "jobName");
    }

    public static String a(String str, JSONObject jSONObject) {
        if (!jSONObject.isNull(str)) {
            String strOptString = jSONObject.optString(str);
            strOptString.getClass();
            String string = k.t0(strOptString).toString();
            if (string.length() != 0) {
                return string;
            }
        }
        return null;
    }
}
