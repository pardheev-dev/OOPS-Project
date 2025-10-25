# Hotel Reservation System - Setup Guide

## Prerequisites

### Required Software
1. **Java Development Kit (JDK) 17 or higher**
   - Download from: https://www.oracle.com/java/technologies/downloads/
   - Or use OpenJDK: https://adoptium.net/

2. **Python 3.8 or higher** (for UML diagram generation)
   - Download from: https://www.python.org/downloads/

3. **Graphviz** (for diagram generation)
   - Download from: https://graphviz.org/download/
   - Windows: Use the installer and add to PATH
   - Linux: `sudo apt-get install graphviz`
   - Mac: `brew install graphviz`

4. **JUnit 5** (for testing - optional)
   - Download junit-platform-console-standalone.jar
   - From: https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/

## Installation Steps

### Step 1: Verify Java Installation

```bash
java -version
javac -version
```

You should see version 17 or higher.

### Step 2: Clone or Download Project

Download the HotelReservationSystem folder to your desired location.

### Step 3: Setup Python Environment (for diagrams)

```bash
# Install required Python package
pip install graphviz

# Verify installation
python -c "import graphviz; print('Graphviz installed successfully')"
```

### Step 4: Build the Project

#### Option A: Using Build Script (Windows)

```powershell
# PowerShell
.\build.ps1

# OR Command Prompt
build.bat
```

#### Option B: Manual Compilation

```bash
# Create bin directory
mkdir bin

# Compile all source files
javac -d bin -encoding UTF-8 src/model/*.java
javac -cp bin -d bin -encoding UTF-8 src/factory/*.java
javac -cp bin -d bin -encoding UTF-8 src/strategy/*.java
javac -cp bin -d bin -encoding UTF-8 src/persistence/*.java
javac -cp bin -d bin -encoding UTF-8 src/manager/*.java
javac -cp bin -d bin -encoding UTF-8 src/Main.java
```

### Step 5: Run the Application

```bash
java -cp bin Main
```

## Testing Setup

### Option 1: Using JUnit Console Standalone

1. Download `junit-platform-console-standalone-1.10.1.jar` (or latest version)
2. Place it in the project root directory

3. Compile tests:
```bash
javac -d bin -cp "bin;junit-platform-console-standalone-1.10.1.jar" test/BookingManagerTest.java
```

4. Run tests:
```bash
java -jar junit-platform-console-standalone-1.10.1.jar --class-path bin --scan-class-path
```

### Option 2: Using IDE (Eclipse/IntelliJ IDEA)

1. Import project as Java project
2. Add JUnit 5 to build path
3. Right-click on `BookingManagerTest.java` → Run As → JUnit Test

## Generating UML Diagrams

```bash
# Generate all diagrams
python generate_diagrams.py
```

Diagrams will be created in the `diagrams/` folder:
- UseCaseDiagram.png
- ClassDiagram.png
- Flowchart.png
- ERDiagram.png

## Troubleshooting

### Issue: "javac is not recognized"

**Solution**: Add Java bin directory to system PATH
- Windows: System Properties → Environment Variables → Edit PATH
- Add: `C:\Program Files\Java\jdk-17\bin`

### Issue: Compilation errors with encoding

**Solution**: Use UTF-8 encoding flag:
```bash
javac -encoding UTF-8 ...
```

### Issue: Python graphviz import error

**Solution**: Install both packages:
```bash
pip install graphviz
# AND install system Graphviz from graphviz.org
```

### Issue: JUnit tests not running

**Solution**: 
1. Ensure JUnit jar is in classpath
2. Use correct separator (`;` on Windows, `:` on Unix)
3. Check Java version compatibility

### Issue: "Class not found" when running

**Solution**: Ensure you're in the correct directory and using `-cp bin`:
```bash
java -cp bin Main
```

## Project Structure Verification

After setup, your directory should look like:

```
HotelReservationSystem/
├── bin/                    (compiled .class files)
├── src/                    (source code)
├── test/                   (test files)
├── diagrams/              (generated PNG files)
├── build.bat
├── build.ps1
├── generate_diagrams.py
└── README.md
```

## Quick Start Commands

### Windows (PowerShell)
```powershell
# Build and run
.\build.ps1

# Generate diagrams
python generate_diagrams.py
```

### Windows (Command Prompt)
```cmd
# Build and run
build.bat

# Generate diagrams
python generate_diagrams.py
```

### Linux/Mac
```bash
# Compile
javac -d bin src/**/*.java src/*.java

# Run
java -cp bin Main

# Generate diagrams
python3 generate_diagrams.py
```

## Next Steps

1. ✅ Verify compilation is successful
2. ✅ Run the application and test basic features
3. ✅ Generate UML diagrams
4. ✅ Run JUnit tests (optional)
5. ✅ Explore the code and customize

## Support

For issues or questions:
1. Check the troubleshooting section
2. Review Java version compatibility
3. Verify all prerequisites are installed
4. Check error messages carefully

## Additional Resources

- Java Documentation: https://docs.oracle.com/en/java/
- JUnit 5 User Guide: https://junit.org/junit5/docs/current/user-guide/
- Graphviz Documentation: https://graphviz.org/documentation/

---

**Happy Coding!** 🚀
