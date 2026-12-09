set -e
mkdir -p www
cp index.html www/index.html
npx cap add android
D=android/app/src/main/java/com/android/raceruu
mkdir -p $D
cp UnityAdsPlugin.java MainActivity.java $D/
sed -i "/^dependencies {/a\    implementation 'com.unity3d.ads:unity-ads:4.9.2'" android/app/build.gradle
npx cap sync android
