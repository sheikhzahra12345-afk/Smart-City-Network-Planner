# 🏙️ CITYLINK
### Smart City Network Planner

<p align="center">
  <img src="https://img.shields.io/badge/CITYLINK-Smart%20Infrastructure-00BFA6?style=for-the-badge" />
  <img src="https://img.shields.io/badge/JAVA-17-orange?style=for-the-badge&logo=openjdk" />
  <img src="https://img.shields.io/badge/CS216L-Data%20Structures-blue?style=for-the-badge" />
</p>

> **Connecting Places. Optimizing Routes. Building Smarter Cities.**

---

## 🌍 THE VISION

Imagine a city where every road, hospital, market, and university is intelligently connected.

**CityLink** is a smart road network management system built in Java. It uses powerful graph algorithms and custom data structures to help manage urban connectivity, optimize infrastructure costs, and improve emergency response.

---

## 🧭 EXPLORE THE SYSTEM

| MODULE | SYSTEM | CAPABILITY |
|:---:|---|---|
| 01 | 📍 Location Directory | Fast location lookup using Hashing |
| 02 | 🗺️ City Map | Dynamic road network management |
| 03 | 🔍 Network Intelligence | BFS, DFS and connectivity analysis |
| 04 | 🌐 Fibre Optimization | Minimum Spanning Tree using Prim and Kruskal |
| 05 | 🚑 Emergency Response | Shortest hospital routes using Dijkstra |
| 06 | 🚒 Fire Station Intelligence | Optimal station selection using Floyd-Warshall |

---

## ⚡ CORE TECHNOLOGY

**DATA STRUCTURES**
- Custom Hash Table with Separate Chaining
- Weighted Undirected Graph
- Adjacency List & Matrix
- Disjoint Set / Union-Find
- Custom Min-Heap

**GRAPH ALGORITHMS**
- Breadth First Search
- Depth First Search
- Kruskal's Algorithm
- Prim's Algorithm
- Dijkstra's Algorithm
- Floyd-Warshall Algorithm

---

## 🏗️ HOW CITYLINK WORKS

```text
             CITYLINK SYSTEM
                    |
          +---------+---------+
          |                   |
     LOCATION DATA        ROAD NETWORK
          |                   |
        HASHING          WEIGHTED GRAPH
                              |
              +---------------+---------------+
              |               |               |
           BFS/DFS          MST          SHORTEST PATH
              |               |               |
        CONNECTIVITY     KRUSKAL/PRIM    DIJKSTRA
                                              |
                                       FLOYD-WARSHALL
                                              |
                                      SMART CITY PLANNING
```

---

## 🚀 GET STARTED

**1. Clone the project**

```bash
git clone https://github.com/sheikhzahra12345/CityLink.git
```

**2. Open in VS Code**

Open the downloaded CityLink folder.

**3. Compile**

```bash
javac Main.java
```

**4. Launch CityLink**

```bash
java Main
```

---

## 🖥️ COMMAND CENTER

```text
====================================
       CITYLINK NETWORK PLANNER
====================================

[1] Location Directory
[2] City Map
[3] Network Check
[4] Fibre Network Planner
[5] Emergency Dispatch
[6] Fire Station Planner
[0] Exit

Select Module:
```

---

## 📊 CITY NETWORK AT A GLANCE

| NETWORK ELEMENT | DATA |
|---|---:|
| Locations | 16 |
| Roads | 25 |
| Hospitals | 3 |
| Road Type | Two-Way |
| Distance Unit | Kilometers |
| Graph Type | Weighted & Undirected |

---

## ⏱️ ALGORITHM PERFORMANCE

| Algorithm | Time Complexity |
|---|---|
| Hashing Search (Average) | O(1) |
| BFS | O(V²) |
| DFS | O(V²) |
| Kruskal (current sorting implementation) | O(E²) |
| Prim (Min-Heap) | O(E log E) |
| Dijkstra (Matrix) | O(V²) |
| Floyd-Warshall | O(V³) |

---

## 📁 PROJECT ARCHITECTURE

```text
CityLink/
│
├── Main.java
│
├── data/
│   └── city.txt
│
├── screenshots/
│   ├── main-menu.png
│   ├── location-directory.png
│   ├── city-map.png
│   ├── network-check.png
│   ├── fibre-planner.png
│   ├── emergency-dispatch.png
│   └── fire-station.png
│
└── README.md
```

---

## 📸 SYSTEM PREVIEW

| SYSTEM MODULE | PREVIEW |
|---|---|
| Main Dashboard | Add `main-menu.png` |
| Location Management | Add `location-directory.png` |
| City Network | Add `city-map.png` |
| Connectivity Analysis | Add `network-check.png` |
| Fibre Optimization | Add `fibre-planner.png` |
| Emergency Dispatch | Add `emergency-dispatch.png` |
| Fire Station Planning | Add `fire-station.png` |

---

## 🎯 PROJECT MISSION

CityLink demonstrates how fundamental data structures and graph algorithms can solve real-world urban planning challenges.

From connecting roads to finding emergency routes, every algorithm contributes to a smarter and more efficient city.

---

## 👨‍💻 PROJECT CREDITS

**Project:** CityLink – Smart City Network Planner  
**Course:** CS216L – Data Structures Lab  
**Language:** Java  
**IDE:** Visual Studio Code  
**Project Type:** Individual Academic Project

**Developer:** Zahra Nisar

---

<p align="center">
  <b>🏙️ CITYLINK</b><br/>
  <i>Connecting the City, One Road at a Time.</i>
</p>
