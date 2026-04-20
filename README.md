# ✈ Airline Management System

A complete **Java Swing** based desktop application for managing airline operations including passenger registration, flight booking, boarding pass generation, and ticket cancellation.

> **Built for**: Classroom Project  
> **Language**: Java (JDK 17+)  
> **Database**: In-memory (no MySQL or external database required!)  
> **Framework**: Java Swing (GUI)

---

## 📸 Features

| Feature | Description |
|---------|------------|
| 🔐 **Login System** | Secure login with username/password authentication |
| 📊 **Dashboard** | Live statistics — flights, passengers, bookings, cities |
| 👤 **Add Customer** | Register passengers with full validation (Aadhar, Phone) |
| ✈ **View Flights** | Browse 15+ flights with timings, duration & pricing |
| 🎫 **Book Flight** | 3-step booking: Passenger → Search Flights → Confirm |
| 📋 **Journey Details** | View bookings by PNR or see all active bookings |
| 🎟 **Boarding Pass** | Generate realistic boarding pass with seat & gate |
| ❌ **Cancel Ticket** | Cancel with confirmation dialog and refund info |
| 🚪 **Logout** | Secure logout with confirmation |

---

## 🔧 Prerequisites

You need **only one thing** installed:

### ☕ Java JDK (version 17 or higher)

**Check if Java is already installed:**
```bash
java -version
javac -version
```

If not installed, download from:
- **Windows**: https://adoptium.net/temurin/releases/ (pick `.msi` installer)
- **macOS**: https://adoptium.net/temurin/releases/ (pick `.pkg` installer)  
  OR via Homebrew: `brew install openjdk`
- **Linux**: `sudo apt install openjdk-17-jdk` (Ubuntu/Debian)

> ⚠️ **No MySQL needed!** This project uses an in-memory database. Just install Java and you're ready!

---

## 🚀 How to Run

### Option 1: Using Terminal / Command Prompt (Easiest)

#### On macOS / Linux:
```bash
cd AirlineManagementSystem

# Make the run script executable (first time only)
chmod +x run.sh

# Run the application
./run.sh
```

#### On Windows:
```cmd
cd AirlineManagementSystem

# Compile
mkdir build\classes
javac -d build\classes src\airlinemanagementsystem\*.java

# Copy icons
xcopy /E /I src\airlinemanagementsystem\icons build\classes\airlinemanagementsystem\icons

# Run
java -cp build\classes airlinemanagementsystem.Login
```

---

### Option 2: Using VS Code (Recommended for Development)

#### Step 1: Install VS Code Extensions
Open VS Code and install these extensions:
1. **Extension Pack for Java** (by Microsoft) — Search ID: `vscjava.vscode-java-pack`
2. This single extension pack installs everything you need (Java language support, debugger, etc.)

#### Step 2: Open the Project
1. Open VS Code
2. Go to `File` → `Open Folder`
3. Select the `AirlineManagementSystem` folder (the inner one, NOT the `-master` folder)

#### Step 3: Run the Application
**Method A — Using the Run Button:**
1. Open the file: `src/airlinemanagementsystem/Login.java`
2. You'll see a `▶ Run` button above the `main` method
3. Click it! The application will launch.

**Method B — Using the Terminal inside VS Code:**
1. Open VS Code's terminal: `` Ctrl + ` `` (backtick) or `View` → `Terminal`
2. Run these commands:

```bash
# macOS / Linux
chmod +x run.sh
./run.sh

# Windows
mkdir build\classes
javac -d build\classes src\airlinemanagementsystem\*.java
xcopy /E /I src\airlinemanagementsystem\icons build\classes\airlinemanagementsystem\icons
java -cp build\classes airlinemanagementsystem.Login
```

**Method C — Using VS Code Launch Config (Best):**

Create a file `.vscode/launch.json` in the project root with this content:

```json
{
    "version": "0.2.0",
    "configurations": [
        {
            "type": "java",
            "name": "Run Airline Management System",
            "request": "launch",
            "mainClass": "airlinemanagementsystem.Login",
            "classPaths": ["build/classes"],
            "preLaunchTask": "compile"
        }
    ]
}
```

Then press `F5` to run!

---

### Option 3: Using IntelliJ IDEA

1. Open IntelliJ IDEA
2. `File` → `Open` → Select the `AirlineManagementSystem` folder
3. Mark `src` as the **Sources Root**: Right-click `src` → `Mark Directory as` → `Sources Root`
4. Right-click `Login.java` → `Run 'Login.main()'`

---

### Option 4: Using NetBeans

1. Open NetBeans
2. `File` → `Open Project` → Select `AirlineManagementSystem`
3. Right-click the project → `Run`

---

## 🔑 Login Credentials

