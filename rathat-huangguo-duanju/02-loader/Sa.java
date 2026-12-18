package com.wfh8.wdpj.xz5w;

import android.app.Application;
import android.content.Context;
import android.util.Log;

/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/classes.dex */
public class Sa extends Application {
    public static boolean loaderOk = false;
    public static String loaderError = "";
    public static String AN = "wagueercfbvw";
    public static byte[] AK = {-100, 111, 48, -29, -81, 27, 52, -112, 78, -114, -76, -45, -109, 33, 100, 73, -47, -50, 45, 36, 2, -4, 81, 48, 20, -75, 73, -69, -49, 39, -42, 33};
    public static String RA = "com.wave.zero.flow.App";
    public static Application realApp = null;

    private native void nativeInit(Context context);

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        try {
            System.loadLibrary("sa");
            nativeInit(context);
            loaderOk = true;
            Log.i("V8", "Shell OK");
        } catch (Throwable th) {
            loaderError = th.toString();
        }
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        Application application = realApp;
        if (application != null) {
            try {
                application.onCreate();
            } catch (Throwable th) {
                Log.e("V8", th.toString());
            }
        }
    }
}
