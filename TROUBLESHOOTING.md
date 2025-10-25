# 🔧 Troubleshooting Guide

## Quick Diagnosis

Run this command to check your environment:
```powershell
.\setup-check.ps1
```

This will tell you exactly what's missing!

---

## Common Problems & Solutions

### 1. "javac is not recognized as an internal or external command"

**Problem:** JDK not installed or not in PATH

**Solution:**

#### Option A: Install JDK (Recommended)
1. Download JDK from: https://www.oracle.com/java/technologies/downloads/
2. Run installer
3. Note installation path (e.g., `C:\Program Files\Java\jdk-17`)
4. Add to PATH:
   - Press `Win + X` → "System"
   - "Advanced system settings"
   - "Environment Variables"
   - Edit "Path" under System variables
   - Add: `C:\Program Files\Java\jdk-17\bin` (your actual path)
   - Click OK on all dialogs
5. **Restart PowerShell**
6. Test: `javac -version`

#### Option B: Use Portable JDK
1. Download portable JDK
2. Extract to `C:\Java\jdk-17`
3. Temporarily add to PATH in PowerShell:
   ```powershell
   $env:Path = "C:\Java\jdk-17\bin;$env:Path"
   ```
4. Then run: `.\run-web.ps1`

---

### 2. "Port 8080 is already in use"

**Problem:** Another application is using port 8080

**Solution A: Find and close the application**
```powershell
# Find what's using port 8080
netstat -ano | findstr :8080
```
This shows PIDs using port 8080. Then:
```powershell
# Kill the process (replace PID with actual number)
taskkill /PID <PID> /F
```

**Solution B: Change the port**
1. Edit `api/HotelAPIServer.java`
2. Change line:
   ```java
   server = HttpServer.create(new InetSocketAddress(8080), 0);
   ```
   to:
   ```java
   server = HttpServer.create(new InetSocketAddress(8888), 0);
   ```
3. Update `web/app.js`:
   ```javascript
   const API_BASE_URL = 'http://localhost:8888/api';
   ```
4. Recompile and run

---

### 3. Compilation Errors

**Problem:** Java files won't compile

**Error: "package does not exist"**
- **Cause:** Missing source files
- **Solution:** Ensure all folders exist: `src/com/hotel/`, `src/com/hotel/factory/`, etc.

**Error: "class X is public, should be in file X.java"**
- **Cause:** File name doesn't match class name
- **Solution:** Ensure file names match exactly (case-sensitive)

**Error: "cannot find symbol"**
- **Cause:** Typo or missing import
- **Solution:** Check the error line number and fix the typo

---

### 4. "Failed to load rooms" / Frontend Errors

**Problem:** Frontend can't connect to backend

**Check 1: Is server running?**
```powershell
# In browser console (F12), you should see:
✅ Server is running

# OR test manually:
Invoke-WebRequest -Uri http://localhost:8080/api/health
```

**Check 2: CORS issues?**
- The server already has CORS enabled
- Make sure you're accessing via `http://localhost:8080`, not file://

**Check 3: JavaScript errors?**
- Open browser console (F12)
- Look for red error messages
- Common: "Unexpected token" = JSON parsing error

---

### 5. Blank Page / Nothing Shows

**Problem:** Browser shows blank page

**Solution 1: Check URL**
- Use: `http://localhost:8080`
- NOT: `file:///C:/Users/.../index.html`
- The server MUST be running

**Solution 2: Check browser console (F12)**
```
Look for errors like:
- Failed to load resource
- CORS error
- JavaScript syntax errors
```

**Solution 3: Hard refresh**
- Press `Ctrl + Shift + R` (Windows)
- Or `Cmd + Shift + R` (Mac)
- This clears browser cache

**Solution 4: Check server output**
```
Server should show:
Starting server on port 8080...
Server is ready!
```

---

### 6. Bookings Not Saving

**Problem:** Bookings disappear after refresh

**Check 1: File permissions**
- Ensure program can write to current directory
- Check if `bookings.dat` is created

**Check 2: Server logs**
- Look for "IOException" or "Permission denied" errors

**Solution:**
```powershell
# Run PowerShell as Administrator
Right-click PowerShell → "Run as Administrator"
cd "path\to\project"
.\run-web.ps1
```

---

### 7. "Access Denied" or Permission Errors

**Problem:** Can't create files or run commands

**Solution:**
```powershell
# Run as Administrator
Right-click PowerShell → "Run as Administrator"
```

OR:

```powershell
# Change execution policy (if scripts won't run)
Set-ExecutionPolicy -Scope CurrentUser -ExecutionPolicy RemoteSigned
```

---

### 8. "Out of Memory" Errors

**Problem:** Java runs out of heap memory

**Solution:**
Edit `run-web.ps1` or `run-web.bat`, change:
```
java -cp bin HotelAPIServer
```
to:
```
java -Xmx512m -cp bin HotelAPIServer
```

