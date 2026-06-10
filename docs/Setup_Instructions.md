# Setup Instructions - LearnTrack

This guide explains how to set up the environment, compile, and run the LearnTrack console application.

## 1. System Requirements & JDK Version
This project was compiled and tested using:
* **JDK Version**: Java SE Development Kit 26 (specifically `jdk-26.0.1`)
* **Operating System**: Windows

---

## 2. Setting up Java Environment Variables (Windows)
If you want to run compiling commands from any command prompt/terminal, ensure the JDK path is added to your system environment variables:

1. Locate your JDK installation directory (e.g., `C:\Program Files\Java\jdk-26.0.1`).
2. Open **System Properties** > **Environment Variables**.
3. Under **System Variables**, click **New** and add:
   * **Variable name**: `JAVA_HOME`
   * **Variable value**: `C:\Program Files\Java\jdk-26.0.1`
4. Find the `Path` variable in System Variables, click **Edit**, and add:
   * `%JAVA_HOME%\bin`
5. Open a new terminal and verify the installation by typing:
   ```cmd
   java -version
   javac -version
   ```

---

## 3. "Hello World" Compile & Run Explanation

To understand basic compilation, here is how a standard "Hello World" program is run in Java:

### Step A: Write the source code
Create a file named `Hello.java`:
```java
public class Hello {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
```

### Step B: Compile the file
Open terminal in the same directory and compile using `javac`:
```cmd
javac Hello.java
```
* **Result**: This generates a `Hello.class` file containing JVM bytecode in the same folder.

### Step C: Execute the compiled class
Run using the `java` launcher (omit the `.class` extension):
```cmd
java Hello
```
* **Output in Terminal**:
  ```text
  Hello, World!
  ```

---

## 4. Compiling & Running LearnTrack
To compile and run this project from the root directory (`C:\Users\aryap\.gemini\antigravity\scratch\learntrack/`):

### Compilation:
Create a `bin` directory for compiled classes and run `javac` specifying all source files:
```powershell
# Create bin directory
mkdir bin -ErrorAction SilentlyContinue

# Compile all packages
& "C:\Program Files\Java\jdk-26.0.1\bin\javac.exe" -d bin src/main/java/com/airtribe/learntrack/exception/*.java src/main/java/com/airtribe/learntrack/util/*.java src/main/java/com/airtribe/learntrack/entity/*.java src/main/java/com/airtribe/learntrack/service/*.java src/main/java/com/airtribe/learntrack/ui/*.java
```

### Running the Application:
Run the `Main` entry point from the `bin` directory:
```powershell
& "C:\Program Files\Java\jdk-26.0.1\bin\java.exe" -cp bin com.airtribe.learntrack.ui.Main
```
This launches the interactive menu-driven console application.
