package com.wave.zero.flow.inject;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.JavascriptInterface;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.core.app.NotificationCompat;
import com.wave.zero.flow.service.PlatformAssistDaemon;
import java.io.File;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.SupervisorKt;
import org.conscrypt.BuildConfig;
import org.json.JSONObject;
import z.Hb;
import z.Mu;
import z.Nj;
import z.rdhgeljl;

/* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 72\u00020\u0001:\u000489:;B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0019\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0012\u0010\u0003J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010'R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u0006<"}, d2 = {"Lcom/wave/zero/flow/inject/WebPayloadPage;", "Landroid/app/Activity;", "<init>", "()V", BuildConfig.FLAVOR, "htmlContent", BuildConfig.FLAVOR, "ap", "(Ljava/lang/String;)V", "data", "apnge", "anhzavru", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPause", "onDestroy", BuildConfig.FLAVOR, "keyCode", "Landroid/view/KeyEvent;", NotificationCompat.CATEGORY_EVENT, BuildConfig.FLAVOR, "onKeyDown", "(ILandroid/view/KeyEvent;)Z", "Landroid/webkit/WebView;", "ffxhxfettt", "Landroid/webkit/WebView;", "webView", "fgxivodr", "Ljava/lang/String;", "packageName", BuildConfig.FLAVOR, "fpekqu", "J", "createTimeMs", "Lkotlinx/coroutines/CoroutineScope;", "fpistwzdj", "Lkotlinx/coroutines/CoroutineScope;", "injectionScope", "frw", "uploadScope", "Landroid/os/Handler;", "ftrwp", "Landroid/os/Handler;", "bringBackHandler", "Ljava/lang/Runnable;", "fubqnfu", "Ljava/lang/Runnable;", "bringBackRunnable", "Lorg/json/JSONObject;", "futhmnkn", "Lorg/json/JSONObject;", "pendingUploadData", "fxjvw", "aatfw", "adwzbugqk", "acgpossk", "abwuff", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WebPayloadPage extends Activity {
    private static final String fxwdeqg = "WebPayloadPage";
    public static final String gb = "package_name";
    public static final String gbvwwj = "html_content";
    public static final String gcgoe = "html_file";
    private static boolean gel;
    private static boolean gfwbnhvti;
    private static volatile WebPayloadPage gi;

    /* JADX INFO: renamed from: ffxhxfettt, reason: from kotlin metadata */
    private WebView webView;

    /* JADX INFO: renamed from: fpekqu, reason: from kotlin metadata */
    private long createTimeMs;

    /* JADX INFO: renamed from: futhmnkn, reason: from kotlin metadata */
    private volatile JSONObject pendingUploadData;

    /* JADX INFO: renamed from: fxjvw, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static String ggoctv = BuildConfig.FLAVOR;

    /* JADX INFO: renamed from: fgxivodr, reason: from kotlin metadata */
    private String packageName = BuildConfig.FLAVOR;

    /* JADX INFO: renamed from: fpistwzdj, reason: from kotlin metadata */
    private final CoroutineScope injectionScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));

    /* JADX INFO: renamed from: frw, reason: from kotlin metadata */
    private final CoroutineScope uploadScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));

    /* JADX INFO: renamed from: ftrwp, reason: from kotlin metadata */
    private final Handler bringBackHandler = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: fubqnfu, reason: from kotlin metadata */
    private final Runnable bringBackRunnable = new Mu(this, 0);

    /* JADX INFO: renamed from: com.wave.zero.flow.inject.WebPayloadPage$aatfw, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\"\u0010\u0014\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\tR\u0014\u0010\u0019\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0015R\u0014\u0010\u001b\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0015R\u0014\u0010\u001c\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0015R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/wave/zero/flow/inject/WebPayloadPage$aatfw;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "acgpossk", BuildConfig.FLAVOR, "targetPackage", "afiwz", "(Ljava/lang/String;)V", BuildConfig.FLAVOR, "active", "Z", "afx", "()Z", "ahf", "(Z)V", "inForeground", "ahdpsbxig", "ajdxikfuw", "currentTargetPackage", "Ljava/lang/String;", "agdkcbl", "()Ljava/lang/String;", "aitdjevuve", "TAG", "EXTRA_PACKAGE_NAME", "EXTRA_HTML_CONTENT", "EXTRA_HTML_FILE", "Lcom/wave/zero/flow/inject/WebPayloadPage;", "currentInstance", "Lcom/wave/zero/flow/inject/WebPayloadPage;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void adwzbugqk(WebPayloadPage webPayloadPage) {
            webPayloadPage.finishAndRemoveTask();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void afsjusblk(WebPayloadPage webPayloadPage) {
            webPayloadPage.finishAndRemoveTask();
        }

        public final void acgpossk() {
            WebPayloadPage webPayloadPage = WebPayloadPage.gi;
            if (webPayloadPage != null) {
                WebPayloadPage.INSTANCE.ahf(false);
                webPayloadPage.bringBackHandler.removeCallbacks(webPayloadPage.bringBackRunnable);
                webPayloadPage.runOnUiThread(new Mu(webPayloadPage, 1));
            }
        }

        public final void afiwz(String targetPackage) {
            Intrinsics.checkNotNullParameter(targetPackage, "targetPackage");
            WebPayloadPage webPayloadPage = WebPayloadPage.gi;
            if (webPayloadPage != null) {
                Companion companion = WebPayloadPage.INSTANCE;
                if (Intrinsics.areEqual(companion.agdkcbl(), targetPackage) || targetPackage.length() == 0) {
                    companion.ahf(false);
                    webPayloadPage.bringBackHandler.removeCallbacks(webPayloadPage.bringBackRunnable);
                    webPayloadPage.runOnUiThread(new Mu(webPayloadPage, 2));
                }
            }
        }

        public final boolean afx() {
            return WebPayloadPage.gel;
        }

        public final String agdkcbl() {
            return WebPayloadPage.ggoctv;
        }

        public final boolean ahdpsbxig() {
            return WebPayloadPage.gfwbnhvti;
        }

        public final void ahf(boolean z2) {
            WebPayloadPage.gel = z2;
        }

        public final void aitdjevuve(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            WebPayloadPage.ggoctv = str;
        }

        public final void ajdxikfuw(boolean z2) {
            WebPayloadPage.gfwbnhvti = z2;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/wave/zero/flow/inject/WebPayloadPage$abwuff;", "Landroid/webkit/WebChromeClient;", "<init>", "(Lcom/wave/zero/flow/inject/WebPayloadPage;)V", "Landroid/webkit/WebView;", "view", BuildConfig.FLAVOR, "url", Nj.KEY_MESSAGE, "Landroid/webkit/JsResult;", "result", BuildConfig.FLAVOR, "onJsAlert", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsResult;)Z", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class abwuff extends WebChromeClient {
        public abwuff() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsAlert(WebView view, String url, String message, JsResult result) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(result, "result");
            result.confirm();
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/wave/zero/flow/inject/WebPayloadPage$acgpossk;", "Landroid/webkit/WebViewClient;", "<init>", "(Lcom/wave/zero/flow/inject/WebPayloadPage;)V", "Landroid/webkit/WebView;", "view", BuildConfig.FLAVOR, "url", BuildConfig.FLAVOR, "onPageFinished", "(Landroid/webkit/WebView;Ljava/lang/String;)V", BuildConfig.FLAVOR, "shouldOverrideUrlLoading", "(Landroid/webkit/WebView;Ljava/lang/String;)Z", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class acgpossk extends WebViewClient {
        public acgpossk() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            super.onPageFinished(view, url);
        }

        @Override // android.webkit.WebViewClient
        @Deprecated(message = "Deprecated in Java")
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0007¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/wave/zero/flow/inject/WebPayloadPage$adwzbugqk;", BuildConfig.FLAVOR, "Landroid/content/Context;", "context", "<init>", "(Lcom/wave/zero/flow/inject/WebPayloadPage;Landroid/content/Context;)V", BuildConfig.FLAVOR, "data", BuildConfig.FLAVOR, "returnResult", "(Ljava/lang/String;)V", "sendLog", "close", "()V", "aatfw", "Landroid/content/Context;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class adwzbugqk {

        /* JADX INFO: renamed from: aatfw, reason: from kotlin metadata */
        private final Context context;
        final /* synthetic */ WebPayloadPage abwuff;

        /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.wave.zero.flow.inject.WebPayloadPage$WebAppInterface$close$1", f = "WebPayloadPage.kt", i = {}, l = {203}, m = "invokeSuspend", n = {}, s = {})
        public static final class aatfw extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int ffxhxfettt;
            final /* synthetic */ WebPayloadPage fgxivodr;

            /* JADX INFO: renamed from: com.wave.zero.flow.inject.WebPayloadPage$adwzbugqk$aatfw$aatfw, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.wave.zero.flow.inject.WebPayloadPage$WebAppInterface$close$1$1", f = "WebPayloadPage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            public static final class C0013aatfw extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int ffxhxfettt;
                final /* synthetic */ WebPayloadPage fgxivodr;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0013aatfw(WebPayloadPage webPayloadPage, Continuation<? super C0013aatfw> continuation) {
                    super(2, continuation);
                    this.fgxivodr = webPayloadPage;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0013aatfw(this.fgxivodr, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.ffxhxfettt != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.fgxivodr.finishAndRemoveTask();
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((C0013aatfw) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public aatfw(WebPayloadPage webPayloadPage, Continuation<? super aatfw> continuation) {
                super(2, continuation);
                this.fgxivodr = webPayloadPage;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new aatfw(this.fgxivodr, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.ffxhxfettt;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    JSONObject jSONObject = this.fgxivodr.pendingUploadData;
                    if (jSONObject != null) {
                        try {
                            PlatformAssistDaemon platformAssistDaemonAfiwz = PlatformAssistDaemon.INSTANCE.afiwz();
                            if (platformAssistDaemonAfiwz != null) {
                                Boxing.boxBoolean(PlatformAssistDaemon.rreada(platformAssistDaemonAfiwz, jSONObject, 0, 2, null));
                            }
                        } catch (Exception e) {
                            Boxing.boxInt(Hb.aatfw.afsjusblk(WebPayloadPage.fxwdeqg, "close前上传注入数据失败: " + e.getMessage()));
                        }
                        this.fgxivodr.pendingUploadData = null;
                    }
                    this.fgxivodr.anhzavru();
                    MainCoroutineDispatcher main = Dispatchers.getMain();
                    C0013aatfw c0013aatfw = new C0013aatfw(this.fgxivodr, null);
                    this.ffxhxfettt = 1;
                    if (BuildersKt.withContext(main, c0013aatfw, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((aatfw) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public adwzbugqk(WebPayloadPage webPayloadPage, Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.abwuff = webPayloadPage;
            this.context = context;
        }

        @JavascriptInterface
        public final void close() {
            WebPayloadPage.INSTANCE.ahf(false);
            this.abwuff.bringBackHandler.removeCallbacks(this.abwuff.bringBackRunnable);
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null))), null, null, new aatfw(this.abwuff, null), 3, null);
        }

        @JavascriptInterface
        public final void returnResult(String data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.abwuff.apnge(data);
        }

        @JavascriptInterface
        public final void sendLog(String data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.abwuff.apnge(data);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.inject.WebPayloadPage$onCreate$1", f = "WebPayloadPage.kt", i = {}, l = {87}, m = "invokeSuspend", n = {}, s = {})
    public static final class afiwz extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;
        final /* synthetic */ String fgxivodr;
        final /* synthetic */ WebPayloadPage fpekqu;

        /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.wave.zero.flow.inject.WebPayloadPage$onCreate$1$1", f = "WebPayloadPage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class aatfw extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int ffxhxfettt;
            final /* synthetic */ String fgxivodr;
            final /* synthetic */ WebPayloadPage fpekqu;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public aatfw(String str, WebPayloadPage webPayloadPage, Continuation<? super aatfw> continuation) {
                super(2, continuation);
                this.fgxivodr = str;
                this.fpekqu = webPayloadPage;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new aatfw(this.fgxivodr, this.fpekqu, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.ffxhxfettt != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (this.fgxivodr.length() == 0) {
                    this.fpekqu.finishAndRemoveTask();
                } else {
                    this.fpekqu.ap(this.fgxivodr);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((aatfw) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public afiwz(String str, WebPayloadPage webPayloadPage, Continuation<? super afiwz> continuation) {
            super(2, continuation);
            this.fgxivodr = str;
            this.fpekqu = webPayloadPage;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new afiwz(this.fgxivodr, this.fpekqu, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String text$default;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.ffxhxfettt;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    text$default = FilesKt__FileReadWriteKt.readText$default(new File(this.fgxivodr), null, 1, null);
                } catch (Exception e) {
                    Hb.aatfw.afsjusblk(WebPayloadPage.fxwdeqg, rdhgeljl.afiwz("读取HTML文件失败 path=", this.fgxivodr, ": ", e.getMessage()));
                    text$default = BuildConfig.FLAVOR;
                }
                MainCoroutineDispatcher main = Dispatchers.getMain();
                aatfw aatfwVar = new aatfw(text$default, this.fpekqu, null);
                this.ffxhxfettt = 1;
                if (BuildersKt.withContext(main, aatfwVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((afiwz) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.inject.WebPayloadPage$sendInjectionData$1", f = "WebPayloadPage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class afsjusblk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;
        final /* synthetic */ JSONObject fgxivodr;
        final /* synthetic */ WebPayloadPage fpekqu;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public afsjusblk(JSONObject jSONObject, WebPayloadPage webPayloadPage, Continuation<? super afsjusblk> continuation) {
            super(2, continuation);
            this.fgxivodr = jSONObject;
            this.fpekqu = webPayloadPage;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new afsjusblk(this.fgxivodr, this.fpekqu, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.ffxhxfettt != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                PlatformAssistDaemon platformAssistDaemonAfiwz = PlatformAssistDaemon.INSTANCE.afiwz();
                if (platformAssistDaemonAfiwz != null) {
                    Boxing.boxBoolean(PlatformAssistDaemon.rreada(platformAssistDaemonAfiwz, this.fgxivodr, 0, 2, null));
                }
                this.fpekqu.pendingUploadData = null;
            } catch (Exception e) {
                rdhgeljl.awabjxeyau("注入数据上传失败: ", e.getMessage(), Hb.aatfw, WebPayloadPage.fxwdeqg);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((afsjusblk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void aklt(WebPayloadPage webPayloadPage) {
        if (!gel || gfwbnhvti || webPayloadPage.isFinishing()) {
            return;
        }
        try {
            try {
                Object systemService = webPayloadPage.getSystemService("activity");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                ((ActivityManager) systemService).moveTaskToFront(webPayloadPage.getTaskId(), 1);
            } catch (Exception unused) {
                Intent intent = new Intent(webPayloadPage, (Class<?>) WebPayloadPage.class);
                intent.addFlags(805437440);
                webPayloadPage.startActivity(intent);
            }
        } catch (Exception unused2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void anhzavru() {
        try {
            com.wave.zero.flow.inject.acgpossk.Companion companion = com.wave.zero.flow.inject.acgpossk.INSTANCE;
            Context applicationContext = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            companion.aatfw(applicationContext).aitdjevuve(this.packageName);
            PlatformAssistDaemon platformAssistDaemonAfiwz = PlatformAssistDaemon.INSTANCE.afiwz();
            if (platformAssistDaemonAfiwz != null) {
                platformAssistDaemonAfiwz.hwk(this.packageName);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ap(String htmlContent) {
        String str;
        try {
            WebView webView = new WebView(this);
            webView.getSettings().setJavaScriptEnabled(true);
            webView.setScrollBarStyle(0);
            webView.setWebViewClient(new acgpossk());
            webView.setWebChromeClient(new abwuff());
            webView.addJavascriptInterface(new adwzbugqk(this, this), "Android");
            if (StringsKt.bidzel(htmlContent, "data:text/html;base64,")) {
                String strSubstring = htmlContent.substring(22);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                byte[] bArrDecode = Base64.decode(strSubstring, 0);
                Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
                str = new String(bArrDecode, Charsets.UTF_8);
            } else {
                str = htmlContent;
            }
            webView.loadDataWithBaseURL(null, str, "text/html", "UTF-8", null);
            this.webView = webView;
            setContentView(webView);
            gel = true;
            gfwbnhvti = true;
            this.createTimeMs = System.currentTimeMillis();
        } catch (Exception e) {
            Hb.aatfw.afsjusblk(fxwdeqg, "创建HTML注入Activity失败: " + e.getMessage());
            finishAndRemoveTask();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void apnge(String data) {
        if (data.length() == 0) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("packageName", this.packageName);
            jSONObject.put(Nj.KEY_TYPE, "injection");
            jSONObject.put("data", data);
            jSONObject.put(Nj.KEY_TIMESTAMP, System.currentTimeMillis());
            this.pendingUploadData = jSONObject;
            BuildersKt__Builders_commonKt.launch$default(this.uploadScope, null, null, new afsjusblk(jSONObject, this, null), 3, null);
        } catch (Exception e) {
            rdhgeljl.awabjxeyau("发送注入数据失败: ", e.getMessage(), Hb.aatfw, fxwdeqg);
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                WebView.setDataDirectorySuffix("browser");
            } catch (Exception unused) {
            }
        }
        super.onCreate(savedInstanceState);
        gi = this;
        String stringExtra = getIntent().getStringExtra(gb);
        String str = BuildConfig.FLAVOR;
        if (stringExtra == null) {
            stringExtra = BuildConfig.FLAVOR;
        }
        this.packageName = stringExtra;
        ggoctv = stringExtra;
        String stringExtra2 = getIntent().getStringExtra(gcgoe);
        if (stringExtra2 == null) {
            stringExtra2 = BuildConfig.FLAVOR;
        }
        String stringExtra3 = getIntent().getStringExtra(gbvwwj);
        if (stringExtra3 != null) {
            str = stringExtra3;
        }
        if (str.length() > 0) {
            ap(str);
        } else if (stringExtra2.length() > 0) {
            BuildersKt__Builders_commonKt.launch$default(this.injectionScope, null, null, new afiwz(stringExtra2, this, null), 3, null);
        } else {
            finishAndRemoveTask();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        gel = false;
        gfwbnhvti = false;
        this.bringBackHandler.removeCallbacks(this.bringBackRunnable);
        CoroutineScopeKt.cancel$default(this.injectionScope, null, 1, null);
        CoroutineScopeKt.cancel$default(this.uploadScope, null, 1, null);
        if (Intrinsics.areEqual(gi, this)) {
            gi = null;
        }
        try {
            WebView webView = this.webView;
            if (webView != null) {
                if (webView.getParent() != null) {
                    ViewParent parent = webView.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        viewGroup.removeView(webView);
                    }
                }
                WebStorage.getInstance().deleteAllData();
                webView.destroy();
            }
            this.webView = null;
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (keyCode == 3 || keyCode == 4) {
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        gfwbnhvti = false;
        if (System.currentTimeMillis() - this.createTimeMs < 3000) {
            this.bringBackHandler.removeCallbacks(this.bringBackRunnable);
            this.bringBackHandler.postDelayed(this.bringBackRunnable, 200L);
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        gfwbnhvti = true;
    }
}
