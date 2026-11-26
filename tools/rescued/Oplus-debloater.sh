#!/system/bin/sh

chmod 755 "$0" >/dev/null 2>&1

clear

printf '\n'
printf ' Debloater by TenSei てんせい\n'
printf '\n'

ROOTDIR="$(cd "$(dirname "$0")" && pwd)"
BASE="$ROOTDIR/system"

[ ! -d "$BASE" ] && {
    printf ' system folder not found\n'
    printf '\n'
    exit 1
}

APPS='
VideoGallery
OCar
Browser
dmp
Health
BeaconLink
HeyCast
Music
SceneMode
CodeBook
CarLink
Gamecenter
Portrait
SecurePay
Instant
OPPOStore
Shortcuts
FamilyGuard
Pictorial
GlobalSearch
TasWallet
BlackListApp
ChildrenSpace
LinktoWindow
OplusEmail
BrowserVideo
KeKeMarket
FloatAssistant
OplusGames
BackupAndRestore
OppoCompass2
NumberRecognition
InstantService
SoftsimRedteaRoaming
ShareScreen
PhoneNOAreaInquireProvider
KekePay
HeyTapSpeechAssist
OPCommunity
OPSynerg
YMSpeechService
OplusQuickGame
KeKeAppDetail
OplusDocumentsReader
KeKeThemeSpace
UPTsmService
FinShellWallet
SOSHelper
OplusSecurityKeyboard
KeKeOplusThemeStore-CN
OplusOperationManual
'

PATHSET='
'"$BASE"'/my_stock/app
'"$BASE"'/my_stock/priv-app
'"$BASE"'/my_stock/del-app
'

for AREA in $PATHSET
do
    [ ! -d "$AREA" ] && continue

    for APP in $APPS
    do
        TGT="$AREA/$APP"

        if [ -e "$TGT" ]; then
            rm -rf "$TGT" >/dev/null 2>&1
            printf ' removed -> %s\n' "$APP"
        fi
    done
done

for X in \
"$BASE/my_stock/opex"
do
    [ -e "$X" ] && rm -rf "$X"
done

printf '\n'
printf ' Debloater by TenSei てんせい\n'
printf ' Deblotting complete\n'
printf '\n'

exit 0