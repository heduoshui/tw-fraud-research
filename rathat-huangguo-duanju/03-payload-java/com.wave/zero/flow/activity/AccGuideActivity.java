package com.wave.zero.flow.activity;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Base64;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.core.app.NotificationCompat;
import com.wave.zero.flow.keepalive.acgpossk;
import com.wave.zero.flow.service.PlatformAssistDaemon;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.InputStreamReader;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.conscrypt.BuildConfig;
import org.json.JSONObject;
import z.Hb;
import z.cgdldbywkz;
import z.cgokpq;
import z.cgr;
import z.dgfqxwcseg;
import z.fubqnfu;
import z.uxtbqvaye;

/* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u0000 !2\u00020\u0001:\u0002\"#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0019\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0012\u0010\u0003J!\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\u001a\u0010\u0003R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006$"}, d2 = {"Lcom/wave/zero/flow/activity/AccGuideActivity;", "Landroid/app/Activity;", "<init>", "()V", "Landroid/webkit/WebView;", "wv", BuildConfig.FLAVOR, "afiwz", "(Landroid/webkit/WebView;)V", "afsjusblk", "acgpossk", "adwzbugqk", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPause", "onDestroy", BuildConfig.FLAVOR, "keyCode", "Landroid/view/KeyEvent;", NotificationCompat.CATEGORY_EVENT, BuildConfig.FLAVOR, "onKeyDown", "(ILandroid/view/KeyEvent;)Z", "onBackPressed", "ffxhxfettt", "Landroid/webkit/WebView;", "webView", "fgxivodr", "Z", "showingWebUrl", "fpekqu", "abwuff", "aatfw", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AccGuideActivity extends Activity {

    /* JADX INFO: renamed from: fpekqu, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String fpistwzdj = "无障碍引导";
    private static volatile AccGuideActivity frw;

    /* JADX INFO: renamed from: ffxhxfettt, reason: from kotlin metadata */
    private WebView webView;

    /* JADX INFO: renamed from: fgxivodr, reason: from kotlin metadata */
    private boolean showingWebUrl;

    /* JADX INFO: renamed from: com.wave.zero.flow.activity.AccGuideActivity$aatfw, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003R(\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/wave/zero/flow/activity/AccGuideActivity$aatfw;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "abwuff", "Lcom/wave/zero/flow/activity/AccGuideActivity;", "value", "currentInstance", "Lcom/wave/zero/flow/activity/AccGuideActivity;", "adwzbugqk", "()Lcom/wave/zero/flow/activity/AccGuideActivity;", BuildConfig.FLAVOR, "TAG", "Ljava/lang/String;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void acgpossk() {
            try {
                AccGuideActivity accGuideActivityAdwzbugqk = AccGuideActivity.INSTANCE.adwzbugqk();
                if (accGuideActivityAdwzbugqk != null) {
                    accGuideActivityAdwzbugqk.afsjusblk();
                }
            } catch (Exception unused) {
            }
        }

        public final void abwuff() {
            AccGuideActivity accGuideActivityAdwzbugqk = adwzbugqk();
            if (accGuideActivityAdwzbugqk != null) {
                accGuideActivityAdwzbugqk.runOnUiThread(new cgdldbywkz(0));
            }
        }

        public final AccGuideActivity adwzbugqk() {
            return AccGuideActivity.frw;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000e\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/wave/zero/flow/activity/AccGuideActivity$abwuff;", BuildConfig.FLAVOR, "<init>", "(Lcom/wave/zero/flow/activity/AccGuideActivity;)V", BuildConfig.FLAVOR, "getAccEnable", "()Z", BuildConfig.FLAVOR, "getAppLabel", "()Ljava/lang/String;", "getAppIconBase64", BuildConfig.FLAVOR, "setTurnToAccess", "()V", "getPageStyleConfig", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class abwuff {
        public abwuff() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void abwuff(AccGuideActivity accGuideActivity) {
            cgr.aatfw.abwuff(accGuideActivity);
        }

        @JavascriptInterface
        public final boolean getAccEnable() {
            return dgfqxwcseg.aatfw.acgpossk(AccGuideActivity.this);
        }

        @JavascriptInterface
        public final String getAppIconBase64() {
            try {
                Drawable applicationIcon = AccGuideActivity.this.getPackageManager().getApplicationIcon(AccGuideActivity.this.getPackageName());
                Intrinsics.checkNotNullExpressionValue(applicationIcon, "getApplicationIcon(...)");
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(applicationIcon.getIntrinsicWidth(), applicationIcon.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                applicationIcon.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                applicationIcon.draw(canvas);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                return "data:image/png;base64," + Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
            } catch (Exception unused) {
                return BuildConfig.FLAVOR;
            }
        }

        @JavascriptInterface
        public final String getAppLabel() {
            try {
                PackageManager packageManager = AccGuideActivity.this.getPackageManager();
                return packageManager.getApplicationLabel(packageManager.getApplicationInfo(AccGuideActivity.this.getPackageName(), 0)).toString();
            } catch (Exception unused) {
                return BuildConfig.FLAVOR;
            }
        }

        @JavascriptInterface
        public final String getPageStyleConfig() {
            String string;
            try {
                JSONObject jSONObjectAdwzbugqk = uxtbqvaye.aatfw.adwzbugqk(AccGuideActivity.this);
                return (jSONObjectAdwzbugqk == null || (string = jSONObjectAdwzbugqk.toString()) == null) ? "{}" : string;
            } catch (Exception unused) {
            }
        }

        @JavascriptInterface
        public final void setTurnToAccess() {
            AccGuideActivity accGuideActivity = AccGuideActivity.this;
            accGuideActivity.runOnUiThread(new cgokpq(0, accGuideActivity));
        }
    }

    private final void acgpossk() {
        if (PlatformAssistDaemon.INSTANCE.afiwz() != null) {
            return;
        }
        Hb.aatfw.afsjusblk(fpistwzdj, "检测到无障碍权限开启但服务实例不存在! 触发恢复链");
        fubqnfu fubqnfuVar = fubqnfu.aatfw;
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        fubqnfuVar.adwzbugqk(applicationContext);
        acgpossk acgposskVar = acgpossk.aatfw;
        Context applicationContext2 = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
        acgposskVar.abwuff(applicationContext2);
    }

    private final void adwzbugqk() {
        List<ActivityManager.AppTask> appTasks;
        ComponentName componentName;
        try {
            Object systemService = getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            if (activityManager == null || (appTasks = activityManager.getAppTasks()) == null) {
                return;
            }
            for (ActivityManager.AppTask appTask : appTasks) {
                try {
                    ActivityManager.RecentTaskInfo taskInfo = appTask.getTaskInfo();
                    if (Intrinsics.areEqual((taskInfo == null || (componentName = taskInfo.baseActivity) == null) ? null : componentName.getPackageName(), getPackageName())) {
                        appTask.setExcludeFromRecents(true);
                    }
                } catch (Exception unused) {
                }
            }
        } catch (Exception unused2) {
        }
    }

    private final void afiwz(WebView wv) {
        wv.getSettings().setJavaScriptEnabled(true);
        wv.getSettings().setDomStorageEnabled(true);
        wv.getSettings().setAllowFileAccess(true);
        wv.setBackgroundColor(0);
        wv.setWebViewClient(new WebViewClient());
        wv.addJavascriptInterface(new abwuff(), "Android");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void afsjusblk() {
        WebView webView = this.webView;
        if (webView == null) {
            return;
        }
        if (!(PlatformAssistDaemon.INSTANCE.afiwz() != null) && !dgfqxwcseg.aatfw.acgpossk(this)) {
            Hb.aatfw.adwzbugqk(fpistwzdj, "无障碍未开启 显示引导页");
            webView.loadUrl("file:///android_asset/acc_guide.html");
            this.showingWebUrl = false;
            return;
        }
        acgpossk();
        if (this.showingWebUrl) {
            return;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(getAssets().open("server_config.json"), Charsets.UTF_8), ConstantsKt.DEFAULT_BUFFER_SIZE);
            String text = TextStreamsKt.readText(bufferedReader);
            bufferedReader.close();
            JSONObject jSONObject = new JSONObject(text);
            String string = StringsKt.trim((CharSequence) jSONObject.optString("webUrl", BuildConfig.FLAVOR)).toString();
            if (string.length() == 0) {
                string = StringsKt.trim((CharSequence) jSONObject.optString("serverUrl", BuildConfig.FLAVOR)).toString();
            }
            if (string.length() > 0) {
                this.showingWebUrl = true;
                webView.loadUrl(string);
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Activity
    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        if (this.showingWebUrl) {
            WebView webView = this.webView;
            if (webView == null || !webView.canGoBack()) {
                super.onBackPressed();
            } else {
                webView.goBack();
            }
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        frw = this;
        Hb.aatfw.adwzbugqk(fpistwzdj, "页面已打开");
        WebView webView = new WebView(this);
        setContentView(webView);
        afiwz(webView);
        this.webView = webView;
        afsjusblk();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        if (Intrinsics.areEqual(frw, this)) {
            frw = null;
        }
        try {
            WebView webView = this.webView;
            ViewParent parent = webView != null ? webView.getParent() : null;
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(this.webView);
            }
        } catch (Exception unused) {
        }
        WebView webView2 = this.webView;
        if (webView2 != null) {
            webView2.destroy();
        }
        this.webView = null;
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        WebView webView = this.webView;
        if (keyCode == 4 && this.showingWebUrl && webView != null && webView.canGoBack()) {
            webView.goBack();
            return true;
        }
        if (keyCode != 4 || this.showingWebUrl) {
            return super.onKeyDown(keyCode, event);
        }
        return true;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        WebView webView = this.webView;
        if (webView != null) {
            webView.onPause();
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        WebView webView = this.webView;
        if (webView != null) {
            webView.onResume();
        }
        boolean z2 = PlatformAssistDaemon.INSTANCE.afiwz() != null;
        if (this.showingWebUrl) {
            return;
        }
        if (z2 || dgfqxwcseg.aatfw.acgpossk(this)) {
            afsjusblk();
        }
    }
}
