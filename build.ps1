param([string]$Tools,[string]$Sdk=$env:ANDROID_HOME)
if (!$Tools) {
 if ($Sdk -and (Test-Path "$Sdk/build-tools/34.0.0")) {$Tools="$Sdk/build-tools/34.0.0"}
 else {$Tools="$HOME/android-tools/build-tools/android-14"}
}
$Tools=(Resolve-Path -LiteralPath $Tools -ErrorAction Stop).Path
$ErrorActionPreference='Stop'
Set-Location $PSScriptRoot
function Invoke-BuildTool { $exe=$args[0]; $params=$args[1..($args.Length-1)]; & $exe @params
 if ($LASTEXITCODE) {throw "$($args[0]) falhou"} }
New-Item -Force -Type Directory build/classes,build/dex | Out-Null
$jar='build/android-34/android.jar'
if ($Sdk -and (Test-Path "$Sdk/platforms/android-34/android.jar")) {$jar="$Sdk/platforms/android-34/android.jar"}
if (!(Test-Path $jar)) {
 if (!(Test-Path build/platform.zip)) {Invoke-BuildTool curl.exe -fLsS https://dl.google.com/android/repository/platform-34-ext7_r03.zip -o build/platform.zip}
 if ((Get-FileHash build/platform.zip).Hash -ne '16FDB74C55E59AE3EF52DEF135AEC713508467BD56D7DABCD8C9BE31FA8B20F3') {throw 'Arquivo da plataforma diferente da versão testada'}
 Invoke-BuildTool tar -xf build/platform.zip -C build android-34/android.jar
}
Invoke-BuildTool "$Tools/aapt2.exe" compile --dir res -o build/res.zip
Invoke-BuildTool "$Tools/aapt2.exe" link -I $jar --manifest AndroidManifest.xml -o build/base.apk build/res.zip
Invoke-BuildTool javac -encoding UTF-8 --release 8 -classpath $jar -d build/classes src/Home.java
Invoke-BuildTool jar cf build/code.jar -C build/classes .
Invoke-BuildTool java -cp "$Tools/lib/d8.jar" com.android.tools.r8.D8 --min-api 23 --lib $jar --output build/dex build/code.jar
Invoke-BuildTool jar uf build/base.apk -C build/dex classes.dex
Invoke-BuildTool "$Tools/zipalign.exe" -f 4 build/base.apk build/aligned.apk
$secretFile='build/local-signing.txt'
if (!(Test-Path $secretFile)) {
 if (Test-Path build/debug.jks) {throw 'Restaure a senha local em build/local-signing.txt'}
 [Convert]::ToBase64String([Security.Cryptography.RandomNumberGenerator]::GetBytes(32)) | Set-Content -Encoding ascii $secretFile
}
if (!(Test-Path build/debug.jks)) {Invoke-BuildTool keytool -genkeypair -keystore build/debug.jks -storepass:file $secretFile -keypass:file $secretFile -alias debug -keyalg RSA -validity 3650 -dname 'CN=Local Debug'}
Invoke-BuildTool java -jar "$Tools/lib/apksigner.jar" sign --ks build/debug.jks --ks-pass file:build/local-signing.txt --out SemPilhaOS-debug.apk build/aligned.apk
Invoke-BuildTool java -jar "$Tools/lib/apksigner.jar" verify --verbose SemPilhaOS-debug.apk
