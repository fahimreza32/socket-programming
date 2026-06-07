# Student Info Transfer System
**Course:** SE-409 — Advanced Enterprise Java  
**Student:** Fahim Reza | **ID:** 1032

---

## 📁 Project Structure

```
StudentInfoSystem/
└── src/
    ├── model/
    │   └── Student.java          # Student model class
    ├── client/
    │   └── StudentClient.java    # Client: collects & sends data via Socket
    └── server/
        └── StudentServer.java    # Server: receives & stores data using Collections
```

---

## 🔧 How to Run

### Step 1 — Compile all files
```bash
cd StudentInfoSystem/src
javac model/Student.java server/StudentServer.java client/StudentClient.java
```

### Step 2 — Start the Server first (in Terminal 1)
```bash
java server.StudentServer
```

### Step 3 — Run the Client (in Terminal 2)
```bash
java client.StudentClient
```

---

## 📌 Collections Used (as required)

| Requirement             | Implementation                        |
|-------------------------|---------------------------------------|
| Store Student Marks     | `HashMap<Integer, Integer[]>`         |
| Store Student Names     | `String[]` Array                      |
| Data Transfer           | Java Socket (`Socket` / `ServerSocket`) |
| Input                   | `Scanner`                             |

---

## 💡 Sample Input/Output

**Client:**
```
How many students? 1
Enter Student ID   : 1032
Enter Student Name : Fahim Reza
Enter Number of Subjects: 3
  Marks for Subject 1: 88
  Marks for Subject 2: 92
  Marks for Subject 3: 79
```

**Server Output:**
```
[Server] Received -> ID: 1032 | Name: Fahim Reza | Marks: [88, 92, 79]

╔══════════ ALL RECEIVED STUDENT RECORDS ═══════════╗
║ ID       ║ Name               ║ Marks              ║
║ 1032     ║ Fahim Reza         ║ [88, 92, 79]       ║
║          ║                    ║ Avg: 86.33         ║
╚══════════╩════════════════════╩════════════════════╝
```
