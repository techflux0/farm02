//
// Created by Techflux on 28/11/2025.
//
#include "includes/encrypt.h"
#include <jni.h>
#include <string>

// Obfuscated AdMob App ID
extern "C" JNIEXPORT jstring JNICALL
Java_com_techflux_trivia_utils_AdConfig_getAppId(JNIEnv* env, jclass /* this */) {
    std::string appId = OBFUSCATE("ca-app-pub-5798911434246112~6671191457");
    return env->NewStringUTF(appId.c_str());
}

// Obfuscated Banner Ad Unit IDs
extern "C" JNIEXPORT jstring JNICALL
Java_com_techflux_trivia_utils_AdConfig_getBannerAdUnitId(JNIEnv* env, jclass /* this */) {
    std::string bannerId = OBFUSCATE("ca-app-pub-5798911434246112/8954729544");
    return env->NewStringUTF(bannerId.c_str());
}

extern "C" JNIEXPORT jstring JNICALL
Java_com_techflux_trivia_utils_AdConfig_getHomeBannerAdUnitId(JNIEnv* env, jclass /* this */) {
    std::string homeBannerId = OBFUSCATE("ca-app-pub-5798911434246112/8954729544");
    return env->NewStringUTF(homeBannerId.c_str());
}

// Obfuscated Interstitial Ad Unit IDs
extern "C" JNIEXPORT jstring JNICALL
Java_com_techflux_trivia_utils_AdConfig_getInterstitialAdUnitId(JNIEnv* env, jclass /* this */) {
    std::string interstitialId = OBFUSCATE("ca-app-pub-5798911434246112/6461300289");
    return env->NewStringUTF(interstitialId.c_str());
}

extern "C" JNIEXPORT jstring JNICALL
Java_com_techflux_trivia_utils_AdConfig_getQuizInterstitialAdUnitId(JNIEnv* env, jclass /* this */) {
    std::string quizInterstitialId = OBFUSCATE("ca-app-pub-5798911434246112/6461300289");
    return env->NewStringUTF(quizInterstitialId.c_str());
}

extern "C" JNIEXPORT jstring JNICALL
Java_com_techflux_trivia_utils_AdConfig_getLevelCompleteInterstitialAdUnitId(JNIEnv* env, jclass /* this */) {
    std::string levelCompleteId = OBFUSCATE("ca-app-pub-5798911434246112/6461300289");
    return env->NewStringUTF(levelCompleteId.c_str());
}

// Obfuscated Rewarded Ad Unit IDs
extern "C" JNIEXPORT jstring JNICALL
Java_com_techflux_trivia_utils_AdConfig_getRewardedAdUnitId(JNIEnv* env, jclass /* this */) {
    std::string rewardedId = OBFUSCATE("ca-app-pub-5798911434246112/2984217561");
    return env->NewStringUTF(rewardedId.c_str());
}

extern "C" JNIEXPORT jstring JNICALL
Java_com_techflux_trivia_utils_AdConfig_getDoubleRewardAdUnitId(JNIEnv* env, jclass /* this */) {
    std::string doubleRewardId = OBFUSCATE("ca-app-pub-5798911434246112/2984217561");
    return env->NewStringUTF(doubleRewardId.c_str());
}

// Obfuscated Native Ad Unit IDs
extern "C" JNIEXPORT jstring JNICALL
Java_com_techflux_trivia_utils_AdConfig_getNativeAdUnitId(JNIEnv* env, jclass /* this */) {
    std::string nativeId = OBFUSCATE("ca-app-pub-5798911434246112/4195009848");
    return env->NewStringUTF(nativeId.c_str());
}

extern "C" JNIEXPORT jstring JNICALL
Java_com_techflux_trivia_utils_AdConfig_getWebClient(JNIEnv* env, jclass /* this */) {
    std::string web_client = OBFUSCATE("505523955317-jbbst32si260mm3dcn9i8as4o547u2mv.apps.googleusercontent.com");
    return env->NewStringUTF(web_client.c_str());
}

extern "C" JNIEXPORT jstring JNICALL
Java_com_techflux_trivia_utils_AdConfig_getHomeNativeAdUnitId(JNIEnv* env, jclass /* this */) {
    std::string homeNativeId = OBFUSCATE("ca-app-pub-5798911434246112/4195009848");
    return env->NewStringUTF(homeNativeId.c_str());
}