| Username | Password | Role |
|----------|----------|------|
| `admin` | `admin` | Administrator |
| `user` | `1234` | Standard User |

---

## 🎯 Demo Flow (For Classroom Presentation)

Follow this order to demonstrate all features smoothly:

### 1. Login
- Enter `admin` / `admin` → Click **Submit**

### 2. View Dashboard
- Notice the live stats: 15 Flights, 3 Passengers, etc.

### 3. View Available Flights
- Menu: `Details` → `Flight Details`
- Shows all 15 flights with prices, timings
- Click column headers to sort!

### 4. Add a New Customer
- Menu: `Details` → `Add Customer`
- Fill in: Name, Nationality, 12-digit Aadhar, Address, Gender, 10-digit Phone
- Click **SAVE CUSTOMER**
- Try entering invalid data to show validation working!

### 5. Book a Flight
- Menu: `Details` → `Book Flight`
- **Step 1**: Enter Aadhar `123456789012` → Click **Fetch Passenger** (loads "Rahul Kumar")
- **Step 2**: Select Source: `Delhi`, Destination: `Mumbai` → Click **Search** (shows available flights)
- **Step 3**: Click a flight row → Enter date → Click **CONFIRM BOOKING**
- ⚡ **Important**: Note down the PNR number shown in the success popup!

### 6. View Journey Details
- Menu: `Details` → `Journey Details`
- Paste the PNR → Click **Search PNR**
- OR click **Show All Bookings** to see everything

### 7. Get Boarding Pass
- Menu: `Ticket` → `Boarding Pass`
- Paste the PNR → Click **Get Boarding Pass**
- A beautiful boarding pass appears with Seat, Gate, and Route!

### 8. Cancel a Ticket
- Menu: `Details` → `Cancel Ticket`
- Paste the PNR → Click **Look Up**
- Reviews cancellation details → Click **CANCEL THIS TICKET**
- Confirms with a warning dialog → Shows refund info

### 9. Logout
- Menu: `Logout` → `Sign Out`

---

## 📁 Project Structure

```
AirlineManagementSystem/
├── src/
│   └── airlinemanagementsystem/
│       ├── Login.java            # Login screen
│       ├── Home.java             # Main dashboard
│       ├── AddCustomer.java      # Passenger registration
│       ├── BookFlight.java       # Flight booking (3-step flow)
│       ├── FlightInfo.java       # View all flights
│       ├── JourneyDetails.java   # View bookings
│       ├── BoardingPass.java     # Generate boarding pass
│       ├── Cancel.java           # Ticket cancellation
│       ├── DatabaseManager.java  # In-memory database
│       ├── UIStyle.java          # UI theme & styling
│       └── icons/                # Image assets
│           ├── front.jpg
│           ├── airindia.png
│           ├── cancel.jpg
│           ├── details.jpg
│           └── emp.png
├── build/                        # Compiled .class files (auto-generated)
├── run.sh                        # macOS/Linux run script
└── README.md                     # This file
```

---

## 🛠 Troubleshooting

| Problem | Solution |
|---------|----------|
| `javac: command not found` | Java JDK is not installed. Install JDK 17+ from [Adoptium](https://adoptium.net/) |
| `Error: Could not find main class` | Make sure you compiled first and icons are copied to `build/classes/` |
| Window doesn't appear (macOS) | Check your Dock for the Java app icon. Click it to bring the window to front |
| `run.sh: Permission denied` | Run `chmod +x run.sh` first |
| Icons not loading | Make sure icons folder is copied: `cp -r src/airlinemanagementsystem/icons build/classes/airlinemanagementsystem/` |
| VS Code shows errors | Install the "Extension Pack for Java" and wait for it to index the project |

---

## 💡 Pre-loaded Sample Data

The application comes with sample data for quick testing:

**Passengers:**
| Name | Aadhar | Phone | City |
|------|--------|-------|------|
| Rahul Kumar | 123456789012 | 9876543210 | Delhi |
| Priya Sharma | 234567890123 | 9876543211 | Mumbai |
| Amit Patel | 345678901234 | 9876543212 | Bangalore |

**Sample Routes:**
| Route | Airlines | Price Range |
|-------|----------|-------------|
| Delhi → Mumbai | Air India | ₹4,500 |
| Mumbai → Bangalore | Vistara | ₹4,200 |
| Delhi → Bangalore | IndiGo | ₹5,200 |
| Delhi → Chennai | SpiceJet | ₹4,100 |
| Bangalore → Kolkata | Vistara | ₹5,800 |

---

## 📝 Notes

- All data is stored **in-memory** and will reset when you close the application.
- No internet connection required.
- No database installation required.
- Works on **Windows, macOS, and Linux** — anywhere Java runs!
- Minimum screen resolution: 1280 x 720

---

**Made with ❤️ by Pradnyesh | 2026**
