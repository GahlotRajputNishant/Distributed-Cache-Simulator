# 📦 Distributed Cache System in Java

## 📌 Overview

This project implements a **Distributed Cache Simulation** in Java with support for multiple caching strategies like **LRU (Least Recently Used)** and **FIFO (First In First Out)**.

It provides a simple **command-line interface (CLI)** to perform cache operations such as storing, retrieving, and monitoring cache performance.

---

## 🚀 Features

* 🔄 Supports **LRU & FIFO caching strategies**
* ⚡ Fast lookup using **HashMap**
* 🧠 Automatic eviction when cache is full
* 📊 Tracks **Cache Hits & Misses**
* 💻 Interactive CLI-based system
* 🧩 Clean Object-Oriented Design

---

## 🛠️ Technologies Used

* Java (Core Java)
* Data Structures:

  * HashMap
  * LinkedHashMap (LRU)
  * Queue / LinkedList (FIFO)

---

## 🧠 Cache Strategies

### 🔄 LRU (Least Recently Used)

Removes the least recently accessed item when cache reaches capacity.

### 📥 FIFO (First In First Out)

Removes the oldest inserted item first.

---

## 📂 Project Structure

```
CacheNode.java
Cache.java
LRUCache.java
FIFOCache.java
DistributedCache.java
```

---

## ▶️ How to Run

### Compile

```
javac DistributedCache.java
```

### Run

```
java DistributedCache
```

---

## 💻 Sample Usage

```
Select Cache Type: 1. LRU 2. FIFO
1
Enter Cache Capacity:
3

1. Put  2. Get  3. Statistics  4. Exit
```

---

## 📊 Performance

* get() → O(1)
* put() → O(1) (average)

---

## 🔮 Future Improvements

* Add LFU Cache
* Build REST API
* Add GUI Dashboard
* Integrate with Redis

---

## 👨‍💻 Author

Nishant Singh

---

## ⭐ Contributing

Feel free to fork this repository and improve it.

---

## 📜 License

This project is open-source under the MIT License.