---

### 9. Dates Not Working in Quick Booking

**Problem:** Can't select dates or booking fails

**Check 1: Browser compatibility**
- Use modern browser (Chrome, Firefox, Edge, Safari)
- `<input type="date">` not supported in very old browsers

**Check 2: Date validation**
- Check-out must be AFTER check-in
- Dates must be today or future

**Check 3: JavaScript errors**
- Open console (F12)
- Look for date parsing errors

---

### 10. Server Starts but Immediately Stops

**Problem:** Server exits right away

**Cause:** Unhandled exception during startup

**Solution:**
```powershell
# Run with verbose errors
java -cp bin HotelAPIServer 2>&1 | Out-File errors.txt
```
Check `errors.txt` for detailed error messages.

Common causes:
- Port already in use
- Missing dependencies
- Corrupted `bookings.dat` file (delete it)

---

## Browser-Specific Issues

### Chrome
- **Cache problems:** Press `F12` → Right-click refresh → "Empty Cache and Hard Reload"
- **Console:** Press `F12` to see errors

### Firefox
- **Cache:** `Ctrl + Shift + Delete` → Select cache → Clear
- **Console:** Press `F12`

### Edge
- **Same as Chrome** (Chromium-based)

### Safari
- **Console:** `Cmd + Option + C`
- **Disable cache:** Develop menu → Disable Caches

---

## Network Issues

### Firewall Blocking Port 8080

**Windows Firewall:**
1. Windows Security → Firewall & network protection
2. Advanced settings
3. Inbound Rules → New Rule
4. Port → TCP → 8080
5. Allow connection
6. Apply to all profiles

### Accessing from Phone/Tablet

**Can't connect from mobile device:**
1. Ensure both devices on same Wi-Fi
2. Check firewall allows port 8080
3. Use computer's IP (not localhost):
   ```
   http://192.168.1.100:8080
   ```
4. Some networks block device-to-device communication

---

## Performance Issues

### Slow Loading

**Problem:** Interface loads slowly

**Solution:**
1. Check network tab in browser (F12)
2. Look for slow requests
3. Check server CPU usage
4. Consider reducing data if many bookings

### Memory Leaks

**Problem:** Browser becomes sluggish over time

**Solution:**
- Refresh the page
- Close unused tabs
- Check for JavaScript errors in console

---

## Data Issues

### Reset All Data

**Want to start fresh?**

1. Stop the server (Ctrl+C)
2. Delete `bookings.dat`
3. Restart server
4. System will recreate with sample data

### Corrupted Data File

**Error: "Invalid stream header" or "ClassNotFoundException"**

**Solution:**
```powershell
Remove-Item bookings.dat
```
Restart the server. Fresh data will be created.

---

## Development Issues

### Hot Reload / Live Changes

**Problem:** Code changes not reflecting

**Solution:**
1. Stop server (Ctrl+C)
2. Delete `bin/` folder
3. Run `.\run-web.ps1` again

**For CSS/JavaScript changes:**
- Just refresh browser with `Ctrl + Shift + R`

### Debugging

**Enable Java debugging:**
```powershell
java -cp bin -agentlib:jdwp=transport=dt_socket,server=y,suspend=n,address=5005 HotelAPIServer
```

**JavaScript debugging:**
- Open browser DevTools (F12)
- Sources tab → Set breakpoints
- Console tab → Use `console.log()`

---

## Still Stuck?

### Collect Diagnostic Information

1. **Check environment:**
   ```powershell
   .\setup-check.ps1 > diagnostic.txt
   ```

2. **Check Java versions:**
   ```powershell
   java -version >> diagnostic.txt
   javac -version >> diagnostic.txt
   ```

3. **Check server logs:**
   ```powershell
   .\run-web.ps1 2>&1 >> diagnostic.txt
   ```

4. **Browser console errors:**
   - F12 → Console → Screenshot errors

### Common Diagnostic Commands

```powershell
# Check if port is available
Test-NetConnection -ComputerName localhost -Port 8080

# List all Java processes
Get-Process -Name java

# Check PowerShell version
$PSVersionTable.PSVersion

# Test web server
Invoke-WebRequest http://localhost:8080/api/health
```

---

## Success Checklist ✅

Before asking for help, verify:

- [ ] JDK installed (not just JRE)
- [ ] `javac -version` works
- [ ] `java -version` works
- [ ] All source files present
- [ ] Port 8080 not in use
- [ ] PowerShell/CMD run from project directory
- [ ] Server starts without errors
- [ ] `http://localhost:8080` accessible in browser
- [ ] Browser console has no red errors
- [ ] Firewall allows port 8080

---

**Most issues are solved by:**
1. Installing JDK properly ✅
2. Adding JDK to PATH ✅
3. Restarting terminal ✅
4. Using `http://localhost:8080` (not file://) ✅

Good luck! 🍀
