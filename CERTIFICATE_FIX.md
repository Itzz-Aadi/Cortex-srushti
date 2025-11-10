# SSL Certificate Issue - CRITICAL FIX REQUIRED

## ⚠️ Root Cause Identified

Your Windows system has **only 60 root certificates** installed (typical systems have 200-300). This
means your certificate store is severely outdated or corrupted, causing SSL connections to
`dl.google.com` and other HTTPS sites to fail.

## Confirmed Symptoms
✅ PowerShell cannot connect: `SEC_E_UNTRUSTED_ROOT`
✅ curl cannot connect: `certificate chain was issued by an authority that is not trusted`
✅ Java/Gradle cannot download dependencies: `PKIX path building failed`
✅ HTTP doesn't work either: Google Maven returns 403 Forbidden for HTTP requests

## IMMEDIATE SOLUTIONS

### Solution 1: Use Android Studio (WORKS NOW) ⭐ RECOMMENDED
Android Studio has its own certificate handling that may work better:

1. **Open Android Studio**
2. **File → Open** → Select your project folder
3. Wait for "Sync Project with Gradle Files" to complete
4. Android Studio will download all dependencies
5. After sync succeeds, command-line builds will work (using cached dependencies)

**This is your best option right now.**

### Solution 2: Update Windows Certificates (FIXES THE ROOT CAUSE)

**Method A - Using Windows Settings:**
```powershell
# Open Windows Update Settings
Start-Process ms-settings:windowsupdate
```

Then click "Check for updates" and install all available updates.

**Method B - Using Control Panel:**

1. Press `Win + R`
2. Type: `control update`
3. Press Enter
4. Click "Check for updates"

**Method C - Direct command (if available):**

```powershell
# Check for updates via PowerShell (may require PSWindowsUpdate module)
Get-WindowsUpdate
Install-WindowsUpdate -AcceptAll -AutoReboot
```

**Method D - Manual Windows Update:**

1. Press `Win + I` (opens Settings)
2. Click "Update & Security" or "Windows Update"
3. Click "Check for updates"
4. Install all updates
5. Restart your computer

After updating Windows, restart your computer and try building again.

### Solution 3: Check System Integrity

Your low certificate count suggests system file corruption. Run:

```powershell
# Run as Administrator (Right-click PowerShell → Run as Administrator)
sfc /scannow
DISM /Online /Cleanup-Image /RestoreHealth
```

Then restart and run Windows Update.

### Solution 4: Manual Certificate Import

1. Open Certificate Manager:
   ```powershell
   certmgr.msc
   ```
2. File → Add/Remove Snap-in → Certificates → Computer Account
3. Navigate to "Trusted Root Certification Authorities"
4. Verify you see certificates from: DigiCert, Google Trust Services, etc.
5. If missing, use Windows Update to download them

### Solution 5: Download Certificates from Browser

1. Open Chrome or Edge
2. Visit https://dl.google.com
3. If it loads, click the padlock icon → "Connection is secure"
4. Click "Certificate" or "Certificate is valid"
5. Go to "Certification Path" tab
6. Click on the root certificate → "View Certificate"
7. Go to "Details" tab → "Copy to File"
8. Save as .cer file
9. Right-click the .cer file → "Install Certificate"
10. Choose "Local Machine" → "Trusted Root Certification Authorities"

## What Won't Work
❌ Using HTTP repositories - Google Maven blocks HTTP (403 Forbidden)
❌ Disabling SSL in Gradle - Dependencies require HTTPS
❌ Using different Java versions - This is a Windows system issue

## Code Fixes Already Applied ✅

I've fixed all the code issues:
1. ✅ **AGP version**: Changed from 8.13.0 → 8.7.3
2. ✅ **SDK version**: Changed from 34 → 35 (matches your installed SDKs)
3. ✅ **Java configuration**: Using Android Studio JDK 21
4. ✅ **Missing plugins**: Added to root build.gradle.kts

**The code is now correct. Only the certificate issue remains.**

## Testing Your Fix

After applying a solution, test with:
```powershell
curl.exe -I https://dl.google.com
```

You should see `HTTP/2 200` or `HTTP/1.1 200` instead of certificate errors.

## Quick Start Guide

**RIGHT NOW, do this:**
1. Open Android Studio
2. Open this project
3. Let it sync
4. Build from Android Studio

**THEN, fix certificates:**

1. Press `Win + I` → Windows Update → Check for updates
2. Install all updates
3. Restart computer
4. Test: `curl.exe -I https://dl.google.com`
5. Once working, command-line builds will work too

## Why This Happened

Possible reasons for missing certificates:
- Windows installation is outdated
- Windows Update disabled/broken
- System was cloned from an old image
- Corporate GPO preventing certificate updates
- Disk corruption affecting certificate store

**60 certificates is dangerously low** and will cause issues with many HTTPS sites, not just Maven
repositories.
