# Dramaverse / BytePlus VOD keep rules from the GitHub baseline.
# They matter once the real SDK dependency is enabled.
-keep class com.bytedance.sdk.shortplay.** { *; }
-keep class com.ss.ttm.** { *; }
-keep class com.ss.ttvideoengine.** { *; }
-keep class com.ss.mediakit.** { *; }
-keep class com.ss.texturerender.** { *; }
-keep class com.ss.vcbkit.** { *; }
-keep class com.bytedance.** { *; }

# Google Mobile Ads / mediation adapters.
-keep class com.google.android.gms.ads.** { *; }
