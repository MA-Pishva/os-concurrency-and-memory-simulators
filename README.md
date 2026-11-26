# Operating System Concurrency & Memory Management Simulations

A collection of three core Operating Systems projects implemented in Java (and Python for Project 1), demonstrating thread synchronization with semaphores, producer-consumer/interviewer-room coordination, and virtual memory page replacement using the Second-Chance (Clock) LRU algorithm.

## Projects Overview

### 1. `01-internet-support-center` (Java & Python)
Multi-threaded simulation of a technical support call center (`Java/` and `Python/` implementations):
- **Synchronization:** Uses a binary `Semaphore` (mutex) to synchronize concurrent `Support` agent threads pulling callers from a shared FIFO customer queue without race conditions.
- **Dynamic Workload & Fatigue Modeling:** Computes call duration from consultation type (`sale`, `technical`, `config`) and signal quality (`strong_signal` vs. `weak_signal` penalty), tracks cumulative agent fatigue, enforces rest intervals, and spawns asynchronous `Customer` threads for post-call surveys and feedback.

### 2. `02-interview-room-synchronization` (Java)
Multi-threaded concurrency simulation modeling an interview office (`Accenture`) with bounded waiting-hall capacity:
- **Semaphore Coordination:** Uses counting and binary `Semaphore` primitives (`hallCapacity = 3`, `roomCapacity = 1`, `permission = 1`) to coordinate `Volunteer` threads entering the waiting hall, entering the single interview room, and allowing the `Personnel` interviewer thread to rest when idle.

### 3. `03-virtual-memory-lru-simulator` (Java)
Virtual memory paging and page-replacement simulator implementing the **Second-Chance (Clock) LRU** algorithm:
- **Page Table & Frame Management:** Splits a process address space into fixed-size pages (`Page`), tracks `present` and `referenced` bits in a page table, and manages physical `RAM` frames via a circular clock pointer (`pointer` + `lru` sweep bit).
- **Execution Metrics:** Simulates instruction streams (`CPU`), handles page faults by evicting unreferenced frames, and outputs total page-fault counts and sorted resident frame indices.

## Repository Structure

```text
os-concurrency-and-memory-simulators/
├── .gitignore
├── README.md
├── 01-internet-support-center/
│   ├── java/
│   │   ├── customers.txt
│   │   └── src/
│   │       ├── Color.java
│   │       ├── Customer.java
│   │       ├── FileReader.java
│   │       ├── InternetSupportCenter.java
│   │       ├── Main.java
│   │       ├── Message.java
│   │       └── Support.java
│   └── python/
│       ├── customers.txt
│       ├── Customer.py
│       ├── FileReader.py
│       ├── InternetSupportCenter.py
│       ├── Main.py
│       └── Support.py
├── 02-interview-room-synchronization/
│   └── src/
│       ├── Accenture.java
│       ├── Color.java
│       ├── Main.java
│       ├── Message.java
│       ├── Personnel.java
│       ├── Reader.java
│       ├── Status.java
│       └── Volunteer.java
└── 03-virtual-memory-lru-simulator/
    └── src/
        ├── CPU.java
        ├── Main.java
        ├── Page.java
        ├── RAM.java
        └── Reader.java
```

## How to Run

### Prerequisites
- Java Development Kit (JDK) 11 or higher
- Python 3.8+ (for the Python version of Project 1)

### 1. Internet Support Center
**Java:**
```bash
cd 01-internet-support-center/java
javac -d out src/*.java
java -cp out Main
```

**Python:**
```bash
cd 01-internet-support-center/python
python3 Main.py
```

### 2. Interview Room Synchronization
```bash
cd 02-interview-room-synchronization
javac -d out src/*.java
java -cp out Main
# Enter the number of volunteers when prompted (e.g., 5)
```

### 3. Virtual Memory Second-Chance LRU Simulator
```bash
cd 03-virtual-memory-lru-simulator
javac -d out src/*.java
java -cp out Main
# Input format:
# Line 1: processSize (e.g., 16)
# Line 2: ramSize (e.g., 8)
# Line 3: pageSize (e.g., 4)
# Line 4+: space-separated instruction addresses, followed by an empty line
```
